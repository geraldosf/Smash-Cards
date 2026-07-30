package smashcards.Event.Bonfire.BonfireActions;

import java.util.Vector;
import smashcards.Event.Event;
import smashcards.Event.Bonfire.BonfireActions.LevelUpAuxiliar.StatusNames;
import smashcards.UI.ScreenManager;
import smashcards.Teams;
import smashcards.Entities.Hero;
import smashcards.Command.CommandInvoker;
import smashcards.MatrixTraversal;


public class LevelUp extends Event {
    
    private Vector<LevelUpAuxiliar> levelMap;
    private Hero hero;
    private MatrixTraversal matrixTraversal;
    private int currency;
    private int cost;

    public LevelUp(ScreenManager screenManager, Teams teams)
    {
        super(screenManager);
        this.hero = teams.getHeroes().get(0);
        createStatus();
        this.matrixTraversal = MatrixTraversal.getMatrixTraversal();
    }

    public void showLevelUP()
    {
        matrixTraversal.setMatrix(levelMap, 1, 2);
        CommandInvoker commandInvoker = CommandInvoker.getCommandInvoker();
        while(true)
        {
            refreshCost();
            screenManager.openLevelUpMenu(levelMap,matrixTraversal.selectedValueCoord(),
                                        this.currency,this.cost);
            String str = screenManager.getInputScreen().keyTransform();
            if(str.equals("ESC"))
                break;
            commandInvoker.selectCommand(str);  
            screenManager.wait(50);
        }
    }

    /**
     * Atualiza as moedas disponiveis na tela
     * E o valor para evoluir
     */
    private void refreshCost()
    {
        currency = hero.getCurrency();
        cost = hero.getCost();
    }

    /**
     * Metodo para criar o vetor de status e de valores escolhidos 
     * </p>Cria um vetor do nome que pode upar
     * </p> Cria um vetor do nivel dos status
     */
    private void createStatus()
    {
        Vector<LevelUpAuxiliar> levelMap = new Vector<>();
        LevelUpAuxiliar auxiliar1 = new LevelUpAuxiliar(hero,StatusNames.HEALTH);
        LevelUpAuxiliar auxilair2 = new LevelUpAuxiliar(hero, StatusNames.MANA);
        levelMap.add(auxiliar1);
        levelMap.add(auxilair2);

        this.levelMap = levelMap;
    }

}
