package smashcards.Cards.Wizard;

import smashcards.UI.Designer;
import smashcards.Cards.DamageCard;
import smashcards.Effects.Burn;
import smashcards.Entities.Entity;

import java.util.Random;
import java.util.Vector;

import com.googlecode.lanterna.graphics.TextGraphics;

/**
 * Classe que implementa a carta FireBall.
 */
public class FireBall extends DamageCard{
    
   /**
     * Instancia uma carta FireBall.
     */
    public FireBall()
    {
        super("FireBall", 20, 20,
        "Causa 20 de dano, 50 % de chance de causar Burn", "Fireball", 40);
    }

    @Override
    public void use(Vector<Entity> targets, boolean critical, int extraDamage)
    {
        targets.get(0).takeDamage(damage + extraDamage, true, critical);

        Random random = new Random();
        if(random.nextInt(2) == 0){
            addEffect(new Burn(targets.get(0)));
        }
    }

    @Override
    public void draw(TextGraphics tg)
    {
        Designer.drawFlameCard(tg, x, y);
    }
}