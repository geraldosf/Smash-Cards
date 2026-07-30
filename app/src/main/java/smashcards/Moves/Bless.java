package smashcards.Moves;

import smashcards.Effects.SacredJudgment;
import smashcards.Entities.Enemy;
import smashcards.Entities.Entity;

public class Bless extends Move{

    public Bless(Enemy owner, Entity target){
        super("SacredJudgment", owner, target);
    }

    @Override
    public void act() {
        addEffect(new SacredJudgment(2, owner));
    }
}
