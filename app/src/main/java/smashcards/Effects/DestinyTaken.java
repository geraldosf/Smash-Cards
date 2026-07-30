package smashcards.Effects;

import smashcards.Entities.Enemy;
import smashcards.Entities.Entity;
import smashcards.Entities.Enemy.TargetType;

public class DestinyTaken extends Effect {

    public DestinyTaken(Entity owner)
    {
        super("DestinyTaken","\u10DA", owner, 4,"Destino Roubado!",
        "Roube o destino do oponente." +
        "Ele passara a atacar membros do proprio time, mas ainda pode ser atacado");
    }

    public void applyEffect()
    {
        ((Enemy)owner).changeTargetType(TargetType.Enemies);
        update();
    }
}
