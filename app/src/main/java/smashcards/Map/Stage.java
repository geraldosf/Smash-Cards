package smashcards.Map;

import java.util.Random;

import com.google.gson.annotations.Expose;
import com.googlecode.lanterna.TextColor.ANSI;
import com.googlecode.lanterna.graphics.TextGraphics;

import smashcards.GameObject;
import smashcards.Teams;
import smashcards.Command.Command;
import smashcards.Command.CommandReceivers.BonfireCmds.LevelUpCmd;
import smashcards.Command.CommandReceivers.BonfireCmds.MarketCmd;
import smashcards.Command.CommandReceivers.BonfireCmds.MemoriesCmd;
import smashcards.Entities.Hero;
import smashcards.Entities.Enemies.Boss;
import smashcards.Entities.Enemies.DarkMagician;
import smashcards.Entities.Enemies.Knight;
import smashcards.Entities.Enemies.RedArcher;
import smashcards.Event.Battle;
import smashcards.Event.Bonfire.BonfireActions.Market;
import smashcards.UI.Designer;
import smashcards.UI.ScreenManager;

/**
 * Representa um no (estágio) no mapa do jogo.
 * Cada Stage pode ser de dois tipos: combate ou cura, pode ser
 * destacado (highlight) para desenho e pode iniciar encontros
 * (batalhas) quando ativado.
 */
public class Stage extends GameObject{

    enum StageType{
        Healing,
        Combat,
        Temple,
        Market,
        Memory
    }

    @Expose
    private String name;
    @Expose
    private int id;
    @Expose
    private StageType type;

    /**
     * Cria um Stage especial: raiz (start) ou boss final.
     * @param Start true para criar o stage raiz, false para o boss final.
     */
    Stage(boolean Start, boolean Boss,int id)
    {
        if(Start){
            name = "root";
        }
        else if(Boss){
            name = "finalBoss";
        }
        else
        {
            Random random = new Random();

            switch (random.nextInt(5)) {
                case 0:
                    type = StageType.Combat;
                    break;
                case 1:
                    type = StageType.Market;
                    break;
                case 2:
                    type = StageType.Healing;
                    break;
                case 3:
                    type = StageType.Memory;
                    break;
                case 4:
                    type = StageType.Temple;
                    break;
            }
        }
        this.id = id;
    }

    /**
     * Retorna o nome do stage.
     * @return Nome do stage.
     */
    public String getName(){
        return name;
    }

    /**
     * Retorna o tipo do estagio
     * @return retorna de eh de Combat ou Heal
     */
    public StageType getType()
    {
        return type;
    }

    /**
     * Representação em String do stage (nome + id).
     * @return String com nome concatenado ao identificador.
     */
    @Override
    public String toString(){
        return name + id;
    }

    /**
     * Inicia o evento do stage: se for do tipo Combat, popula a equipe inimiga
     * com um número aleatório de inimigos; em seguida inicia a batalha.
     * @param team Equipe do jogador (também usada para adicionar inimigos).
     * @param screenManager Gerenciador de tela necessário para iniciar a batalha.
     */
    public boolean Start(Teams team, ScreenManager screenManager){

        Random random = new Random();

        // Se for o boss final, crie o inimigo Boss explicitamente
        if("finalBoss".equals(this.name)){
            team.addEnemy(new Boss());
        }
        else if(type == StageType.Combat){

            for(int i = 0; i < random.nextInt(2) + 1; i++){

                switch (random.nextInt(3)) {
                    case 0:
                        team.addEnemy(new DarkMagician());
                        break;
                    case 1:
                        team.addEnemy(new Knight());  
                        break; 
                    case 2:
                        team.addEnemy(new RedArcher());  
                    default:
                        break;
                }
            }
        }
        else if(type == StageType.Healing){
            Hero hero = team.getHeroes().get(0);

            hero.addHealth(hero.getMaxHealth());
        }
        else if(type == StageType.Market){
            Market.getMarket(screenManager, team).showMarket();
        }
        else if(type == StageType.Temple){

            new LevelUpCmd(screenManager, team).click();
        }
        else if(type == StageType.Memory){

            new MemoriesCmd(screenManager, team).click();;
        }

        // startBattle() retorna true se o jogador venceu a batalha
        boolean victory =  new Battle(team, screenManager).startBattle();
        if(victory) 
            team.getHeroes().get(0).increaseCurrencyBy(40);
        return victory;
    }

    /**
     * Desenha o stage na tela 
     * Se o stage estiver destacado (`highlight`), altera a cor antes de desenhar.
     * Exibe C pra estágios de combate e H pra estágios de cura.
     * @param tg Objeto `TextGraphics` usado para desenho na tela.
     */
    @Override
    public void draw(TextGraphics tg) {
  
        Designer.drawBox(tg, x, y, 4, 2, highlight);

        if(type == StageType.Combat){
            tg.putString(x + 2, y + 1, "C");
        }
        else if(type == StageType.Healing){
            tg.putString(x + 2, y + 1, "H");
        }
        else if(type == StageType.Market){
            tg.putString(x + 2, y + 1, "M"); 
        }
        else if(type == StageType.Temple){
            tg.putString(x + 2, y + 1, "T"); 
        }
        else if(type == StageType.Memory){
            tg.putString(x + 2, y + 1, "P"); 
        }


        tg.setForegroundColor(ANSI.WHITE);

        highlight = false;
    }

    public int getId()
    {
        return id;
    }
}
