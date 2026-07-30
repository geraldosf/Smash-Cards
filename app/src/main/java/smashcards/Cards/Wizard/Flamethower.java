package smashcards.Cards.Wizard;

import java.util.Vector;

import com.googlecode.lanterna.graphics.TextGraphics;

import smashcards.Cards.DamageCard;
import smashcards.Entities.Entity;
import smashcards.UI.Designer;

public class Flamethower extends DamageCard {

    public Flamethower(){
        super("Flamethower", 80, 50,
         "Causa 50 de dano a todos inimigos", "FlameThower", 60);

        changeTargetType(TargetType.AllEnemies);
    }

    @Override
    public void use(Vector<Entity> targets, boolean critical, int extraDamage) {
        for(Entity target : targets){
            target.takeDamage(damage + extraDamage, true, critical);
        }
    }

    @Override
    public void draw(TextGraphics tg) {
        Designer.drawFlameCard(tg, x, y);
    }
}