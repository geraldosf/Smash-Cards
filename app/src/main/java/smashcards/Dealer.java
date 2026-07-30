package smashcards;

import smashcards.Cards.Card;
import smashcards.Cards.Geral.DestinyThief;
import smashcards.Cards.Geral.ScarletPoison;
import smashcards.Cards.Geral.SwordCard;
import smashcards.Cards.Programmer.GraphAlgorithm;
import smashcards.Cards.Programmer.Olinho;
import smashcards.Cards.Wizard.*;
import smashcards.Entities.Hero;

import java.util.Collections;
import java.util.Random;
import java.util.Vector;

/**
* Classe que gera as cartas do jogo.
*/
public final class Dealer {

    /**
     * Dealer deve ser usada staticamente.
     */
    private Dealer(){};

    /**
     * Enum que possui os pacotes de cartas do jogo.
     */
    
    /**
     * Gera cartas iniciais.
     * @param booster Pacote de cartas que será gerado.
     * @return Vetor de cartas com as cartas geradas.
     */
    public static Vector<Card> generateStartingCards(Hero.Classes heroClass){
        
        Random ramdom = new Random();

        int currentNumber;

        Vector<Card> cards = new Vector<>();

        if(heroClass == Hero.Classes.Wizard){

            cards.add(new AirSlash());
            cards.add(new AirSlash());
            cards.add(new FireBall());
            cards.add(new FireBall());
            cards.add(new WindBreeze());
            cards.add(new WindBreeze());
            cards.add(new ThunderBolt());
            cards.add(new ThunderBolt());

            cards.addAll((generateRandomCards(7)));
        }
        else if(heroClass == Hero.Classes.Programmer)
        {
            for(int i = 0; i < 10; i++)
            {
                currentNumber = ramdom.nextInt(2);
                switch(currentNumber)
                {
                    case 0:
                        cards.add(new Olinho());
                        break;
                    case 1:
                        cards.add(new GraphAlgorithm());
                        break;
                    default:
                        break;
                }
            }
        }

        Collections.shuffle(cards);

        return cards;
    }

    public static Vector<Card> generateRandomCards(int qtd){

        Random ramdom = new Random();

        int currentNumber;

        Vector<Card> cards = new Vector<>();

        for(int i = 0; i < qtd; i++){
                
            currentNumber = ramdom.nextInt(16);

            switch (currentNumber) {
                case 0:
                    cards.add(new AirSlash());
                    break;
                case 1:
                    cards.add(new Charge());
                    break;
                case 2:
                    cards.add(new EarthShield());
                    break;
                case 3:
                    cards.add(new FireBall());
                    break;
                case 4:
                    cards.add(new FireWall());
                    break;
                case 5:
                    cards.add(new Flamethower());
                    break;
                case 6:
                    cards.add(new Spark());
                    break;
                case 7:
                    cards.add(new Surge());
                    break;
                case 8:
                    cards.add(new Swift());
                    break;
                case 9:
                    cards.add(new Thunder());
                    break;
                case 10:
                    cards.add(new ThunderBolt());
                    break;
                case 11:
                    cards.add(new FireWall());
                    break;
                case 12:
                    cards.add(new WindBreeze());
                    break;
                case 13:
                    cards.add(new DestinyThief());
                    break;
                case 14:
                    cards.add(new ScarletPoison());
                    break;
                case 15:
                    cards.add(new SwordCard());
                    break;
            }
        }

        Collections.shuffle(cards);

        return cards;
    }
}
