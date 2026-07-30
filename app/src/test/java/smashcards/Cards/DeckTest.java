package smashcards.Cards;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.Vector;

import org.junit.jupiter.api.Test;

import smashcards.Dealer;
import smashcards.DeckManager;
import smashcards.Entities.Hero;



public class DeckTest {
    
    @Test
    void deckLengthCorrect()
    {
        Vector<Card> deck = new Vector<>();
        deck = Dealer.generateStartingCards(Hero.Classes.Wizard);
        assertEquals(15, deck.size());
    }

    @Test
    void deckManagerDrawsCorrectAmount()
    {
        DeckManager deckManager = new DeckManager(Hero.Classes.Wizard);

        deckManager.draw(9);

        int buySize  = deckManager.getBuyDeckSize();
        Vector<Card> handCards = deckManager.getHandCards();

        assertEquals(buySize, 6); //Ja removi 9 cartas
        assertEquals(handCards.size(), 9);

        deckManager.discardAll();
        deckManager.draw(2);

        buySize = deckManager.getBuyDeckSize();
        assertEquals(buySize, 4); //peguei 2
        assertEquals(handCards.size(), 2);
    }
}
