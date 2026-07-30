package smashcards.Cards.Wizard;

import smashcards.Cards.DamageCard;
import smashcards.UI.Designer;
import smashcards.Entities.Entity;

import java.util.Vector;

import com.googlecode.lanterna.graphics.TextGraphics;

/**
 * Classe que implementa a carta AirSlash.
 */
public class AirSlash extends DamageCard{
    
    /**
     * Instancia uma carta AirSlash.
     */
    public AirSlash()
    {
        super("AirSlash", 20, 30,
        "Causa 30 de dano", "AirSlash", 50);
    }

    @Override
    public void use(Vector<Entity> targets, boolean critical, int extraDamage)
    {
        targets.get(0).takeDamage(damage + extraDamage, true, critical);
    }

    @Override
    public void draw(TextGraphics tg)
    {
        Designer.drawWindCard(tg, x, y);
    }
}