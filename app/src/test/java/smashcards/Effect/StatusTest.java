package smashcards.Effect;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotEquals;

import org.junit.jupiter.api.Test;
import smashcards.Effects.*;
import smashcards.Entities.Enemies.DarkMagician;
import smashcards.Entities.Heroes.Wizard;

public class StatusTest {
    
    @Test
    void PoisonDoesDamage()
    {
        Wizard wizard = new Wizard();
        Poison poison = new Poison(wizard);
        int duration = poison.getStacks();
        poison.applyEffect();
        assertEquals(wizard.getHealth(),80);
        assertEquals(duration - 1, poison.getStacks());
    }

    @Test
    void getNameReturnName()
    {
        Wizard wizard = new Wizard();
        Poison poison = new Poison(wizard);
        Burn burn = new Burn(wizard);
        FireProtection fireProtection = new FireProtection(wizard);
        Freeze freeze = new Freeze(wizard);
        SacredJudgment sacredJudgment = new SacredJudgment(0, wizard);
        Stun stun = new Stun(wizard, 1);
        ThunderCharge thunder = new ThunderCharge(wizard);

        assertEquals(poison.getName(), "Poison");
        assertEquals(burn.getName(), "Burn");
        assertEquals(fireProtection.getName(), "FireProtection");
        assertEquals(freeze.getName(), "Freeze");
        assertEquals(sacredJudgment.getName(), "SacredJudgment");
        assertEquals(stun.getName(), "Stun");
        assertEquals(thunder.getName(), "ThunderCharge");
    }

    @Test
    void getOwnerReturnCorrectOwner()
    {
        Wizard wizard = new Wizard();
        DarkMagician magician = new DarkMagician();


        Poison poison = new Poison(wizard);
        Burn burn = new Burn(magician);

        assertEquals(poison.getOwner(), wizard);
        assertNotEquals(poison.getOwner(), magician);

        assertEquals(burn.getOwner(), magician);
        assertNotEquals(burn.getOwner(), wizard);
    }

    @Test
    void AddsStackIncreasesDuration()
    {
        Wizard wizard = new Wizard();
        Poison poison = new Poison(wizard);
        int initStack = poison.getStacks();

        for(int i = 0; i < 5; i++)
        {
            poison.addStack(2);
        }

        assertEquals(initStack + 5*2, poison.getStacks());
    }

    @Test
    void thunderChargeApplyEffect()
    {
        Wizard wizard = new Wizard();
        ThunderCharge thunder = new ThunderCharge(wizard);
        int wizardHealth = wizard.getHealth();

        while(thunder.getStacks() > 0)
        {
            thunder.applyEffect();
        }

        assertEquals(wizardHealth - 70, wizard.getHealth());
    }

    @Test
    void freezeApplyEffect()
    {
        Wizard wizard = new Wizard();
        Freeze freeze = new Freeze(wizard);
        int initHealth = wizard.getHealth();

        freeze.applyEffect();

        assertEquals(wizard.getHealth(), initHealth - 10);
        assertFalse(wizard.canDoAction());
    }
    

}
