package smashcards.Cards;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.util.Vector;

import smashcards.Cards.Wizard.FireBall;
import smashcards.Entities.Entity;
import smashcards.Entities.Enemies.Knight;

class FireBallTest {
    @Test
    void testName(){
        FireBall fireBall = new FireBall();
        assertEquals("FireBall", fireBall.getName());
    }

    @Test
    void testManaCost(){
        FireBall fireBall = new FireBall();
        assertEquals(20, fireBall.getCost());
    }

    @Test
    void testDamageEffect(){
        FireBall fireBall = new FireBall();
        Knight knight = new Knight();
        Vector<Entity> entities = new Vector<>();
        entities.add(knight);
        fireBall.use(entities, false, 0);
        assertEquals(130, knight.getHealth());
    }
}
