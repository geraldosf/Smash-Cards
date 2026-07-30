package smashcards;
import java.util.Collections;
import java.util.Vector;

import smashcards.Cards.Card;
import smashcards.Entities.Entity;
import smashcards.Entities.Hero;

/**
 * Classe que gerencia as cartas de um Herói.
 */
public class DeckManager {
    
    private Vector<Card> handCards;
    private Vector<Card> buyDeck;
    private Vector<Card> binDeck;

    /**
     * Instancia um novo gerenciador de deck.
     */
    public DeckManager(Hero.Classes heroClass)
    {
        buyDeck = new Vector<>();
        binDeck = new Vector<>();
        handCards = new Vector<>();

        for(Card card : Dealer.generateStartingCards(heroClass)){
            buyDeck.add(card);
        }
    }

    /**
     * Retorna as cartas da mão do herói.
     * @return Vetor de cartas com as cartas do herói.
     */
    public Vector<Card> getHandCards()
    {
        return handCards;
    }

    /**
     * Retorna as cartas do pilha de compra.
     * @return Vetor cartas da pilha de compra.
     */
    public Vector<Card> getBuyCards()
    {
        return buyDeck;
    }

    /**
     * Retorna as cartas do pilha de descarte.
     * @return Vetor de cartas da pilha de descarte.
     */
    public Vector<Card> getBinCards()
    {
        return binDeck;
    }

    /**
     * Retorna a quatidade de cartas na mão do herói.
     * @return Inteiro representando a quantidade de cartas na mão do herói.
     */
    public int getHandDeckSize()
    {
        return handCards.size();
    }

    /**
     * Retorna a quantidade de cartas do deck de compra.
     * @return Inteiro representando a quantidade de cartas no deck de compra.
     */
    public int getBuyDeckSize()
    {
        return buyDeck.size();
    }

    /**
     * Retorna a carta do indice da mão do herói.
     * @param index Indice da carta que se quer obter.
     * @return Carta daquele indice da mão do jogador.
     */
    public Card getHandCard(int index)
    {
        return handCards.get(index);
    }

    /**
     * Usa uma carta da mão do herói.
     * @param index Indice da carta a ser usada.
     * @param target Alvo da carta.
     */
    public void use(int index, Vector<Entity> targets, boolean critical, int extraDamage)
    {      
        getHandCard(index).use(targets, critical, extraDamage);
        binDeck.add(binDeck.size(), handCards.remove(index));
    }

    /**
     * Devolve as cartas do deck de descarte para o deck de compra, embaralhando elas.
     */
    public void resetBuy(){

        Vector<Card> temp = buyDeck;

        buyDeck = binDeck;
        binDeck = temp;

        Collections.shuffle(buyDeck);
    }

    /**
     * Puxa uma quantidade de cartas do deck de compra e coloca na mão do herói.
     * @param qtd Quantidade de cartas para puxar.
     */
    public void draw(int qtd)
    {
        int buySize = buyDeck.size();

        if(buySize < qtd){

            int diff = qtd - buySize;

            for(int i = 0; i < buySize; i++){

                handCards.add(i, buyDeck.remove(0));
            }

            resetBuy();

            for(int i = 0; i < diff; i++){
                handCards.add(i, buyDeck.remove(0));
            }
        } else {

            for(int i = 0; i < qtd; i++){

            handCards.add(i, buyDeck.remove(0));
            }
        }
    }

    public void addCard(Card card){
        buyDeck.add(card);
    }

    /**
     * Coloca todas as cartas da mão do jogador no deck de descarte.
     */
    public void discardAll(){

        int len = handCards.size();

        for(int i = 0; i < len; i++){

            binDeck.add(i, handCards.remove(0));
        }

        if(buyDeck.isEmpty())
        {
            resetBuy();
        }
    }

    public void Shuffle(){
        Collections.shuffle(buyDeck);
    }

}
