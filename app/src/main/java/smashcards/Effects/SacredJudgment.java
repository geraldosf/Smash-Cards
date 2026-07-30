package smashcards.Effects;

import smashcards.Entities.Entity;

/**
 * Classe que implementa o efeito SacredJudgement.
 */
public class SacredJudgment extends Effect{

    private int extraDamage;
    
    /**
     * Cria uma instancia de SacredJudgment no alvo.
     * @param setDuration Duração do efeito.
     * @param owner Alvo do efeito.
     */
    public SacredJudgment(int setDuration, Entity owner)
    {
        super("SacredJudgment", "☥" , owner, setDuration, "inicia o julgamento !", "Aumenta o dano em 10");
        extraDamage = 10;
    }

    public void applyEffect()
    {
        owner.setExtraDamage(extraDamage);
        update();
    }
}
