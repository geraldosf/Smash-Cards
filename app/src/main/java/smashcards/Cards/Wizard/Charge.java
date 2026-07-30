package smashcards.Cards.Wizard;

import java.util.Vector;

import com.googlecode.lanterna.graphics.TextGraphics;

import smashcards.Cards.Card;
import smashcards.Effects.Electrified;
import smashcards.Entities.Entity;
import smashcards.UI.Designer;

public class Charge extends Card{

    public Charge(){
        super("Charge", 50, TargetType.Self, "Aumenta o dano em 20 por 1 turno.", "Charge", 50);
    }

    @Override
    public void use(Vector<Entity> targets, boolean critical, int extraDamage) {
        addEffect(new Electrified(targets.get(0)));
        targets.get(0).setExtraDamage(20);
    }

    @Override
    public void draw(TextGraphics tg)
    {
        Designer.drawThunderCard(tg, x, y);
    }
}