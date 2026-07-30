package smashcards.Moves;

import smashcards.Entities.*;

public class MisterAttack extends Move{
    
    public MisterAttack(Enemy owner, Entity target)
    {
        super("Mister Attack",owner,target);
    }

    @Override
    public void act() {
        target.takeDamage(60, true, false);
    }
}
