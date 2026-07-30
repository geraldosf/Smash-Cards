package smashcards.Moves;

import smashcards.Entities.Enemy;
import smashcards.Entities.Entity;
import smashcards.Effects.Freeze;

public class IceFreeze extends Move{

    public IceFreeze(Enemy owner, Entity target){
        super("IceFreeze", owner, target);
    }

    @Override
    public void act()
    {
        addEffect(new Freeze(target));    
    }
    
}
