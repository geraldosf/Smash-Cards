package smashcards.Event.Bonfire.BonfireActions;

import java.util.Vector;

import smashcards.ClickableObject;
import smashcards.MatrixTraversal;
import smashcards.Cards.Card;
import smashcards.Entities.Hero;

public class MarketCard implements ClickableObject{

    private Card currentCard;

    private Hero hero;

    private Vector<MarketCard> marketCards;

    MarketCard(Card card, Hero hero, Vector<MarketCard> marketCards){
        
        currentCard = card;

        this.hero = hero;

        this.marketCards = marketCards;
    }

    public Card getCard(){
        return currentCard;
    }

    @Override
    public void click() {

        if(hero.getCurrency() >= currentCard.getPrice()){

            this.hero.increaseCurrencyBy(-1 * currentCard.getPrice()); //Diminuo as moedas

            hero.addCard(currentCard);

            this.marketCards.remove(this);

            MatrixTraversal matrixTraversal = MatrixTraversal.getMatrixTraversal();

            matrixTraversal.setMatrix(matrixTraversal.getMatrix(), marketCards.size(), 1);
        }
    }
    
}
