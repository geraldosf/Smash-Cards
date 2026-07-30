package smashcards.Cards.Programmer;

import smashcards.Entities.Entity;

import java.util.Vector;

import smashcards.Cards.Card;
import smashcards.Effects.Stun;

/**
 * Classe que implementa a carta Algoritmo em Grafos.
 */
public class GraphAlgorithm extends Card{
    
   /**
     * Instancia uma carta Algoritmo em Grafos.
     */
    public GraphAlgorithm()
    {
        super("Algoritmo Em Grafos", 30, TargetType.Enemies, "Inunda o inimigo com algoritmos de BFS e DFS."
         + "Ele recebe tanto conhecimento que fica atordoado pelo proximo turno", "GraphAlg", 100);
    }

    @Override
    public void use(Vector<Entity> targets, boolean critical, int extraDamage)
    {
        addEffect(new Stun(targets.get(0), 1));
    }
}