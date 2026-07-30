package smashcards.Entities;

import java.util.HashMap;

import smashcards.Effects.Effect;

public class InitialEntity {

    private int initialHP;
    private int initialSP;

    private HashMap<String, Effect> initialEffects;

    public InitialEntity(int initialHP, int initialSP, HashMap<String, Effect> initialEffects){
        this.initialHP = initialHP;
        this.initialSP = initialSP;

        this.initialEffects = new HashMap<>(initialEffects);
    }

    public int getInitialHealth(){
        return initialHP;
    }

    public int getInitialShield(){
        return initialSP;
    }

    public HashMap<String, Effect> getInitialEffects(){
        return initialEffects;
    }
}