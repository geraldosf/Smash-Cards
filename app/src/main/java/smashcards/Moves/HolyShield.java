package smashcards.Moves;

import smashcards.Entities.Enemy;
import smashcards.Entities.Entity;

public class HolyShield extends Move{
    
    public HolyShield(Enemy owner, Entity target){
        super("HolyShield", owner, target);
    }

    @Override
    public void act() {
        owner.addShield(50);
    }
}
