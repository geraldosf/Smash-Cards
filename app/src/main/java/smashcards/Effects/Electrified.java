package smashcards.Effects;

import smashcards.Entities.Entity;

public class Electrified extends Effect {

    public Electrified(Entity owner){
        super("Electrified", "\u0BEB", owner, 2,
         "esta eletrificado !", "Aumenta o dano em 20");
    }

    @Override
    public void applyEffect() {
        if(stacks > 1){
            owner.setExtraDamage(20);
        }
        update();
    }   
}