package smashcards.Entities.Enemies;

import java.util.Random;

import smashcards.Entities.Enemy;
import smashcards.Entities.Entity;
import smashcards.Moves.*;;

public class Boss extends Enemy{
    
    public Boss()
    {
        super("Mister Bombastic",500,50, 10);
    }

    @Override
    public void selectAttackMove(Entity target)
    {
        Random random = new Random();
        int action = random.nextInt(2);
        switch(action)
        {
            case 0:
                move = new MisterAttack(this, target);
                break;
            case 1:
                move = new MisterDefense(this, target);
                break;
            default:
                break;
        }
    }
}
