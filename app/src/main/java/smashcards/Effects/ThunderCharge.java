package smashcards.Effects;

import smashcards.Entities.Entity;;

/**
 * Classe que implementa o efeito ThunderCharge.
 */
public class ThunderCharge extends Effect{

    /**
     * Cria uma instancia de ThunderCharge no alvo.
     * @param target Alvo do efeito.
     */
    public ThunderCharge(Entity target){
        super("ThunderCharge", "\u10B5", target, 3, "sente o ar rarefeito",
        "Faz uma descarga eletrica que causa 70 de dano ao expirar, atravessa escudo");
    }

    @Override
    public void applyEffect() {
        if(stacks == 1){
            owner.takeDamage(70, false, false);
            effectWarn = "recebeu uma grande descarga elétrica !!!";
        }
        update();
    }
}