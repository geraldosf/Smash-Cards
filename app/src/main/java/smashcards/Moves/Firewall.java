package smashcards.Moves;

import smashcards.Effects.FireProtection;
import smashcards.Entities.Enemy;
import smashcards.Entities.Entity;

public class Firewall extends Move{

    public Firewall(Enemy owner, Entity target){
        super("Firewall", owner, target);
    }

    @Override
    public void act() 
    {
        addEffect(new FireProtection(owner));    
    }
    
}
