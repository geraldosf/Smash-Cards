package smashcards.Effects;

import smashcards.Entities.Entity;

/**
 * Classe que implementa o efeito Burn.
 */
public class Burn extends Effect{

    private int damage;

    /**
     * Cria uma instancia de Burn no alvo.
     * @param owner Alvo do efeito.
     */
    public Burn(Entity owner)
    {
        super("Burn", "\u10DA", owner, 2, "está queimando !", "Causa 30 de dano por turno");
        this.damage = 20;
    }

    @Override
    public void applyEffect()
    {
        owner.takeDamage(damage,false, false);
        update();
    }
}
