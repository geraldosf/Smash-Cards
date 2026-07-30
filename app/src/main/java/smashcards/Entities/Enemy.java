package smashcards.Entities;

import smashcards.Event.Publisher;
import smashcards.Moves.Move;

/**
 * Classe que define atributos e métodos principais de um Inimigo.
*/
public abstract class Enemy extends Entity {

    /**
     * Define o tipo de alvo da carta.
     */
    public enum TargetType
    {
        Enemies,
        Heroes,
        Self
    };

    /**
     * Classe que armazena as informações de ação do inimigo.
     */
    protected Move move;
    
    protected TargetType targetType;

    /**
     * Inicia uma instancia de Inimigo com os atributos principais.
     * @param setName Define o nome da entidade
     * @param setHP Define o HelathPoints da entidade
     * @param setMP Define ManaPoints da entidade
     * @param setSP Define os ShieldPoints da entidade
     * @param setDamage Define o DanoBase da entidade
     */
    public Enemy(String setName, int setHP, int setDamage, int speed)
    {
        super(setName, setHP, setDamage, Type.ENEMY, 10, speed);

        targetType = TargetType.Heroes;
    }

    @Override
    public void newTurn() {
        SP = 0;
        resetExtraDamage();
        targetType = TargetType.Heroes;
    }

    /**
     * Escolhe o ataque que ira utilizar.
     */
    public abstract void selectAttackMove(Entity target);

    public void changeTarget(Entity target){
        move.changeTarget(target);
    }

    /**
     * Retorna o alvo da próxima ação.
     * @return Entity da entidade alvo.
     */
    public Entity getTarget(){
        return move.getTarget();
    }

    public String getAction(){
        if(move != null){
            return move.getName();
        }

        return null;
    }
    /**
     * Utiliza o move selecionado.
     */
    public void act(Publisher publisher){
        move.act();
        move.applyEfects(publisher);
        move = null;
        resetExtraDamage();
    }

    public void changeTargetType(TargetType type){
        targetType = type;
    }

    public TargetType getTargetType(){
        return targetType;
    }
}
