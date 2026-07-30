package smashcards.Moves;

import smashcards.Entities.Entity;

import java.util.Random;

import smashcards.Effects.Burn;
import smashcards.Entities.Enemy;

public class FireShot extends Move {
    
    public FireShot(Enemy owner, Entity target){
        super("FireShot", owner, target);
    }

    @Override
    public void act() 
    {
        Random random = new Random();

        if(random.nextInt(2) == 0){
            addEffect(new Burn(target));
        }
        target.takeDamage(20, true, false);
    }
}