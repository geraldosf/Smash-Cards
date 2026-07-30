package smashcards.Cards;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.util.Vector;

import smashcards.Entities.Entity;

import smashcards.Cards.Wizard.EarthShield;
import smashcards.Entities.Enemies.Knight;

class EarthShieldTest {

    @Test
    void testName(){
        EarthShield earthShield = new EarthShield();
        assertEquals("EarthShield", earthShield.getName());
    }

    @Test
    void testManaCost(){
        EarthShield earthShield = new EarthShield();
        assertEquals(20, earthShield.getCost());
    }

    @Test
    void testShieldApplied(){
        EarthShield earthShield = new EarthShield();
        Knight knight = new Knight();
        Vector<Entity> entities = new Vector<>();
        entities.add(knight);
        earthShield.use(entities, false, 0);
        assertEquals(20, knight.getShield());
    }
}
