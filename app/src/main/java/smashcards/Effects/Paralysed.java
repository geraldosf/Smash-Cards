package smashcards.Effects;

import java.util.Random;

import smashcards.Entities.Entity;

public class Paralysed extends Effect {

    public Paralysed(Entity owner){
        super("Paralysed", "\u0C27", owner, 3,
         "esta paralisado", "Possui 25% de chance de perder um turno.");
    }

    @Override
    public void applyEffect() {
        Random random = new Random();

        if(random.nextInt(4) == 0){
            owner.setCanDoAction(false);
        }

        update();
    }
}