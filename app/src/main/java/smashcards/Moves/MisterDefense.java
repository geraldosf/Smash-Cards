package smashcards.Moves;


import smashcards.Entities.*;

public class MisterDefense extends Move{
    
    public MisterDefense(Enemy owner, Entity target)
    {
        super("Mister Defense",owner,target);
    }

    @Override
    public void act() {
        owner.addShield(100);
    }
}
