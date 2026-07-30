package smashcards.UI;

import java.util.Iterator;
import java.util.Vector;

import org.jgrapht.Graph;
import org.jgrapht.graph.DefaultEdge;
import org.jgrapht.traverse.DepthFirstIterator;

import smashcards.Cards.Card;

import com.googlecode.lanterna.Symbols;
import com.googlecode.lanterna.TerminalPosition;
import com.googlecode.lanterna.TerminalSize;
import com.googlecode.lanterna.graphics.TextGraphics;
import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.input.KeyType;

import smashcards.Entities.Hero;
import smashcards.Event.ScreenInput;
import smashcards.Event.Bonfire.BonfireActions.LevelUpAuxiliar;
import smashcards.Event.Bonfire.BonfireActions.MarketCard;
import smashcards.Map.GameMap;
import smashcards.Map.Stage;
import smashcards.Entities.Enemy;
import smashcards.UI.Resolution.ResolutionSize;
import smashcards.UI.SpecialEvents.BattleEvents.ActionSelector;
import smashcards.UI.SpecialEvents.BattleEvents.BattleStatus;
import smashcards.UI.SpecialEvents.BattleEvents.BattleWatch;
import smashcards.UI.SpecialEvents.BonfireEvents.BonfireEvent;
import smashcards.UI.SpecialEvents.BonfireEvents.LevelUpEvent;
import smashcards.UI.SpecialEvents.BonfireEvents.MarketEvent;

/**
 * Classe que gerencia a tela do jogo.
 */
public class ScreenManager {

    private LanternScreen lscreen;

    static private int gameScreen_x;
    static private int gameScreen_y;

    private BattleWatch battleWatch;
    private BattleStatus battleStatus;
    private ActionSelector actionSelector;

    private ScreenInput screenInput;

    /**
     * Instancia o gerenciador para a tela do jogo.
     */
    public ScreenManager(){
        lscreen = new LanternScreen(ResolutionSize.WINDOW.getColumn(), 
                                    ResolutionSize.WINDOW.getRow());
        lscreen.Init();
        gameScreen_x = lscreen.getColumns() - 1;
        gameScreen_y = lscreen.getRows() - 1;

        screenInput = new ScreenInput(lscreen);
    }

    /**
     * Inicia as classes auxiliares de gerenciamento de tela para a batalha.
     */
    public void BattleScreen()
    {
        battleWatch = new BattleWatch(1, 1, gameScreen_x - 2, gameScreen_y / 3 + 2);
        battleStatus = new BattleStatus(1, gameScreen_y / 3 + 4, gameScreen_x - 2, gameScreen_y / 3 - 3);
        actionSelector = new ActionSelector(1 , 2 * gameScreen_y / 3 + 2 , gameScreen_x - 2, gameScreen_y / 3 - 3);
    }

    public static int getScreenWidth(){
        return gameScreen_x;
    }

    public static int getScreenLenght(){
        return gameScreen_y;
    }

    public ScreenInput getInputScreen(){
        return screenInput;
    }

    /**
     * Método que desenha telas padrões do jogo.
     * @param heroes Vetor de heróis para desenhar os dados.
     * @param enemies Vetor de inimigos para desenhar os dados.
     */
    public void drawScreen(Vector<Hero> heroes, Vector<Enemy> enemies)
    {
        getScreenText().drawRectangle(new TerminalPosition(0, 0), new TerminalSize(lscreen.getColumns(),
        lscreen.getRows()), Symbols.DOUBLE_LINE_HORIZONTAL);

        battleWatch.draw(getScreenText());
        battleStatus.draw(getScreenText());
        actionSelector.draw(getScreenText());

        drawData(heroes, enemies);

        drawEntities(heroes, enemies);

        lscreen.refresh();
        lscreen.clear();
    }

    /**Metodo para limpar a tela, algumas chamadas esqucem de fazer */
    public void clearScreen()
    {
        lscreen.clear();
    }

    /**
     * Obtem o controlador de texto da tela.
     * @return TextGraphics para poder controlar o texto da tela.
     */
    public TextGraphics getScreenText(){
        return lscreen.getGraphics();
    }

    /**
     * Desenha as entidades na tela.
     * @param heroes Vetor de heróis contendo os heróis vivos.
     * @param enemies Vetor de inimigos contendo os inimigos vivos.
     */
    public void drawEntities(Vector<Hero> heroes, Vector<Enemy> enemies){
        battleWatch.drawEntities(getScreenText(), heroes, enemies);
    }

    /**
     * Desenha os status das entidades na tela.
     * @param heroes Vetor de heróis contendo os heróis vivos.
     * @param enemies Vetor de inimigos contendo os inimigos vivos.
     */
    public void drawData(Vector<Hero> heroes, Vector<Enemy> enemies){
        battleStatus.drawData(getScreenText(), heroes, enemies);
    }

    /**
     * Seleciona uma opção na tela.
     * @param index Indice da opção selecionada.
     */
    public void select(int index){
        actionSelector.select(index);
    }

    /**
     * Reseta todas as seleções.
     */
    public void resetSelection(){
        actionSelector.resetSelection();
        battleStatus.resetSelections();
    }

    /**
     * Adiciona uma linha de anúncio.
     * @param announcement String a ser anunciada.
     */
    public void announce(String announcement){
        actionSelector.Announce(getScreenText(), announcement);
    }

    /**
     * Limpa todos os textos de anuncio anteriores.
     */
    public void clearAnnounce(){
        actionSelector.clearAnnounce();
    }

    /**
     * Seleciona um herói na tela.
     * @param index Indice do herói selecionado.
     */
    public void selectHero(int index){
        battleStatus.selectHero(index);
    }

    /**
     * Seleciona um inimigo na tela.
     * @param index Indice do inimigo selecionado.
     */
    public void selectEnemy(int index){
        battleStatus.selectEnemy(index);
    }

    /**
     * Seleciona uma entidade qualquer na tela.
     * @param index Indice do entidade selecionada.
     */
    public void battleSelect(Integer[] index){
        battleStatus.select(index);
    }

    /**
     * Seleciona uma carta na tela.
     * @param index Indice da carta selecionada.
     */
    public void selectCard(int index){
        actionSelector.selectCard(index);
    }

    /**
     * Desenha o menu de opções na tela.
     */
    public void showOptions(){
        actionSelector.showOptions(getScreenText());
    }

    /**
     * Desenha o menu de seleção de cartas.
     * @param cards Cartas para serem desenhadas.
     */
    public void showCardOption(Vector<Card> cards){
        actionSelector.selectCardOption(getScreenText(), cards);
    }

    /**
     * Desenha as cartas na tela.
     * @param cards Cartas da mão do jogador para serem mostradas.
     */
    public void showCards(Vector<Card> cards){
        actionSelector.showCards(getScreenText(), cards);
    }

    /**
     * Opção para examinar uma entidade e obter seus status.
     * @param heroes Vetor de heróis para mostrar as informações.
     * @param enemies Vetor de inimigos para mostrar as informações.
     * @param index Indice da entidade selecionada.
     */
    public void examineOption(Vector<Hero> heroes, Vector<Enemy> enemies, int index){
        actionSelector.examineOption(getScreenText(), heroes, enemies, index);
    }

    /**
     * Método para pausar a execução da tela por um tempo.
     * @param time Tempo de pausa.
     */
    public void wait(int time){
        try{
            Thread.sleep(time);
        } catch(InterruptedException e){
            e.printStackTrace();
        }
    }

    public void printMap(GameMap gameMap){

        lscreen.clear();

        getScreenText().putString(gameScreen_x / 2 - 16, gameScreen_y - 33, " ----------------    ----------------");
        getScreenText().putString(gameScreen_x / 2 - 16, gameScreen_y - 32, "/                   |                \\");
        getScreenText().putString(gameScreen_x / 2 - 17, gameScreen_y - 31, "/                  |                   \\");

        getScreenText().putString(gameScreen_x / 2 - 18, gameScreen_y - 27, "|                   |                   |");

        getScreenText().putString(gameScreen_x / 2 - 18, gameScreen_y - 23, "\\                   |                   /");
        getScreenText().putString(gameScreen_x / 2 - 17, gameScreen_y - 22, "\\                                     /");
        getScreenText().putString(gameScreen_x / 2 - 16, gameScreen_y - 21, "-----------------    ----------------");
        getScreenText().putString(gameScreen_x / 2 - 16, gameScreen_y - 20, "/                   |                \\");
        getScreenText().putString(gameScreen_x / 2 - 17, gameScreen_y - 19, "/                  |                  \\");

        getScreenText().putString(gameScreen_x / 2, gameScreen_y - 11, "  |");

        getScreenText().putString(gameScreen_x / 2 - 18, gameScreen_y - 11, "\\                   |                   /");
        getScreenText().putString(gameScreen_x / 2 - 17, gameScreen_y - 10, "\\                                     /");
        getScreenText().putString(gameScreen_x / 2 - 16, gameScreen_y - 9, "-----------------    ----------------");

        getScreenText().putString(gameScreen_x / 2 - 18, gameScreen_y - 15, "|                   |                   |");

        Graph<Stage, DefaultEdge> graph = gameMap.getGraph();

        Iterator<Stage> iter = new DepthFirstIterator<Stage, DefaultEdge>(graph);

        while (iter.hasNext()) {
            Stage vertex = iter.next();

            vertex.draw(getScreenText());
        }

        lscreen.refresh();
        lscreen.clear();
    }

   
    /**
     * Mostra um launcher simples com duas opções: New Game e Load game.
     * O usuário só pode navegar com as setas para cima/baixo e selecionar com Enter.
     * @return String com a escolha: "New Game" ou "Load game"
     */
    public String showLauncher(){
        int index = 0;
        boolean selecting = true;
        String choice = "";

        while(selecting){
            
            // Lógica de desenho procedural com posições hardcoded iguais ao printMap
            if (index == 0) {
                getScreenText().putString(gameScreen_x / 2 - 6, gameScreen_y / 2 - 1, "> New Game");
                getScreenText().putString(gameScreen_x / 2 - 6, gameScreen_y / 2 + 1, "  Load game");
            } else {
                getScreenText().putString(gameScreen_x / 2 - 6, gameScreen_y / 2 - 1, "  New Game");
                getScreenText().putString(gameScreen_x / 2 - 6, gameScreen_y / 2 + 1, "> Load game");
            }

            lscreen.refresh();
            lscreen.clear();

            KeyStroke key = screenInput.getKey();
            
            if (key != null) {
                if (key.getKeyType() == KeyType.ArrowUp) {
                    if (index == 1) {
                        index = 0;
                    }
                }
                
                if (key.getKeyType() == KeyType.ArrowDown) {
                    if (index == 0) {
                        index = 1;
                    }
                }
                
                if (key.getKeyType() == KeyType.Enter) {
                    if (index == 0) {
                        choice = "New Game";
                    } else {
                        choice = "Load game";
                    }
                    selecting = false;
                }
            }
        }
        
        return choice;
    }

    public void printLoadScreen()
    {
        getScreenText().putString(gameScreen_x / 2 - 16, gameScreen_y - 33, " ----------------    ----------------");
    }

    /**
     * Exibe uma mensagem simples de vitória no centro da tela e espera Enter.
     */
    public void VictoryMessage()
    {
        TextGraphics tg = getScreenText();
        String line1 = "YOU WIN!";
        String line2 = "Press Enter to exit...";

        int cx = gameScreen_x / 2;
        int cy = gameScreen_y / 2;

        tg.putString(cx - line1.length() / 2, cy - 1, line1);
        tg.putString(cx - line2.length() / 2, cy + 1, line2);

        lscreen.refresh();

        while(true){
            KeyStroke key = screenInput.getKey();
            if(key != null && key.getKeyType() == KeyType.Enter){
                break;
            }
        }

        lscreen.clear();
        lscreen.refresh();
    }

    /**
     * Exibe uma mensagem simples de derrota no centro da tela e espera Enter.
     */
    public void DefeatMessage()
    {
        TextGraphics tg = getScreenText();
        String line1 = "YOU LOSE...";
        String line2 = "Press Enter to exit...";

        int cx = gameScreen_x / 2;
        int cy = gameScreen_y / 2;

        tg.putString(cx - line1.length() / 2, cy - 1, line1);
        tg.putString(cx - line2.length() / 2, cy + 1, line2);

        lscreen.refresh();

        while(true){
            KeyStroke key = screenInput.getKey();
            if(key != null && key.getKeyType() == KeyType.Enter){
                break;
            }
        }

        lscreen.clear();
        lscreen.refresh();
    }

    /**
     * Abre o evento de fogueira
     * @param selectedCoord coordenadas selecionadas na matriz
     */
    public void openBonfire(Integer[] selectedCoord)
    {
        BonfireEvent.bonfireBox(lscreen, selectedCoord);
    }

    /**
     * Abre a secao de upar o nivel
     */
    public void openLevelUpMenu(Vector<LevelUpAuxiliar> matrix, Integer[] selectedCoords, int currency, int cost)
    {
        LevelUpEvent.openLevelUpMenu(lscreen, selectedCoords,matrix,currency, cost); 
    }

    public void openMarketMenu(Integer[] position, int currency, Vector<Vector<MarketCard>> marketCards)
    {
        MarketEvent.openMarketMenu(lscreen, position, currency, marketCards);
    }

    public void closeInventory()
    {
        lscreen.clear();
    }
}
