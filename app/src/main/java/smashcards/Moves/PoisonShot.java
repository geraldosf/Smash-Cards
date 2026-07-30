package smashcards.Moves;

import smashcards.Entities.Entity;

import java.util.Random;

import smashcards.Effects.Poison;
import smashcards.Entities.Enemy;

public class PoisonShot extends Move {
    
    public PoisonShot(Enemy owner, Entity target){
        super("PoisonShot", owner, target);
    }

    @Override
    public void act() 
    {
        Random random = new Random();

        if(random.nextInt(2) == 0){
            addEffect(new Poison(target));
        }

        target.takeDamage(20, true, false);
    }
}