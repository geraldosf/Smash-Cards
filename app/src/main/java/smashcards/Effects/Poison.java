package smashcards.Effects;

import smashcards.Entities.Entity;

/**
 * Classe que implementa o efeito Poison.
 */
public class Poison extends Effect{

    private int damage;
    
    /**
     * Cria uma instancia de Poison no alvo.
     * @param owner Alvo do efeito.
     */
    public Poison(Entity owner)
    {
        super("Poison", "\u03EA", owner, 2, "sofre com o Veneno !", "Causa 20 de dano por turno");
        this.damage = 20;
    }

    @Override
    public void applyEffect()
    {
        owner.takeDamage(damage,true, false);
        update();
    }
}
