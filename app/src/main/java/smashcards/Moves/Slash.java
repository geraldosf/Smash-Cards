package smashcards.Moves;

import smashcards.Entities.Enemy;
import smashcards.Entities.Entity;

public class Slash extends Move{

    public Slash(Enemy owner, Entity target){
        super("Slash", owner, target);
    }

    @Override
    public void act() {
        target.takeDamage(20 + owner.getExtraDamage(), true, false);
    }
    
}
