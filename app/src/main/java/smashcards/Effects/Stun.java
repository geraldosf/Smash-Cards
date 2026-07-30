package smashcards.Effects;

import smashcards.Entities.Entity;

/**
 * Classe que implementa o efeito Stun.
 */
public class Stun extends Effect{
    
    /**
     * Cria uma instancia de Strun no alvo.
     * @param target Alvo do efeito.
     * @param setDuration Duração do efeito.
     */
    public Stun(Entity target, int setDuration)
    {
        super("Stun", "\u0278", target, setDuration, "está stunado !", "Impede de atacar por 1 turno");
    }

    public void applyEffect()
    {
        owner.setCanDoAction(false);
        update();
    }
} 