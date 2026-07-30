package smashcards.Cards.Wizard;

import smashcards.Cards.Card;
import smashcards.Entities.Entity;
import smashcards.UI.Designer;
import smashcards.Effects.Effect;
import smashcards.Effects.ThunderCharge;

import java.util.Vector;

import com.googlecode.lanterna.graphics.TextGraphics;

/**
 * Classe que implementa a carta Thunder.
 */
public class Thunder extends Card{
    
    /**
     * Instancia uma carta Thunder.
     */
    public Thunder()
    {
        super("Thunder", 50, TargetType.Enemies, "Causa 70 de dano após 3 turnos. Se o alvo possuir, reduz um turno", "Thunder", 40);
    }

    @Override
    public void use(Vector<Entity> targets, boolean critical, int extraDamage)
    {
        if(targets.get(0).hasEffect("ThunderCharge")){

            Effect thundercharge = targets.get(0).getEffect("ThunderCharge");

            if(thundercharge.getStacks() > 1){
                thundercharge.update();
            }

        } else {
            addEffect(new ThunderCharge(targets.get(0)));
        }
    }

    @Override
    public void draw(TextGraphics tg)
    {
        Designer.drawThunderCard(tg, x, y);
    }
}