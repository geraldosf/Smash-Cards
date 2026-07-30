package smashcards.Effects;

import smashcards.Entities.Entity;

/**
* Classe que define atributos e métodos principais de um efeito.
*/
public abstract class Effect {

    private String name;

    /**
     * Alvo da carta.
     */
    protected Entity owner;
    /**
     * Quantidade de acumulos do efeito.
     */
    protected int stacks;
    /**
     * Simbolo do efeito.
     */
    protected String symbol;
    /**
     * Descrição do efeito.
     */
    protected String description;
    /**
     * String para quando o alvo sofrer efeito.
     */
    protected String effectWarn;

    /**
     * Inicia uma instancia de Efeito com os atributos principais.
     * @param name Nome do efeito.
     * @param symbol Simbolo do efeito.
     * @param owner Entidade que possui o efeito.
     * @param stacks Acumulos do efeito em turnos.
     * @param effectWarn Aviso quando o efeito é aplicado.
     * @param setDescription Descrição do efeito.
     */
    public Effect(String name, String symbol, Entity owner, int stacks, String effectWarn, String setDescription){
        this.name = name;
        this.owner = owner;
        this.stacks = stacks;
        this.effectWarn = effectWarn;
        this.symbol = symbol;
        this.description = setDescription;
    }

    /**
     * Aplica o efeito no alvo.
     */
    public abstract void applyEffect();

    /**
     * Retorna o nome do efeito.
     * @return Strint contendo o nome do efeito.
     */
    public String getName(){
        return name;
    }

    /**
    * Retorna o simbolo do efeito.
    * @return String contendo o simbolo do efeito.
    */
    public String getSymbol(){
        return symbol;
    }

    /**
     * Retorna o alvo do efeito.
     * @return Entity do alvo do efeito.
     */
    public Entity getOwner(){
        return owner;
    }

    /**
     * Retorna a descrição do efeito.
     * @return String contendo a descrição do efeito.
     */
    public String getDescription(){
        return description;
    }

    /**
     * Adiciona acumulos para o efeito.
     * @param qtd Quantidade de stacks para adicionar.
     */
    public void addStack(int qtd){
        stacks += qtd;
    }

    /**
     * Retorna a quatidade de acumulos do efeito.
     * @return Inteiro contendo a quantidade de acúmulos.
     */
    public int getStacks(){
        return stacks;
    }

    /**
     * Obtem o aviso da carta.
     * @return String contendo o aviso do efeito.
     */
    public String getWarning(){
        return effectWarn;
    }

    /** 
    * Reduz um contador do efeito. 
    */
    public void update(){
        stacks -= 1;
    }
}
