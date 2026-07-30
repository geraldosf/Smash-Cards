package smashcards.Cards;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.util.Vector;

import smashcards.Entities.Entity;

import smashcards.Cards.Wizard.WindBreeze;
import smashcards.Entities.Enemy;
import smashcards.Entities.Enemies.Knight;

class WindBreezeTest {

    @Test
    void testName(){
        WindBreeze windBreeze = new WindBreeze();
        assertEquals("WindBreeze", windBreeze.getName());
    }

    @Test
    void testManaCost(){
        WindBreeze windBreeze = new WindBreeze();
        assertEquals(40, windBreeze.getCost());
    }

    @Test
    void testHealsTarget(){
        WindBreeze windBreeze = new WindBreeze();
        Enemy knight = new Knight();
        knight.setHP(70);
        Vector<Entity> entities = new Vector<>();
        entities.add(knight);
        windBreeze.use(entities, false, 0);
        assertEquals(90, knight.getHealth());
    }
}
