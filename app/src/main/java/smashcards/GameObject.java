package smashcards;

import com.google.gson.annotations.Expose;
import com.googlecode.lanterna.graphics.TextGraphics;

/**
 * Classe que define um objeto que possa ser desenhado.
 */
public abstract class GameObject {

    /**
     * Variáveis de posição na tela.
     */
    @Expose
    protected int x;
    @Expose
    protected int y;

    protected boolean highlight;

    /**
     * Inicializa os objetos para a origem.
     */
    public GameObject(){
        x = 0;
        y = 0;

        highlight = false;
    }

    /**
     * Marca o stage para destaque (usado pelo método draw para renderização).
     */
    public void highlight(){
        highlight = true;
    }

    public boolean isHighlighted(){
        if(highlight){
            return true;
        }

        return false;
    }

    /**
     * Método para desenhar o objeto na tela.
     * @param tg Controlador de texto da tela.
     */
    public abstract void draw(TextGraphics tg);

    /**
     * Método para posicionar o objeto na tela.
     * @param x Posição x na tela.
     * @param y Posição y na tela.
     */
    public void setPosition(int x, int y){
        this.x = x;
        this.y = y;
    }
}
