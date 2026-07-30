package smashcards.Entities;

import smashcards.GameObject;
import smashcards.Effects.Effect;
import smashcards.Event.Battle;
import smashcards.Event.Publisher;
import smashcards.UI.Designer;

import java.util.HashMap;
import java.util.Random;

import com.google.gson.annotations.Expose;
import com.googlecode.lanterna.graphics.TextGraphics;

/**
 * Classe que define atributos e métodos principais de uma Entidade.
 */
public abstract class Entity extends GameObject{

    /**
     * Enum que define o tipo da entidade.
     */
    public enum Type
    {
        HERO,
        ENEMY;
    };

    private String name;
    @Expose
    protected int HP;
    @Expose
    protected int Max_HP;
    protected int baseDamage;
    protected Type property;
    protected int speed;
    protected boolean canDoAction;
    private int criticalChance;

    /**
     * Dano adiciona que a entidade possui.
     */
    protected int extraDamage;
    /**
     * Valor de escudo da carta.
     */
    protected int SP;
    /**
     * Hashmap do efeitos em ação na carta.
     */
    protected HashMap<String, Effect> statusEffects;

    /**
     * Classe que define atributos e métodos principais de uma Entidade.
     * @param setName Define nome para a entidade.
     * @param setHP Define os HealthPoints para a entidade.
     * @param setSP Define os ShieldPoints para a entidade.
     * @param setDamage Define o DanoBase para a entidade.
     * @param setType Define o tipo de entidade, ou eh Heroi ou eh Inimigo.
     */
    Entity(String setName, int setHP, int setDamage, Type setType, int criticalChance, int speed) 
    {
        name = setName;
        HP = setHP;
        Max_HP = setHP;
        SP = 0;
        baseDamage = setDamage;
        property = setType;
        this.criticalChance = criticalChance;
        this.speed = speed;

        extraDamage = 0;
        canDoAction = true;
        statusEffects = new HashMap<String, Effect>();
    }

    @Override
    public void draw(TextGraphics tg){
        Designer.drawPlaceholderEntity(tg, x, y);
    }

    /**
     * Obtem o nome da entidade.
     * @return String com o nome da entidade.
     */
    public String getName()
    {
        return name;
    }

    /**
     * Define o HP atual do heroi
     * @param value
     */
    public void setHP(int value)
    {
        HP = value;
    }

    /**
     * Obtem a vida da entidade.
     * @return Inteiro com o valor do HP atual.
     */
    public int getHealth()
    {
        return HP;
    }

    /**
     * Adiciona vida para uma entidade.
     * @param value Inteiro a ser adicionado.
     */
    public void addHealth(int value){
        HP += value;

        if(HP > Max_HP){
            HP = Max_HP;
        }
    }

    /**
     * Ontem a vida maxima da entidade.
     * @return Inteiro representando a vida máxima da entidade.
     */
    public int getMaxHealth()
    {
        return Max_HP;
    }

    /**
     * Metodo para determinar a vida maxima do heroi
     * @param value Valor da nova vida maxima
     */
    public void setMaxHealth(int value)
    {
        this.Max_HP = value;
    }

    /**
     * Obtem os ShieldPoints da entidade.
     * @return Inteiro representando o Shield atual da entidade.
     */
    public int getShield()
    {
        return SP;
    }

    /**
     * Adiciona ShielPoints para a entidade.
     * @param value Valor de escudo que sera adicionado.
     */
    public void addShield(int value)
    {
        SP += value;
    }

    /**
     * Reseta todas as variáveis necessárias para o novo turno.
     */
    public abstract void newTurn();

    /**
     * Obtem o dano base da Entidade.
     * @return Inteiro representado o dano base da entidade.
     */
    public int getDamage()
    {
        return baseDamage;
    }

    /** Obtem a velocidade da entidade.
     * @return Inteiro representado a velocidade da entidade.
     */
    public int getSpeed()
    {
        return speed;
    }

    /** 
     * Obtem o mapa hash dos efeitos que afligem a entidade.
     * @return HashMap com os efeitos de status da entidade.
    */
    public HashMap<String, Effect> getStatusEffects()
    {
        return statusEffects;
    }

    /**
     * Retorna um boolean se pode ou nao fazer uma acao.
     * @return True se a entidade pode realizar ação, False se não.
     */
    public boolean canDoAction()
    {
        return canDoAction;
    }

    /**
     * Define se a entidade pode agir.
     * @param actionStatus Seta se a tropa pode agir ou não.
     */
    public void setCanDoAction(boolean actionStatus)
    {
        canDoAction = actionStatus;
    }

    public int getExtraDamage(){
        return extraDamage;
    }

    /**
     * Define um dano adicional para os ataques.
     * @param extra Valor do dano extra para a entidade.
     */
    public void setExtraDamage(int extra)
    {
        extraDamage += extra;
    }

    /**
     * Reseta o dano extra para 0.
     */
    public void resetExtraDamage()
    {
        extraDamage = 0;
    }

    /**
     * Verifica se a entidade esta viva ou nao.
     * @return True se a entidade está viva, False se não.
     */
    public boolean isAlive()
    {
        if(HP <= 0) {
            return false;
        } else {
        return true;
        }
    }

    /**
     * Identifica se a entidade eh heroi ou nao.
     * @return True se a entidade for um herói, False se não.
     */
    public boolean isHero()
    {
        if(property == Type.HERO){
            return true;
        }

        return false;
    }

    public boolean criticalHit(){
        Random random = new Random();

        if(random.nextInt(101 - criticalChance) == 0){
            return true;
        }

        return false;
    }

    /**
     * Idetifica se a entidada eh um vilao ou nao.
     * @return True se a entidade for um inimigo, False se não.
     */
    public boolean isEnemy()
    {
        if(property == Type.ENEMY){
            return true;
        }

        return false;
    }

    /**
     * Faz com que a entidade receba dano.
     * @param damage Dano bruto a ser recebido.
     * @param applyShield Define se deve aplicar escudo no calculo do dano.
    */
    public void takeDamage(int damage, boolean applyShield, boolean criticalChance)
    {
        if(criticalChance){
            damage *= 2;
        }

        if(applyShield){
            if(SP <= damage)
            {
                damage -= SP;
                SP = 0;
            }
            else
            {
                SP -= damage;
                damage = 0;
            }
        }
        HP -= damage;

        if(HP < 0){
            HP = 0;
        }       
    }

    /**
     * Adiciona um efeito de status a entidade
     * @param newEffect Efeito que deve ser adicionado.
     * @param pub Publisher do battle.
     */
    public void addEffect(Effect newEffect, Publisher pub)
    {
        String effectName = newEffect.getName();

        if(statusEffects.containsKey(effectName)){
            Effect effect = statusEffects.get(effectName);
            effect.addStack(newEffect.getStacks());
        } else {
            statusEffects.put(effectName, newEffect);
            pub.addSubscriber(Battle.Event.turnStart, this, newEffect);
        }
    }

    /**
     * Remove um efeito de status a entidade.
     * @param effect Efeito que deve ser removido.
     */
    public void removeEffect(Effect effect)
    {
        statusEffects.remove(effect.getName());
    }
    
    public boolean hasEffect(String name){

        if(statusEffects.containsKey(name)){
            return true;
        }

        return false;
    }

    public Effect getEffect(String name){
        return statusEffects.get(name);
    }
}
