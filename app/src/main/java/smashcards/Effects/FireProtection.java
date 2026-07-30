package smashcards.Effects;

import smashcards.Entities.Entity;

/**
 * Classe que implementa o efeito FireProtection.
 */
public class FireProtection extends Effect {

    /**
     * Cria uma instancia de FireProtection no alvo.
     * @param owner Alvo do efeito.
     */
    public FireProtection(Entity owner){
        super("FireProtection", "\u02AE", owner, 2, "está protegido pelas chamas", "Adiciona 20 de shield a cada turno");
    }

    @Override
    public void applyEffect()
    {
        owner.addShield(20);
        update();
    }
}
