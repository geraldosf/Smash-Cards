package smashcards.Entities.Enemies;
import java.util.Random;

import com.googlecode.lanterna.graphics.TextGraphics;

import smashcards.Moves.HolyShield;
import smashcards.Entities.Enemy;
import smashcards.Entities.Entity;
import smashcards.Event.Publisher;
import smashcards.Moves.Bless;
import smashcards.Moves.Slash;
import smashcards.UI.Designer;

/**
 * Classe que implementa um inimigo Knight.
 */
public class Knight extends Enemy {
    
    /**
     * Instancia um novo inimigo Knight.
     */
    public Knight(){
        super("Knight", 150, 30, 20);
    }

    @Override
    public void draw(TextGraphics tg){
        Designer.drawKnight(tg, x, y);
    }

    @Override
    public void selectAttackMove(Entity target){

        if(statusEffects.containsKey("SacredJudgment")){
            move = new Slash(this, target);
            return;
        }

    Random random = new Random();

    int action = random.nextInt(3);

        switch(action){
            case 0:
                move = new HolyShield(this, target);
                break;
            case 1:
                move = new Slash(this, target);
                break;
            case 2:
                move = new Bless(this, target);
                break;
            default:
                break;
        }
    }

    /**
     * Factory method for Random so tests can override / inject deterministic behavior.
     * Protected to allow tests to subclass Knight and provide a custom Random.
     */
    protected Random createRandom() {
        return new Random();
    }

    @Override
    public void act(Publisher publisher){
        
        move.act();
        move.applyEfects(publisher);
        move = null;
        resetExtraDamage();
    }
}
