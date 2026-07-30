package smashcards.Entities.Enemies;

import java.util.Random;

import com.googlecode.lanterna.graphics.TextGraphics;

import smashcards.Entities.Enemy;
import smashcards.Entities.Entity;
import smashcards.Moves.FireShot;
import smashcards.Moves.PoisonShot;
import smashcards.Moves.TakeAim;
import smashcards.UI.Designer;

public class RedArcher extends Enemy {

    public RedArcher(){
        super("RedArcher", 100, 0, 70);
    }
    
    @Override
    public void selectAttackMove(Entity target) {
        Random random = new Random();

        switch (random.nextInt(3)) {
            case 0:
                move = new FireShot(this, target);
                break;
            case 1:
                move = new PoisonShot(this, target);
                break;
            case 2:
                move = new TakeAim(this, target);
            default:
                break;
        }
    }

    @Override
    public void draw(TextGraphics tg) {
        Designer.drawArcher(tg, x, y);
    }
}