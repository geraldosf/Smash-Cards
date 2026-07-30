package smashcards.Cards.Geral;

import smashcards.Cards.Card;
import smashcards.Effects.Poison;
import smashcards.Entities.Entity;
import smashcards.UI.Designer;

import java.util.Vector;

import com.googlecode.lanterna.graphics.TextGraphics;

/**
 * Classe que implementa a carta ScarletPoison.
 */
public class ScarletPoison extends Card{

    /**
     * Instancia uma carta ScarletPoison.
     */
    public ScarletPoison()
    {
        super("Veneno Escarlate", 20, TargetType.Enemies,
        "Um veneno mortal que causa 20 de dano por turno no inimigo", "Scarlet P.", 50);
    }

    @Override
    public void use(Vector<Entity> targets, boolean critical, int extraDamage)
    {
        addEffect(new Poison(targets.get(0)));
    }

    @Override
    public void draw(TextGraphics tg)
    {
        Designer.drawPoisonCard(tg, x, y);
    }
}