package smashcards.Moves;

import smashcards.Entities.Enemy;
import smashcards.Entities.Entity;
import smashcards.Event.Publisher;
import smashcards.Effects.Effect;

import java.util.Vector;

public abstract class Move {
    
    private String name;
    protected Enemy owner;
    protected Entity target;

    private Vector<Effect> effects;

    public Move(String name, Enemy owner,  Entity target){
        this.name = name;
        this.owner = owner;
        this.target = target;

        effects = new Vector<>();
    }

    public abstract void act();

    public String getName(){
        return name;
    }

    public Entity getTarget(){
        return target;
    }

    public void changeTarget(Entity target){
        this.target = target;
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
}
