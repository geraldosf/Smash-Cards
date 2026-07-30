package smashcards.Cards.Wizard;

import smashcards.Entities.Entity;

import java.util.Vector;

import com.googlecode.lanterna.graphics.TextGraphics;

import smashcards.UI.Designer;

/**
 * Classe que implementa a carta WindBreeze.
 */
public class WindBreeze extends smashcards.Cards.Card{

    /**
     * Instancia uma carta WindBreeze.
     */
    public WindBreeze()
    {
        super("WindBreeze", 40, TargetType.Allies, "Recupera 20 de HP", "Wind Breeze", 40);
    }

    @Override
    public void use(Vector<Entity> targets, boolean critical, int extraDamage)
    {
        targets.get(0).addHealth(20);
    }

    @Override
    public void draw(TextGraphics tg)
    {
        Designer.drawWindCard(tg, x, y);
    }
}