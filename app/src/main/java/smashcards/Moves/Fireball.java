package smashcards.Moves;

import java.util.Random;

import smashcards.Effects.Burn;
import smashcards.Entities.Enemy;
import smashcards.Entities.Entity;

public class Fireball extends Move{
    
    public Fireball(Enemy owner, Entity target){
        super("Fireball", owner, target);
    }

    @Override
    public void act()
    {
        target.takeDamage(30 + owner.getExtraDamage(), true, false);

        Random random = new Random();
        
        if(random.nextInt(2) == 0){
            addEffect(new Burn(target));
        }
    }
}
