package smashcards.Event;

import java.util.Comparator;
import java.util.PriorityQueue;
import java.util.Vector;

import smashcards.Teams;
import smashcards.Entities.Entity;

/**
 * Classe que gerencia a sequência de turnos da batalha.
 */
public class TurnManager {

    private PriorityQueue<Entity> turnOrder;
    private boolean finishTurn;

    private Teams team;

    private boolean heroTurn;

    /**
     * Instancia um novo gerenciado de turno.
     * @param team Teams referenciando as entidades vivas.
     */
    public TurnManager(Teams team){

        turnOrder = new PriorityQueue<>(Comparator.comparingInt(Entity::getSpeed).reversed());

        this.team = team;

        heroTurn = false;
    }

    /**
     * Adiciona todos as entidades para uma nova rodada.
     */
    public void setTurnOrder(){
        turnOrder.addAll(team.getHeroes());
        turnOrder.addAll(team.getEnemies());
    }

    /**
     * Obtem o proximo do heap de turno.
     * @return Próxima entidade do turno.
     */
    public Entity getNext(){
        Entity next = turnOrder.poll();

        if(next.isHero()){
            heroTurn = true;
        } else{
            heroTurn = false;
        }

        return next;
    }

    /**
     * Checa se é turno de um herói.
     * @return True se for turno de um herói, False não.
     */
    public boolean isHeroTurn(){
        return heroTurn;
    }

    /**
     * Checa se deve finalizar um Round.
     * @return True caso deve finalizar o Round, False não.
     */
    public boolean shouldEndRound(){
        if(turnOrder.isEmpty()){
            return true;
        }

        return false;
    }

    /**
     * Define o fim de turno para True
     */
    public void endTurn()
    {
        finishTurn = true;
    }

    /**
     * Define que nao eh para terminar o turno. Fazer apenas no inicio de cada turno
     */
    public void startTurn()
    {
        finishTurn = false;
    }

    /**
     * Define se eh para terminar o turno
     * @return Retorna o bool finishTurn, True se for para terminar o turno,
     * e false se for para continuar
     */
    public boolean isTurnFinished()
    {
        return finishTurn;
    }

    /**
     * Remove as entidades mortas do heap de turno.
     * @param deadEntities Vetor de entidades para serem removidas.
     */
    public void removeDead(Vector <Entity> deadEntities)
    {
        if(!deadEntities.isEmpty())
        {
            for(Entity dead : new Vector<Entity>(deadEntities)) //crio nova copia pra n dar erro
            {
                turnOrder.remove(dead);
                deadEntities.remove(dead);
            }
        }
    }
}
