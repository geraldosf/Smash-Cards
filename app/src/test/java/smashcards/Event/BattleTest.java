package smashcards.Event;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.mockito.Mockito.*;

import smashcards.Teams;
import smashcards.UI.ScreenManager;
import smashcards.Effects.*;

import java.util.Vector;
import smashcards.Cards.*;
import smashcards.Entities.*;
import smashcards.Entities.Enemies.Knight;
import smashcards.Entities.Heroes.Wizard;

@ExtendWith(MockitoExtension.class)
public class BattleTest {

    //Faco o mocking de screenmanager pra inicializar battle
    @Mock
    ScreenManager screenManager;
    
    @Test
    void battleNotifyEffect()
    {
        //Inicializacao da Battle
        Wizard wizard = new Wizard();
        Knight knight = new Knight();
        Teams team = new Teams();
        Poison poison = new Poison(wizard);
        Burn burn = new Burn(knight);

        team.addEnemy(knight);
        team.addPlayer(wizard);
        int wizardHealth = wizard.getHealth();
        int knightHealth = knight.getHealth();
        
        Battle battle = new Battle(team, screenManager);

        //Adicao dos efeitos
        battle.addSubscriber(Battle.Event.turnStart, knight, burn);
        battle.notifyEffects(Battle.Event.turnStart, knight);

        assertEquals(knight.getHealth(), knightHealth - 20);
        assertEquals(burn.getStacks(),1 );

        battle.addSubscriber(Battle.Event.turnStart, wizard, poison);
        battle.notifyEffects(Battle.Event.turnStart,wizard);

        assertEquals(wizard.getHealth(), wizardHealth - 20);
        assertEquals(poison.getStacks(), 1);

        battle.notifyEffects(Battle.Event.turnStart,wizard);

    }

    @Test
    void removeEffects()
    {
        //Inicializacao do battle
        Wizard wizard = new Wizard();
        Knight knight = new Knight();
        Teams team = new Teams();
        Poison poison = new Poison(wizard);

        team.addEnemy(knight);
        team.addPlayer(wizard);
        Battle battle = new Battle(team, screenManager);
        battle.addSubscriber(Battle.Event.turnStart, wizard, poison);

        int wizardHealth;
        int poisonStacks;
        while(poison.getStacks() != 0)
        {
            wizardHealth = wizard.getHealth();
            poisonStacks = poison.getStacks();
            battle.notifyEffects(Battle.Event.turnStart, wizard);

            assertEquals(wizardHealth - 20, wizard.getHealth());
            assertEquals(poison.getStacks(),poisonStacks - 1);
        }

        assertEquals(poison.getStacks(),0);
        assertEquals(wizard.getHealth(), 60);

    }

    @Test
    void drawCardsAddsToHeroHand()
    {
        Wizard wizard = new Wizard();
        Knight knight = new Knight();
        Teams team = new Teams();

        team.addEnemy(knight);
        team.addPlayer(wizard);
        Battle battle = new Battle(team, screenManager);

        for(int i = 0; i < 4; i++) //forco a pegar varias vezes pra garnatir q n tem erro
        {
            battle.drawCards(wizard);
            assertEquals(wizard.getHandCards().size(), 4);
            wizard.discardCards();
        }
    }

    @Test
    void heroTurnEndsCorrectly()
    {
        Wizard wizard = spy(new Wizard());
        Knight knight = new Knight();
        Teams team = new Teams();

        team.addEnemy(knight);
        team.addPlayer(wizard);
        Battle battle = spy(new Battle(team, screenManager));

        doReturn(1).when(battle).selectMainOption();

        battle.setCurrentEntity(wizard);
        battle.heroTurn();

        verify(wizard).discardCards();
    }

    @Test
    void useCardOptionOnEnemy()
    {
        Wizard wizard = spy(new Wizard());
        Knight knight = new Knight();
        Teams team = new Teams();
        guaranteeFirstCard(wizard, Card.TargetType.Enemies);
        Vector<Card> heroCards;

        heroCards = wizard.getHandCards();
        team.addEnemy(knight);
        team.addPlayer(wizard);
        Battle battle = spy(new Battle(team, screenManager));

        battle.setCurrentEntity(wizard);
        doReturn(0).when(battle).chooseCard(heroCards,0);
        doReturn(0).when(battle).chooseUseCardMenu(heroCards);
        doReturn(0).when(battle).chooseEnemy();

        Vector<Entity> entities = new Vector<>();
        entities.add(new Knight());

        battle.useCardOption();
    }

    void guaranteeFirstCard(Hero hero, Card.TargetType type)
    {
        while(true)
        {
            hero.drawCards(1);
            if(hero.getHandCards().get(0).getTargetType() == type)
                break;
        }
    }

    @Test
    void enemyTurnTest()
    {
        //Inicializacao do battle
        Teams team = createTeam(1, 1);
        Enemy knight = team.getEnemies().get(0);
        Battle battle = spy(new Battle(team, screenManager));

        battle.setCurrentEntity(knight);
        battle.selectEnemyActions();
        battle.enemyTurn();

        verify(knight).act(battle); //so checo se estou chamando o metodo act, o que ele faz em si eh outro teste unitario
    }

    //@Test
    //void chooseEnemyReturnsEnemy()
    //{
    //    Teams team = createTeam(1, 2);
    //    Battle battle = spy(new Battle(team, screenManager));
    //
    //    setKeyStroke(KeyType.ArrowDown,KeyType.Enter);
    //    int index = battle.chooseEnemy();
    //    Enemy chosenEnemy = team.getEnemies().get(index);
    //
    //    assertEquals(chosenEnemy, team.getEnemies().get(1));
    //}

    //@Test 
    //void chooseHeroReturnHero()
    //{
    //    Teams team = createTeam(2, 1);
    //    Battle battle = spy(new Battle(team, screenManager));
    //
    //    setKeyStroke(KeyType.ArrowDown,KeyType.Enter);
    //    int index = battle.chooseHero();
    //    Hero chosenHero = team.getHeroes().get(index);
    //
    //    assertEquals(chosenHero,team.getHeroes().get(1));
        
    //}


    /**
     * Escolha em ordem as teclas que o player deve digitar
     * @param keyStrokes Eh da forma Enter, ArrowDown, ArrowLeft,ArrowRight,ArrowUp
     */
    //private void setKeyStroke(KeyType ...types)
    //{
    //    KeyStroke[] keyStrokes = new KeyStroke[types.length];
    //    for(int i = 0; i < types.length; i++)
    //    {
    //        KeyStroke key = mock(KeyStroke.class);
    //        when(key.getKeyType()).thenReturn(types[i]);
    //        keyStrokes[i] = key;
    //    }
   // }

    private Teams createTeam(int heroNumber, int enemyNumber)
    {
        Teams team = new Teams();
        for(int i = 0; i < heroNumber; i++)
        {
            Wizard wizard = spy(new Wizard());
            team.addPlayer(wizard);
        }
        for(int i = 0; i < enemyNumber; i++)
        {
            Knight knight = spy(new Knight());
            team.addEnemy(knight);
        }
        return team;
    }
}
