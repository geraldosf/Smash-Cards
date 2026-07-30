package smashcards.Cards;

import smashcards.GameObject;
import smashcards.Entities.Entity;
import smashcards.Event.Publisher;
import smashcards.UI.Designer;
import smashcards.Effects.Effect;

import java.util.Vector;

import com.google.gson.annotations.Expose;
import com.googlecode.lanterna.graphics.TextGraphics;

/**
 * Classe que define atributos e métodos principais de uma carta.
 */
public abstract class Card extends GameObject{

    /**
     * Define o tipo de alvo da carta.
     */
    public enum TargetType
    {
        /**
         * Apenas aliados.
         */
        Allies,
        /**
         * Apenas inimigos.
         */
        Enemies,
        /**
         * Si mesmo.
         */
        Self,
        /**
         * Todos os aliados.
         */
        AllAllies,
        /**
         * Todos os inimigos.
         */
        AllEnemies,
    };

    @Expose
    private String name;
    private String nickName;
    private int manaCost;
    private String description;
    private TargetType targetType;
    private int price;

    private Vector<Effect> effects;

    /**
     * Inicia uma instancia de Carta com os atributos principais.
     * @param setName O nome da carta.
     * @param setManaCost O custo da carta.
     * @param setTargetType O tipo de alvo que será escolhido.
     * @param setDescription A descrição da carta.
     * @param setNickName A abreviação do nome da carta.
     */
    public Card(String setName, int setManaCost, TargetType setTargetType, String setDescription, String setNickName, int price)
    {
        name = setName;
        nickName = setNickName;
        manaCost = setManaCost;
        description = setDescription;
        targetType = setTargetType;
        this.price = price;

        effects = new Vector<>();
    }

    public void draw(TextGraphics tg)
    {
        Designer.drawPlaceholderCard(tg, x, y);

        highlight = false;
    }

    /**
     * Utiliza a açao da carta
     * @param target Alvo da carta.
     */
    public abstract void use(Vector<Entity> targets, boolean critical, int extraDamage);   

    /**
     * Retorna o nome da carta.
     * @return String com o nome da carta.
     */
    public String getName()
    {
        return name;
    }

    /**
     * Retorna a abreviação da carta.
     * @return String com a abreviação da carta.
     */
    public String getNickName()
    {
        return nickName;
    }

    /**
     * Retorna o custo da carta.
     * @return Inteiro com o custo de mana da carta.
     */
    public int getCost()
    {
        return manaCost;
    }

    public int getPrice()
    {
        return price;
    }

    /**
     * Retorna a descrição da carta.
     * @return String com a descrição da carta.
     */
    public String getDescription()
    {
        return description;
    }

    /**
     * Retorna o tipo de alvo da carta.
     * @return TargetType tipo de alvo da carta.
     */
    public TargetType getTargetType()
    {
        return targetType;
    }

    /**
     * Retorna o vetor de efeitos que a carta irá aplicar.
     * @return Vetor de Efeito da carta.
     */
    public Vector<Effect> getEffects(){
        return effects;
    }

    /**
     * Adiciona um efeito novo para a carta.
     * @param effect Efeito a ser adicionado.
     */
    protected void addEffect(Effect effect)
    {
        effects.add(effect);
    }

    /**
     * Ativa todos os efeitos da carta nos alvos.
     * @param pub Publisher do battle.
     */
    public void applyEfects(Publisher pub)
    {
        for(Effect effect : effects){
            effect.getOwner().addEffect(effect, pub);
        }

        effects.clear();
    }

    public void changeTargetType(TargetType type){
        targetType = type;
    }
}
