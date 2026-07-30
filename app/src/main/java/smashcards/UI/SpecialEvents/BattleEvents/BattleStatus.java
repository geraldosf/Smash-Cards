package smashcards.UI.SpecialEvents.BattleEvents;

import java.util.Vector;

import com.googlecode.lanterna.graphics.TextGraphics;

import smashcards.GameObject;
import smashcards.Effects.Effect;
import smashcards.Entities.Hero;
import smashcards.UI.Designer;
import smashcards.Entities.Enemy;
import smashcards.Entities.Entity;

/**
 * Classe que gerencia a divisão que desenha os status das entidades.
 */
public class BattleStatus extends GameObject{

    private int size_x;
    private int size_y;

    private int enemySelection;
    private int heroSelection;
    private Integer[] selection;

    private String selectArrow = "-->";
    
    /**
     * Inicia uma instancia da divisão de status.
     * @param x Posição x na tela.
     * @param y Posição y na tela.
     * @param size_x Tamanho x da divisão de status.
     * @param size_y Tamanho y da divisão de status.
     */
    public BattleStatus(int x, int y, int size_x, int size_y){

        this.x = x;
        this.y = y;
        this.size_x = size_x;
        this.size_y = size_y;

        selection = new Integer[]{-1, -1};

        enemySelection = -1;
        heroSelection = -1;
    }

    @Override
    public void draw(TextGraphics tg) {
        Designer.drawBox(tg, x, y, size_x, size_y,false);
        //mode = Mode.None;
    }

    /**
     * Método para desenhar as informações das entidades na tela.
     * @param tg Controlador de texto da tela.
     * @param heroes Vetor de heróis para obter os dados.
     * @param enemies Vetor de inimigos para obter os dados.
     */
    public void drawData(TextGraphics tg, Vector<Hero> heroes, Vector<Enemy> enemies){

        int i = 0;
        int j = 0;

        int hero_side_x = x + 5;
        int enemy_side_x = x + 80;

        for(Hero hero : heroes){

            if(selection[1] == 0){
                selection[0] = selection[0] % heroes.size();
            }

            if(heroSelection == i || (selection[0] == j && selection[1] == 0)){
                tg.putString(hero_side_x - 4, y + 1 + (3 * i), selectArrow);
            } else{
                tg.putString(hero_side_x - 4, y + 1 + (3 * i), "   ");
            }

            int spacing = 0;

            tg.putString(hero_side_x + spacing, y + 1 + (3 * i), hero.getName());
            spacing += 15;
            tg.putString(hero_side_x + spacing, y + 1 + (3 * i), "HP:");
            tg.putString(hero_side_x + spacing, y + 2 + (3 * i), "SP:");
            tg.putString(hero_side_x + spacing, y + 3 + (3 * i), "MP:");
            spacing += 4;
            Designer.drawHealthBar(tg, hero.getHealth(), hero.getMaxHealth(), hero_side_x + spacing, y + 1 + (3 * i));
            Designer.drawShieldBar(tg, hero.getShield(), hero_side_x + spacing, y + 2 + (3 * i));
            Designer.drawManaBar(tg, hero.getMana(), hero.getMaxMana(), hero_side_x + spacing, y + 3 + (3 * i));
            spacing += 33;

            for(Effect effect : hero.getStatusEffects().values()){
                String symbol = effect.getSymbol();
                tg.putString(hero_side_x + spacing, y + 1 + (3 * i), symbol);
                tg.putString(hero_side_x + spacing, y + 2 + (3 * i), String.valueOf(effect.getStacks()));
                spacing += symbol.length() + 1;
            }
  
            i++;
            j++;
        }

        i = 0;
        j = 0;

        for(Entity entity : enemies){

            Enemy enemy = (Enemy) entity;

            if(enemySelection == i || (selection[0] == j && selection[1] == 1)){
                tg.putString(enemy_side_x - 4, y + 1 + (3 * i), selectArrow);
            } else{
                tg.putString(enemy_side_x - 4, y + 1 + (3 * i), "   ");
            }

            int spacing = 0;

            tg.putString(enemy_side_x + spacing, y + 1 + (3 * i), enemy.getName());
            spacing += 15;
            tg.putString(enemy_side_x + spacing, y + 1 + (3 * i), "HP:");
            tg.putString(enemy_side_x + spacing, y + 2, "SP:");
            spacing += 4;
            Designer.drawHealthBar(tg, enemy.getHealth(), enemy.getMaxHealth(), enemy_side_x + spacing, y + 1 + (3 * i));
            Designer.drawShieldBar(tg, enemy.getShield(), enemy_side_x + spacing, y + 2 + (3 * i));
            if(enemy.getAction() != null){
                tg.putString(enemy_side_x + spacing, y + 3 + (3 * i), "Next Action: " + enemy.getAction());
            } else{
                tg.putString(enemy_side_x + spacing, y + 3 + (3 * i), "Next Action: " + "Selecting ...");
            }
            spacing += 33;

            for(Effect effect : enemy.getStatusEffects().values()){
                String symbol = effect.getSymbol();
                tg.putString(enemy_side_x + spacing, y + 1 + (3 * i), symbol);
                tg.putString(enemy_side_x + spacing, y + 2 + (3 * i), String.valueOf(effect.getStacks()));
                spacing += symbol.length() + 1;
            }

            i++;
            j++;
        }
    }

    /**
     * Seleciona um inimigo para mostrar a seta.
     * @param index Indice do inimigo selecionado.
     */
    public void selectEnemy(int index){
        enemySelection = index;
    }

    /**
     * Seleciona um herói para mostrar a seta.
     * @param index Indice do inimigo selecionado.
     */
    public void selectHero(int index){
        heroSelection = index;
    }

    /**
     * Seleciona uma entidade (geral tanto inimigo quanto herói).
     * @param index Indice do inimigo selecionado.
     */
    public void select(Integer[] index){
        selection = index;
    }

    /**
     * Remove todas as seleções.
     */
    public void resetSelections(){
        enemySelection = -1;
        heroSelection = -1;
        selection[0] = -1;
        selection[1] = -1;
    }

}
