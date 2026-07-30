package smashcards.UI.SpecialEvents.BattleEvents;

import java.util.Vector;

import com.googlecode.lanterna.graphics.TextGraphics;

import smashcards.GameObject;
import smashcards.Entities.Entity;
import smashcards.Entities.Hero;
import smashcards.UI.Designer;
import smashcards.Entities.Enemy;

/**
 * Classe que gerencia a divisão que desenha as entidades.
 */
public class BattleWatch extends GameObject{

    private int size_x;
    private int size_y;
    
    /**
     * Inicia uma instancia da divisão de entidades.
     * @param x Posição x na tela.
     * @param y Posição y na tela.
     * @param size_x Tamanho x da divisão de status.
     * @param size_y Tamanho y da divisão de status.
     */
    public BattleWatch(int x, int y, int size_x, int size_y){

        this.x = x;
        this.y = y;
        this.size_x = size_x;
        this.size_y = size_y;
    }

    @Override
    public void draw(TextGraphics tg) {
        
        Designer.drawBox(tg, x, y, size_x, size_y,false);
    }

   /**
     * Desenha as entidades na tela.
     * @param tg Controlador de texto da tela.
     * @param heroes Vetor de heróis contendo os heróis vivos.
     * @param enemies Vetor de inimigos contendo os inimigos vivos.
     */
    public void drawEntities(TextGraphics tg, Vector<Hero> heroes, Vector<Enemy> enemies){

        int i = 0;

        int hero_side_x = 2;
        int enemy_side_x = size_x / 2 + 10;

        for(Entity hero : heroes){
            hero.setPosition(hero_side_x + 40 - (20 * i) , size_y);
            hero.draw(tg);
            i++;
        }

        i = 0;

        for(Entity enemy : enemies){
            enemy.setPosition(enemy_side_x + (20 * i), size_y);
            enemy.draw(tg);
            i++;
        }

    }

}
