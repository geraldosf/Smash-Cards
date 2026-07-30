package smashcards.Cards;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.util.Vector;

import smashcards.Cards.Wizard.FireWall;
import smashcards.Effects.Effect;
import smashcards.Entities.Entity;
import smashcards.Entities.Enemies.Knight;

class FireWallTest {

    @Test
    void testName(){
        FireWall c = new FireWall();
        assertEquals("Firewall", c.getName());
    }

    @Test
    void testManaCost(){
        FireWall c = new FireWall();
        assertEquals(40, c.getCost());
    }

    @Test
    void testAddsFireProtectionEffect(){
        FireWall c = new FireWall();
        Vector<Entity> entities = new Vector<>();
        entities.add(new Knight());
        c.use(entities, false, 0);
        assertFalse(c.getEffects().isEmpty());
        Effect e = c.getEffects().get(0);
        assertEquals("FireProtection", e.getName());
    }
}
