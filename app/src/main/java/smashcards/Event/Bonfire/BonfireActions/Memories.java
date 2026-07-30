package smashcards.Event.Bonfire.BonfireActions;

import smashcards.Event.Battle;
import smashcards.Event.Event;
import smashcards.GameSaver.HeroLoader;
import smashcards.UI.ScreenManager;
import smashcards.Teams;
import smashcards.Entities.Enemies.DarkMagician;
import smashcards.Entities.Enemies.Knight;
import smashcards.Entities.Heroes.Wizard;

import java.util.Random;
import smashcards.Entities.Hero;


public class Memories extends Event{

    Teams temp;
    Hero originalHero;

    /**
     * Carrega o menu de memoria
     * @param screenManager gerenciador da tela
     * @param teams time atual
     * </p> Eh criado um heroi prototipo, cujo unico objetivo eh nessa versao. Ele serve apenas
     * Para iniciar a batlha.
     */
    public Memories(ScreenManager screenManager, Teams teams)
    {
        super(screenManager);
        this.originalHero = teams.getHeroes().get(0);
        this.temp = null;
    }

    public void openMemories()
    {
        Teams teamMemory = new Teams();
        Hero tempHero = new Wizard();
        HeroLoader.copyParameters(this.originalHero, tempHero);
        teamMemory.addPlayer(tempHero);
        Random random = new Random();
        for(int i = 0; i < random.nextInt(3) + 1; i++)
        {
            switch (random.nextInt(2)) 
            {
                case 0:
                    teamMemory.addEnemy(new DarkMagician());
                    break;
                case 1:
                    teamMemory.addEnemy(new Knight());     
                default:
                    break;
            }
        }
       new Battle(teamMemory, screenManager).startBattle(); 
    }

}
