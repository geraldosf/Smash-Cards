package smashcards.Cards.Wizard;

import java.util.Vector;

import com.googlecode.lanterna.graphics.TextGraphics;

import smashcards.Cards.ShieldCard;
import smashcards.Effects.FireProtection;
import smashcards.Entities.Entity;
import smashcards.UI.Designer;

/**
 * Classe que implementa a carta FireWall.
 */
public class FireWall extends ShieldCard {
    
    /**
     * Instancia uma carta FireWall.
     */
    public FireWall()
    {
        super("Firewall", 40, 10, "Recebe FireProtection", "Firewall", 40);
    }

    @Override
    public void use(Vector<Entity> targets, boolean critical, int extraDamage)
    {
        addEffect(new FireProtection(targets.get(0)));
    }

    @Override
    public void draw(TextGraphics tg)
    {
        Designer.drawFlameCard(tg, x, y);
    }
}