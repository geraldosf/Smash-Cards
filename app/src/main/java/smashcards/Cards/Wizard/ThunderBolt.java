package smashcards.Cards.Wizard;

import smashcards.Entities.Entity;
import smashcards.UI.Designer;
import smashcards.Cards.DamageCard;
import smashcards.Effects.Effect;

import java.util.Vector;

import com.googlecode.lanterna.graphics.TextGraphics;

/**
 * Classe que implementa a carta ThunderBolt.
 */
public class ThunderBolt extends DamageCard {
    
    /**
     * Instancia uma carta ThunderBolt.
     */
    public ThunderBolt()
    {
        super("Thunderbolt", 40, 30,
        "Causa 30 de dano. Atravessa escudo. Diminui um turno para o Thunder", "T. Bolt", 40);
    }

    @Override
    public void use(Vector<Entity> targets, boolean critical, int extraDamage)
    {
        targets.get(0).takeDamage(damage + extraDamage, false, critical);

        if(targets.get(0).hasEffect("ThunderCharge")){

            Effect thundercharge = targets.get(0).getEffect("ThunderCharge");

            if(thundercharge.getStacks() > 1){
                thundercharge.update();
            }
        }
    }

    @Override
    public void draw(TextGraphics tg)
    {
        Designer.drawThunderCard(tg, x, y);
    }
}