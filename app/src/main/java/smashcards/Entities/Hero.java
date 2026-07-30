package smashcards.Entities;
import java.util.Vector;

import com.google.gson.annotations.Expose;

import smashcards.DeckManager;
import smashcards.Cards.Card;

/**
 * Classe que define atributos e métodos principais de um Herói.
 */
public class Hero extends Entity {

    private int MP;
    @Expose
    private int Max_MP;
    private DeckManager deck;
    @Expose
    private Classes classType;
    @Expose
    private int currency;
    @Expose
    private int level;

    public enum Classes
    {
        Wizard,
        Programmer
    }
    

    /**
     * Inicia uma instancia de Herói com os atributos principais.
     * @param setName define Nome do heroi.
     * @param setHP define HealthPoints do heroi.
     * @param setMP define ManaPoints do heroi.
     * @param setSP define ShieldPoints do heroi.
     * @param damage define dano de parametro sobre as cartas.
     */
    public Hero(String setName, int setHP, int setMP, int damage, Classes classType, int criticalChance, int speed) {
        super(setName, setHP, damage, Type.HERO, criticalChance, speed);

        MP = setMP;
        Max_MP = MP;
        this.classType = classType;
        this.currency = 100;
        this.level = 1;

        deck = new DeckManager(classType);
    }

    @Override
    public void newTurn() {
        SP = 0; 
        MP = Max_MP;
        resetExtraDamage();
    }

    /**
     * Obtem o MP atual da entidade.
     * @return Retorna o valor atual das ManaPoints
     */
    public int getMana()
    {
        return MP;
    }

    /**
     * Obtem o MP máximo da entidade.
     * @return Inteiro representando a mana máxima do herói.
     */
    public int getMaxMana()
    {
        return Max_MP;
    }

    public Classes getType()
    {
        return classType;
    }

    public int getCurrency()
    {
        return currency;
    }

    public void increaseCurrencyBy(int value)
    {
        this.currency += value;
    }

    public void levelUp()
    {
        this.level++;
    }

    public int getCost()
    {
        return 10 * level;
    }

    /**
     * Reduz a mana da entidade pelo valor dado.
     * @param value Quantidade de mana a ser deduzida.
     */
    public void reduceMana(int value){
        MP -= value;
    }

    /**
     * Metodo para aumentar a mana do heroi
     * @param value valor que aumentara a mana
     */
    public void addMana(int value)
    {
        MP += value;

        if(MP > getMaxMana()){
            MP = getMaxMana();
        }
    }

    /**
     * Metodo apra aumentar a Vida maxima do heroi
     * @param value valor a aumentar do Hp maximo
     */
    public void increaseMaxHealthBy(int value)
    {
        this.Max_HP += value;
    }

    /**
     * Metodo para aumentar a Mana Maxima do heroi
     * @param value Valor a auemntar o MP maximo
     */
    public void increaseMaxManaBy(int value)
    {
        this.Max_MP += value;
    }

    /**
     * Metodo para determinar novo valor de mana maxima
     * @param value valor novo da MP_Maxima
     */
    public void setMaxMP(int value)
    {
        this.Max_MP = value;
    }

    /**
     * Reseta o MP atual para o máximo.
     */
    public void resetMana()
    {
        MP = Max_MP;
    }

    /**
     * Obtém as cartas da mão do heroi.
     * @return Vetor de cartas contendo as cartas da mão do herói.
     */
    public Vector<Card> getHandCards()
    {
        return deck.getHandCards();
    }

    /**
     * Obtem a quantidade de cartas do pilha de Compra.
     * @return Inteiro contendo a quantidade de cartas da pilha de compra.
     */
    public int getBuyDeckSize(){
        return deck.getBuyDeckSize();
    }

    /**
     * Checa se a mão do herói está vazia.
     * @return True caso a mão do herói esteja vazia, False caso contrário.
     */
    public boolean isHandEmpty(){
        if(getHandCards().isEmpty()){
            return true;
        }

        return false;
    }

    /**
     * Puxa cartas do baralho de compra.
     * @param qtd Inteiro da quantidade de cartas para serem puxadas.
     */
    public void drawCards(int qtd){

        deck.draw(qtd);
    }

    public void shuffleDeck(){
        deck.Shuffle();
    }

    public void addCard(Card card){
        deck.addCard(card);
    }

    /**
     * Retorna a carta do indice das cartas da mão do Héroi.
     * @param index Indice da carta a ser obtida da mão do herói.
     * @return Carta do indice enviado.
     */
    public Card getCard(int index)
    {
        return deck.getHandCard(index);
    }

    /**
     * Usa carta selecionada.
     * @param target Alvo em quem vai usar a carta.
     * @param index Indice em que a carta estava.
     */
    public void useCard(int index, Vector<Entity> targets, boolean critical, int extraDamage){
        
        deck.use(index, targets, critical, extraDamage  );
    }

    /**
     * Tira todas as cartas da mao e coloca no descarte
     */
    public void discardCards(){
        deck.discardAll();
    }
}
