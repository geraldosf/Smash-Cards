package smashcards.Moves;

import smashcards.Entities.Entity;

import java.util.Random;

import smashcards.Entities.Enemy;

public class TakeAim extends Move {
    
    public TakeAim(Enemy owner, Entity target){
        super("TakeAim", owner, target);
    }

    @Override
    public void act() 
    {
        if(new Random().nextInt(3) == 0){
            target.takeDamage(20, true, false);
        }
        else{
            target.takeDamage(40, true, false);
        }
    }
}