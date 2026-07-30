package smashcards.Entities.Heroes;

import com.googlecode.lanterna.graphics.TextGraphics;

import smashcards.Entities.Hero;
import smashcards.UI.Designer;

/**
 * Classe que implementa um herói Wizard.
 */
public class Wizard extends Hero{
    
    /**
     * Instancia um novo herói Wizard.
     */
    public Wizard(){
        super("Wizard", 100, 100, 0, Classes.Wizard, 5 , 30);
    }

    @Override
    public void draw(TextGraphics tg) {
        Designer.drawWizard(tg, x, y);
    }
}
