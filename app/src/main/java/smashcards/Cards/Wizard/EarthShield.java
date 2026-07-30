package smashcards.Cards.Wizard;

import smashcards.Cards.ShieldCard;
import smashcards.Entities.Entity;
import smashcards.UI.Designer;

import java.util.Vector;

import com.googlecode.lanterna.graphics.TextGraphics;

/**
 * Classe que implementa a carta EarthShield.
 */
public class EarthShield extends ShieldCard {
    
    /**
     * Instancia uma carta EarthShield.
     */
    public EarthShield()
    {
        super("EarthShield", 20, 20,
        "Recebe 20 shield", "EarthShield", 30);
    }

    @Override
    public void use(Vector<Entity> targets, boolean critical, int extraDamage)
    {
        targets.get(0).addShield(shieldPoints);
    }

    @Override
    public void draw(TextGraphics tg)
    {
        Designer.drawEarthCard(tg, x, y);
    }
}