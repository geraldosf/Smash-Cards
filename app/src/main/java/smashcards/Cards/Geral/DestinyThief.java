package smashcards.Cards.Geral;

import smashcards.Entities.Entity;
import smashcards.Effects.DestinyTaken;

import java.util.Vector;

import smashcards.Cards.*;

public class DestinyThief extends Card {

public DestinyThief()
    {
        super("Ladrao de Destino",60,TargetType.Enemies,"Ativa o efeito de Destino Roubado." +
            "O inimigo passara a atacar os proprios aliados","DestinyThief", 150);
    }

    @Override
    public void use(Vector<Entity> targets, boolean critical, int extraDamage)
    {
        addEffect(new DestinyTaken(targets.get(0)));
    }
    
}