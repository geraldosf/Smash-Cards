package smashcards.Effects;

import smashcards.Entities.Entity;

public class Freeze extends Effect {
    
    public Freeze(Entity owner){
        super("Freeze", "\u024E", owner, 1, "está congelado", "Causa 10 de dano por turno e impede o alvo de jogar.");
    }

    @Override
    public void applyEffect()
    {
        if(stacks > 1){
            stacks = 1;
        }
        
        owner.takeDamage(10, false, false);
        owner.setCanDoAction(false);
        update();
    }
}
