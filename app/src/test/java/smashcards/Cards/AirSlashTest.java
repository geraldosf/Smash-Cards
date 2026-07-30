package smashcards.Cards;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.util.Vector;

import smashcards.Entities.Entity;

import smashcards.Cards.Wizard.AirSlash;
import smashcards.Entities.Enemies.Knight;

class AirSlashTest {

    @Test
    void testName(){
        AirSlash airSlash = new AirSlash();
        assertEquals("AirSlash", airSlash.getName());
    }

    @Test
    void testManaCost(){
        AirSlash airSlash = new AirSlash();
        assertEquals(20, airSlash.getCost());
    }

    @Test
    void testDamage(){
        AirSlash airSlash = new AirSlash();
        Knight knight = new Knight();
        Vector<Entity> entities = new Vector<>();
        entities.add(knight);
        airSlash.use(entities, false, 0);
        assertEquals(120, knight.getHealth());
    }
}
