package smashcards.Cards.Geral;

import smashcards.Cards.DamageCard;
import smashcards.Entities.Entity;
import smashcards.UI.Designer;

import java.util.Vector;

import com.googlecode.lanterna.graphics.TextGraphics;

/**
 * Classe que implementa a carta SwordCard.
 */
public class SwordCard extends DamageCard {

    /**
     * Instancia uma carta SwordCard.
     */
    public SwordCard(){
        super("Sword", 30, 30,
        "Cause 30 de dano no inimigo. Escudos absorvem o dano", "Sword", 20);
    }

    @Override
    public void use(Vector<Entity> targets, boolean critical, int extraDamage){
        targets.get(0).takeDamage(damage + extraDamage, true, critical);
    }

    @Override
    public void draw(TextGraphics tg){
        Designer.drawSwordCard(tg, x, y);
    }
}