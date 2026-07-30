package smashcards.Cards.Wizard;

import java.util.Vector;

import com.googlecode.lanterna.graphics.TextGraphics;

import smashcards.Cards.Card;
import smashcards.Effects.Paralysed;
import smashcards.Entities.Entity;
import smashcards.Entities.Hero;
import smashcards.UI.Designer;

public class Surge extends Card{
    
    public Surge(){
        super("Surge", 0, TargetType.Self,
         "Se paralisa e ganha 30 de mana.", "Surge", 50);
    }

    @Override
    public void use(Vector<Entity> targets, boolean critical, int extraDamage) {
        addEffect(new Paralysed(targets.get(0)));
        
        Hero hero = (Hero) targets.get(0);
        hero.addMana(30);
    }

    @Override
    public void draw(TextGraphics tg)
    {
        Designer.drawThunderCard(tg, x, y);
    }
}