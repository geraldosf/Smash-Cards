package smashcards.Cards.Wizard;

import java.util.Vector;

import com.googlecode.lanterna.graphics.TextGraphics;

import smashcards.Cards.Card;
import smashcards.Entities.Entity;
import smashcards.Entities.Hero;
import smashcards.UI.Designer;

public class Swift extends Card {
    
    public Swift(){
        super("Swift", 40, TargetType.Self, "Compra duas cartas.", "Swift", 50);
    }

    @Override
    public void use(Vector<Entity> targets, boolean critical, int extraDamage) {
        Hero hero = (Hero) targets.get(0);

        hero.drawCards(2);
    }

    @Override
    public void draw(TextGraphics tg) {
        Designer.drawWindCard(tg, x, y);
    }
}