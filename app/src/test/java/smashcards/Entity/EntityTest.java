package smashcards.Entity;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

import smashcards.Entities.Enemy;
import smashcards.Entities.Enemies.DarkMagician;
import smashcards.Entities.Enemies.Knight;
import smashcards.Entities.Heroes.Wizard;

public class EntityTest {
    

    @Test
    void addShieldaddsShield()
    {
        Wizard wizard = new Wizard();
        wizard.addShield(67);
        assertEquals(67, wizard.getShield());
    }

    @Test
    void getHealthIsCorrect()
    {
        Wizard wizard = new Wizard();
        assertEquals(wizard.getHealth(), 100);
    }

    @Test
    void takeDamageWithTrueDamage()
    {
        Enemy wizard = new DarkMagician();
        int newHealth = wizard.getHealth() - 67;
        wizard.takeDamage(67, false, false);
        assertEquals(newHealth, wizard.getHealth());
    }

    @Test
    void takeDamageWithShield()
    {
        Wizard wizard = new Wizard();
        Knight knight = new Knight();
        DarkMagician magician = new DarkMagician();

        int damage = 67;
        int newHealthWizard = wizard.getHealth() - damage + 10;
        int healthKnight = knight.getHealth();

        wizard.addShield(10);
        knight.addShield(damage);

        wizard.takeDamage(damage, true, false); //condicao que escudo < dano
        knight.takeDamage(damage, true, false); //condicao que escudo >= dano
        magician.takeDamage(magician.getHealth() + 67,true, false); //condicao que HP < 0

        assertEquals(newHealthWizard, wizard.getHealth());
        assertEquals(healthKnight, knight.getMaxHealth());
        assertEquals(0, magician.getHealth());
    }

    @Test
    void isAliveWorks()
    {
        Wizard wizard = new Wizard();
        Knight knight = new Knight();
        DarkMagician magician = new DarkMagician();

        wizard.takeDamage(wizard.getHealth(), false, false);
        knight.takeDamage(knight.getHealth() + 67, false, false);
        magician.takeDamage(magician.getHealth() - 67, false, false);

        assertFalse(wizard.isAlive());
        assertFalse(knight.isAlive());
        assertTrue(magician.isAlive());
    }

    @Test
    void addHealthAddsHealth()
    {
        Wizard wizard = new Wizard();
        Knight knight = new Knight();

        int lifeWizard = wizard.getHealth();
        int lifeKnight = knight.getHealth();

        wizard.takeDamage(67, false, false);
        knight.takeDamage(67, false, false);
        wizard.addHealth(20);
        knight.addHealth(lifeKnight);

        assertEquals(lifeWizard -67 + 20, wizard.getHealth());
        assertEquals(lifeKnight, knight.getHealth());
    }

    @Test
    void isHeroWorks()
    {
        Wizard wizard = new Wizard();
        Knight knight = new Knight();
        boolean isWizardHero = wizard.isHero();
        boolean isKnightHero = knight.isHero();

        assertTrue(isWizardHero);
        assertFalse(isKnightHero);
    }

    @Test
    void isEnemyWords()
    {
        Wizard wizard = new Wizard();
        DarkMagician magician = new DarkMagician();
        boolean isMagicianEnemy = magician.isEnemy();
        boolean isWizardEnemy = wizard.isEnemy();

        assertTrue(isMagicianEnemy);
        assertFalse(isWizardEnemy);
    }

    @Test
    void getDamageReturnDamage()
    {
        Knight knight = new Knight();
        Wizard wizard = new Wizard();
        DarkMagician magician = new DarkMagician();

        assertEquals(knight.getDamage(), 30);
        assertEquals(wizard.getDamage(), 0);
        assertEquals(magician.getDamage(),50);
    }

    @Test
    void getNameReturnName()
    {
        Wizard wizard = new Wizard();
        DarkMagician magician = new DarkMagician();
        Knight knight = new Knight();

        assertEquals(magician.getName(), "DarkMagician");
        assertEquals(knight.getName(), "Knight");
        assertEquals(wizard.getName(), "Wizard");
    }

    @Test
    void resetManaWorks()
    {
        Wizard wizard = new Wizard();

        wizard.reduceMana(40);
        assertEquals(wizard.getMana(), 60);

        wizard.resetMana();
        assertEquals(wizard.getMana(), wizard.getMaxMana());
    }

    @Test
    void newTurnResetsStats()
    {
        Wizard wizard = new Wizard();

        wizard.addShield(67);
        wizard.reduceMana(40);

        assertEquals(wizard.getShield(), 67);
        assertEquals(wizard.getMana(), 60);

        wizard.newTurn();

        assertEquals(wizard.getShield(), 0);
        assertEquals(wizard.getMana(), wizard.getMaxMana());
    }

}
