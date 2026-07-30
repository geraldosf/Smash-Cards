package smashcards.Cards;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import smashcards.Cards.Wizard.Thunder;

class ThunderTest {

    @Test
    void testName(){
        Thunder thunder = new Thunder();
        assertEquals("Thunder", thunder.getName());
    }

    @Test
    void testManaCost(){
        Thunder thunder = new Thunder();
        assertEquals(50, thunder.getCost());
    }

}
