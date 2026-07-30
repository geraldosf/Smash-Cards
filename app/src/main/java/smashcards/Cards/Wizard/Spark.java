package smashcards.Cards.Wizard;


import java.util.Vector;

import com.googlecode.lanterna.graphics.TextGraphics;

import smashcards.Effects.Effect;
import smashcards.Effects.Paralysed;
import smashcards.Entities.Entity;
import smashcards.UI.Designer;

public class Spark extends smashcards.Cards.Card {
    
    public Spark(){
        super("Spark", 30, TargetType.Enemies,
         "Aplica paralisia em um inimigo. Diniminui um turno de Thunder", "Spark", 30);
    }

    @Override
    public void use(Vector<Entity> targets, boolean critical, int extraDamage) {
        addEffect(new Paralysed(targets.get(0)));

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