package smashcards.Cards;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.util.Vector;

import smashcards.Cards.Wizard.ThunderBolt;
import smashcards.Entities.Entity;
import smashcards.Entities.Enemies.Knight;

class ThunderBoltTest {

    @Test
    void testName(){
        ThunderBolt thunderBolt = new ThunderBolt();
        assertEquals("Thunderbolt", thunderBolt.getName());
    }

    @Test
    void testManaCost(){
        ThunderBolt thunderBolt = new ThunderBolt();
        assertEquals(40, thunderBolt.getCost());
    }

    @Test
    void testBypassesShield(){
        ThunderBolt thunderBolt = new ThunderBolt();
        Knight knight = new Knight();
        knight.addShield(20);
        Vector<Entity> entities = new Vector<>();
        entities.add(knight);
        thunderBolt.use(entities, false, 0);
        assertEquals(120, knight.getHealth());
        assertEquals(20, knight.getShield());
    }
}
