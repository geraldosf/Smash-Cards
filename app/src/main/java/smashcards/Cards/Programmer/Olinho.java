package smashcards.Cards.Programmer;

import java.util.Vector;

import smashcards.Cards.DamageCard;
import smashcards.Entities.*;

/**
 * Classe que implementa a carta de teste Olinho.
 */
public class Olinho extends DamageCard{
    
   /**
     * Instancia uma carta Olhinho.
     */
    public Olinho()
    {
        super("Olinho",1,10000,"Verifica possivel resenha. Se detectar uso de IA em 202, mata o oponente automaticamente",
            "Olinho", 99999999);
    }

    @Override
    public void use(Vector<Entity> targets, boolean critical, int extraDamage)
    {
        targets.get(0).takeDamage(damage, false, false);
    }
}
