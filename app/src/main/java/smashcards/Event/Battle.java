package smashcards.Event;

import java.util.Vector;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.google.common.annotations.VisibleForTesting;
import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.input.KeyType;

import smashcards.MatrixTraversal;
import smashcards.Teams;
import smashcards.Cards.Card;
import smashcards.Cards.DamageCard;
import smashcards.Command.ClickableCommand;
import smashcards.Command.CommandInvoker;
import smashcards.Entities.Enemy;
import smashcards.Entities.Entity;
import smashcards.Entities.Hero;
import smashcards.Entities.InitialEntity;
import smashcards.Entities.Enemy.TargetType;
import smashcards.UI.ScreenManager;
import smashcards.Effects.Effect;
    

/**
 * Classe que gerencia uma instancia de Batalha do jogo.
 */
public class Battle implements Publisher{

    /**
     * Enum que define os estados da batalha.
     */
    public enum Event{
        /**
         * Inicio do turno.
         */
        turnStart,
        /**
         * Final do turno.
         */
        turnEnd,
        /**
         * Meio do turno.
         */
        duringAction
    };

    private static final int CARDS_TO_DRAW = 4;
    
    private Entity currentEntity;
    private boolean running;
    private int turno;

    private Teams team;
    private TurnManager turnManager;

    private Map<Battle.Event, Map<Entity, List<Effect>>> effectSubscribers;

    private Vector <Entity> deadEntities;

    private ScreenManager screenManager;

    /**
     * Inicia uma instancia de Batalha.
     * @param team Objeto contendo os inimigos e os heróis.
     * @param screenManager Objeto contendo permissão para modificar diretamente a tela.
     */
    public Battle(Teams team, ScreenManager screenManager)
    {
        this.team = team;
        this.screenManager = screenManager;
        screenManager.clearScreen();
        running = true;
        turno = 0;

        turnManager = new TurnManager(team);

        effectSubscribers = new HashMap<>();
        effectSubscribers.put(Battle.Event.turnStart, new HashMap<>());
        effectSubscribers.put(Battle.Event.duringAction, new HashMap<>());
        effectSubscribers.put(Battle.Event.turnEnd, new HashMap<>());

        deadEntities = new Vector<>();

        screenManager.BattleScreen();
    }

    /**
     * Método para anunciar um novo texto na tela.
     */
    protected void announce(String annoucement){
        screenManager.announce(annoucement);
        screenManager.drawScreen(team.getHeroes(), team.getEnemies());
        screenManager.wait(1500);
    }

    /**
     * Loop principal da batalha.
     * @return Retorna true caso o jogador tenha sido vitorioso.
     */
    public boolean startBattle(){

        for(Hero hero : team.getHeroes()){
            hero.shuffleDeck();
        }

        while (running) {

            if(turnManager.shouldEndRound()){
                startNewRound();
            }
        
            startNewTurn();

            if(team.shouldEndGame()){
                break;
            }

            if(!currentEntity.canDoAction()){
                announce(String.format("%s não consegue se mover !!", currentEntity.getName()));
                currentEntity.setCanDoAction(true);
                continue;
            }

            announce("Turno de " + currentEntity.getName());
            screenManager.clearAnnounce();

            if(currentEntity.isHero()){
                heroTurn();
            } else {
                enemyTurn();
            }

            turno++;
            turnManager.removeDead(deadEntities);
            team.removeDeadEntities(deadEntities);

            if(team.shouldEndGame())
                break;
        }

        if(team.getEnemies().size() == 0){
            team.getHeroes().get(0).increaseCurrencyBy(40);
            return true;
        } else{
            return false;
        }
    }

    /**
     * Método faz a rotina de um novo Round.
     */
    protected void startNewRound(){

        turnManager.setTurnOrder();

        selectEnemyActions();
    }

    protected void selectEnemyActions(){

        for(Enemy enemy : team.getEnemies()){
            enemy.selectAttackMove(team.getRandomHero());
        }
    }

    /** 
     * Método que inica a rotina de um novo turno.
    */
    protected void startNewTurn()
    {
        turnManager.startTurn();

        currentEntity = turnManager.getNext();

        currentEntity.newTurn();

        notifyEffects(Event.turnStart, currentEntity); //Efeitos inicio do turno.
    }

    /**
     * Inicia um turno de herói.
     */
    protected void heroTurn(){

        Hero hero = (Hero) currentEntity;
        drawCards(hero);

        while(!turnManager.isTurnFinished())
        {
            int index;

            while(true){

                index = selectMainOption();
                    
                switch (index) {
                    case 0:
                        useCardOption();
                        break;
                    case 1:
                        turnManager.endTurn();
                        break;
                    case 2:
                        examineOption();
                        break;
                }
                break;
            }
        
        if(team.shouldEndGame())
            break;
        }

        hero.discardCards();
    }

    /**
     * Inicia um turno de um inimigo.
     */
    protected void enemyTurn(){
        Enemy enemy = (Enemy) currentEntity;

        if(enemy.getTargetType() == TargetType.Enemies){
            enemy.changeTarget(team.getRandomEnemy());
        }

        announce(String.format("%s usou %s!\n", enemy.getName(), enemy.getAction()));

        InitialEntity enemyInitialStates = new InitialEntity(enemy.getHealth(), enemy.getShield(), enemy.getStatusEffects());

        if(enemy.getTarget() != null){

            Entity target = enemy.getTarget();

            InitialEntity targetInitialStates = new InitialEntity(target.getHealth(), target.getShield(), target.getStatusEffects());

            enemy.act(this);

            warnNewState(enemyInitialStates, enemy);      // Checa a mudança de estado no inimigo.

            if(target != enemy){
                warnNewState(targetInitialStates, enemy);       // Checa a mudança de estado no alvo.
            }

        } else{
            enemy.act(this);
            warnNewState(enemyInitialStates, enemy);      // Checa a mudança de estado no inimigo.
        }
        
        screenManager.clearAnnounce();

        team.removeDeadEntities(deadEntities);
    }

    /**
     * Método realizar a ação de puxar cartas.
     */
    protected void drawCards(Hero hero)
    {
        int cardsCount = CARDS_TO_DRAW;

        if(hero.getBuyDeckSize() < cardsCount){
            int diff = cardsCount - hero.getBuyDeckSize();

            announce(String.format("%s puxou %d cartas \n", hero.getName(), hero.getBuyDeckSize()));
            announce("Baralho de compra foi reembaralhado !\n");
            announce(String.format("%s puxou %d cartas \n", hero.getName(), diff));
        } else {
            announce(String.format("%s puxou %d cartas\n", hero.getName(), cardsCount));
        }

        screenManager.clearAnnounce();
        hero.drawCards(4);
    }

    /**
     * Método para escolher uma carta para usar.
     * @param heroCards Cartas do herói para seleção.
     * @param actualSelection Seleção atual para efeito memória.
     * @return Retorna o indice da carta selecionada
     */
    protected int chooseCard(Vector<Card> heroCards, int actualSelection){

        int chosenCardIndex = actualSelection;

        while(true){
            screenManager.selectCard(chosenCardIndex);
            screenManager.showCards(heroCards);
            screenManager.drawScreen(team.getHeroes(), team.getEnemies());

            KeyStroke key = screenManager.getInputScreen().getKey();

            if(key.getKeyType() == KeyType.Enter){
                return chosenCardIndex;
            }
            else if(key.getKeyType() == KeyType.ArrowRight){
                chosenCardIndex = (chosenCardIndex + 1) % (heroCards.size() + 1);
            }
            else if(key.getKeyType() == KeyType.ArrowLeft){
                chosenCardIndex  = (chosenCardIndex + heroCards.size()) % (heroCards.size() + 1);
            }
        }
    }

    /**
     * Método para escolher uma opção no menu de usar carta.
     * @param heroCards Cartas do herói para manter as cartas na tela.
     * @return Retorna o indice da opção do menu.
     */
    int chooseUseCardMenu(Vector<Card> heroCards){

        int chosenOption = 0;

        while(true){

            screenManager.select(chosenOption);
            screenManager.showCardOption(heroCards);
            screenManager.drawScreen(team.getHeroes(), team.getEnemies());

            KeyStroke key = screenManager.getInputScreen().getKey();

            if(key.getKeyType() == KeyType.Enter){
                return chosenOption;
            }
            else if(key.getKeyType() == KeyType.ArrowUp){
                chosenOption = (chosenOption + 1) % 2;
            }
            else if(key.getKeyType() == KeyType.ArrowDown){
                chosenOption  = (chosenOption  - 1 + 2) % 2;
            }
        }
    }

    /**
     * Função para a ação de usar carta.
     S*/
    protected void useCardOption()
    {
        int chosenEntity = 0;
        int chosenOption = 0;
        int chosenCardIndex = 0;

        Hero hero = (Hero) currentEntity;
        Vector<Entity> targets = new Vector<>();

        Vector<Card> heroCards = hero.getHandCards();

        while(true){

            if(!hero.isHandEmpty()){

                chosenCardIndex = chooseCard(heroCards, chosenCardIndex);

                if(chosenCardIndex == heroCards.size()){        // Opção voltar da escolha de cartas.
                    return;
                }

                chosenOption = chooseUseCardMenu(heroCards);

                if(chosenOption == 1){      // Opção voltar da escolha do menu de usar carta.
                    continue;
                }

                Card chosenCard = hero.getCard(chosenCardIndex);

                if(hero.getMana() < hero.getCard(chosenCardIndex).getCost()){
                    screenManager.clearAnnounce();
                    announce("Você não tem mana suficiente !");
                    screenManager.clearAnnounce();
                    return; 
                }

                chosenEntity = 0;

                if(chosenCard.getTargetType() == Card.TargetType.Enemies)
                {
                    chosenEntity = chooseEnemy();
                    
                    targets.add(team.getEnemies().get(chosenEntity));
                }
                else if(chosenCard.getTargetType() == Card.TargetType.Allies)
                {
                    chosenEntity = chooseHero();

                    targets.add(team.getHeroes().get(chosenEntity));
                }
                else if(chosenCard.getTargetType() == Card.TargetType.Self)
                {
                    targets.add(currentEntity);
                }
                else if(chosenCard.getTargetType() == Card.TargetType.AllEnemies){
                    for(Entity target : team.getEnemies()){
                        targets.add(target);
                    }
                }

                HashMap<Entity, InitialEntity> entityStates = new HashMap<Entity, InitialEntity>();

                for(Entity target : targets){

                    entityStates.put(target, new InitialEntity(target.getHealth(), target.getShield(),
                    target.getStatusEffects()));

                    announce(String.format("%s usou %s em %s", hero.getName(), chosenCard.getName(), target.getName()));
                }

                if(chosenCard instanceof DamageCard){
                    boolean critical = hero.criticalHit();

                    if(critical){
                        announce("CRITICAL HIT !!!");
                    }

                    hero.useCard(chosenCardIndex, targets, critical, currentEntity.getExtraDamage());
                } else {
                    hero.useCard(chosenCardIndex, targets, false, currentEntity.getExtraDamage());
                }

                chosenCard.applyEfects(this);

                for(Entity target : targets){
                    warnNewState(entityStates.get(target), target);
                }
                
                hero.reduceMana(chosenCard.getCost());

                screenManager.resetSelection();
                screenManager.clearAnnounce();

                team.removeDeadEntities(deadEntities);
                turnManager.removeDead(deadEntities);
            } else {
                screenManager.clearAnnounce();
                announce("Você está sem cartas na mão !!!");
                screenManager.clearAnnounce();    
            }
            break;
        }
    }

    /**
     * Método para a opção de examinar uma entidade.
     */
    protected void examineOption(){

        CommandInvoker commandInvoker = CommandInvoker.getCommandInvoker();
        MatrixTraversal matrixTraversal = MatrixTraversal.getMatrixTraversal();

        Vector<Vector<ClickableCommand>> matrix = new Vector<>();

        matrixTraversal.setMatrix(matrix, 2, team.getEnemies().size());
        matrixTraversal.matrixRefresh(0, 0);

        while(true){
            screenManager.battleSelect(matrixTraversal.selectedValueCoord());
            screenManager.drawScreen(team.getHeroes(), team.getEnemies());

            String str = screenManager.getInputScreen().keyTransform();

            if(str.equals("ENTER")){
                screenManager.examineOption(team.getHeroes(), team.getEnemies(), matrixTraversal.selectedValueCoord()[0]);
                screenManager.drawScreen(team.getHeroes(), team.getEnemies());
                screenManager.resetSelection();
                screenManager.getInputScreen().getKey();
                break;
            }

            screenManager.wait(30);
            commandInvoker.selectCommand(str);
        }
    }

    /**
     * Método para obter uma opção do menu principal.
     * @param actualSelection Variável 
     * @return Retorna a opção selecionada.
     */
    protected int selectMainOption(){

        int index = 0;

        while(true){
            screenManager.select(index);
            screenManager.showOptions();
            screenManager.drawScreen(team.getHeroes(), team.getEnemies());

            KeyStroke key = screenManager.getInputScreen().getKey();

            if(key.getKeyType() == KeyType.ArrowDown){
                index = (index + 1) % 3;
            }
            else if(key.getKeyType() == KeyType.ArrowUp){
                index = (index + 2) % 3;
            }
            else if(key.getKeyType() == KeyType.ArrowRight){
                index = (index + 2) % 3;
            }
            else if(key.getKeyType() == KeyType.ArrowLeft){
                index = (index + 1) % 3;
            }
            else if(key.getKeyType() == KeyType.Enter){
                return index;
            }
        }
    }

    /**
     * Método para escolher um inimigo.
     * @return Retorna o indice do inimigo selecionado.
     */
    protected int chooseEnemy(){

        int index = 0;

        while(true){
            screenManager.selectEnemy(index);
            screenManager.drawScreen(team.getHeroes(), team.getEnemies());

            KeyStroke key = screenManager.getInputScreen().getKey();

            if(key.getKeyType() == KeyType.Enter){
                break;
            }
            else if(key.getKeyType() == KeyType.ArrowDown){
                index = (index + 1) % team.getEnemies().size();
            }
            else if(key.getKeyType() == KeyType.ArrowUp){
                index  = (index  - 1 + team.getEnemies().size()) % team.getEnemies().size();
            }
        }

        return index;
    }

    /**
     * Método para escolher um herói.
     * @return Retorna o indice do inimigo selecionado.
     */
    protected int chooseHero(){

        int index = 0;

        while(true){
            screenManager.selectHero(index);
            screenManager.drawScreen(team.getHeroes(), team.getEnemies());

            KeyStroke key = screenManager.getInputScreen().getKey();

            if(key.getKeyType() == KeyType.Enter){
                break;
            }
            else if(key.getKeyType() == KeyType.ArrowDown){
                index = (index + 1) % team.getHeroes().size();
            }
            else if(key.getKeyType() == KeyType.ArrowUp){
                index  = (index  - 1 + team.getHeroes().size()) % team.getHeroes().size();
            }
        }

        return index;
    }

    /**
     * Método para anunciar diferenças entre principais atributos.
     * @param iHealth Vida inicial do alvo.
     * @param iShield Shield inicial do alvo.
     * @param entity Alvo para anunciar as diferenças.
     */
    protected void warnNewState(InitialEntity initialStates, Entity entity){

        int deltaHP = entity.getHealth() - initialStates.getInitialHealth();
        int deltaSP = entity.getShield() - initialStates.getInitialShield();

        if(deltaHP < 0){
            announce(String.format("%s sofreu %d de dano !\n", entity.getName(), deltaHP * (-1)));
        }
        else if(deltaHP > 0) {
            announce(String.format("%s recebeu %d de vida", entity.getName(), deltaHP));
        }
        if(deltaSP > 0){
            announce(String.format("%s recebeu %d pontos de shield !\n", entity.getName(), deltaSP));
        }
        else if(deltaSP < 0 && entity.getHealth() > 0) {
            announce(String.format("%s bloqueou %d de dano", entity.getName(), deltaSP * (-1)));
        }

        for(String effect : entity.getStatusEffects().keySet()){
            if(!initialStates.getInitialEffects().containsKey(effect)){
                announce(String.format("%s foi afetado com %s", entity.getName(), effect));
            }
        }
    }

    @Override
    public void addSubscriber(Battle.Event e, Entity entity, Effect effect)
    {
        List<Effect> subscribers = effectSubscribers.get(e).get(entity);

        if(subscribers == null){
            effectSubscribers.get(e).put(entity, new Vector<>());
        }

        subscribers = effectSubscribers.get(e).get(entity);

        subscribers.add(effect);
    }

    @Override
    public void removeSubscriber(Event e, Entity entity, Effect effect)
    {
        List<Effect> subscribers = effectSubscribers.get(e).get(entity);
        subscribers.remove(effect);
    }

    @Override
    public void notifyEffects(Event e, Entity entity){

        List<Effect> subscribers = effectSubscribers.get(e).get(entity);

        if (subscribers == null) {
            return;
        }

        List<Effect> expiredEffects = new Vector<>();

        for(Effect effect : subscribers){

            int IHealth = effect.getOwner().getHealth();
            int IShield = effect.getOwner().getShield();

            InitialEntity initialStates = new InitialEntity(IHealth, IShield, effect.getOwner().getStatusEffects());

            effect.applyEffect();

            if(effect.getStacks() <= 0){
                expiredEffects.add(effect);
            }

            announce(String.format("%s %s", entity.getName(), effect.getWarning()));

            warnNewState(initialStates, effect.getOwner());

            team.removeDeadEntities(deadEntities);
            turnManager.removeDead(deadEntities);
        }
        
        screenManager.clearAnnounce();

        for(Effect effect : expiredEffects){
            entity.removeEffect(effect);
            removeSubscriber(e, entity, effect);
        }
    }

    @VisibleForTesting
    /**
     * Metodo apenas para teste unitario
     * @return Retorna a entidade atual a jogar
     */
    protected Entity getCurrentEntity()
    {
        return currentEntity;
    }
    @VisibleForTesting
    /**
     * Metodo para teste unitario
     * Define uma nova entidade atual para mockar um player
     */
    void setCurrentEntity(Entity entity)
    {
        currentEntity = entity;
    }
}

