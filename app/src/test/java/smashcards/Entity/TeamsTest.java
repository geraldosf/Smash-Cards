package smashcards.Entity;
import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.Vector;

import org.junit.jupiter.api.Test;

import smashcards.Entities.Enemies.Knight;
import smashcards.Entities.Heroes.Wizard;
import smashcards.Teams;
import smashcards.Entities.Hero;
import smashcards.Entities.Enemy;

public class TeamsTest {
    

    @Test
    void addPlayerAddsHero()
    {
        Vector<Hero> comparison = new Vector<>();
        Teams teams = new Teams();

        for(int i = 0; i < 5; i++)
        {
            Wizard wizard = new Wizard();
            teams.addPlayer(wizard);
            comparison.add(wizard);
        }
        assertEquals(teams.getHeroes(), comparison);
        
    }

    @Test
    void addEnemyAddsEnemy()
    {
        Vector<Enemy> comparison = new Vector<>();
        Teams teams = new Teams();

        for(int i = 0; i < 5; i++)
        {
            Knight knight = new Knight();
            teams.addEnemy(knight);
            comparison.add(knight);
        }
        assertEquals(teams.getEnemies(), comparison);
        
    }
}
