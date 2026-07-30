package smashcards.Entities.Enemies;

import java.util.Random;

import com.googlecode.lanterna.graphics.TextGraphics;

import smashcards.Entities.Enemy;
import smashcards.Entities.Entity;
import smashcards.Moves.Fireball;
import smashcards.Moves.Firewall;
import smashcards.Moves.IceFreeze;
import smashcards.UI.Designer;

public class DarkMagician extends Enemy{

    public DarkMagician(){
        super("DarkMagician", 75, 50,25);
    }
    

    @Override
    public void draw(TextGraphics tg){
        Designer.drawDarkMage(tg, x, y);
    }

    @Override
    public void selectAttackMove(Entity target){

        Random random = new Random();

        int action = random.nextInt(3);

        switch(action){
            case 0:
                move = new Fireball(this, target);
                break;
            case 1:
                move = new Firewall(this, target);
                break;
            case 2:
                move = new IceFreeze(this, target);
                break;
            default:
                break;
        }
    }
}
