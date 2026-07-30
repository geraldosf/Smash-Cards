package smashcards.Event.Bonfire;

import smashcards.Event.Event;
import smashcards.UI.ScreenManager;
import smashcards.MatrixTraversal;
import smashcards.Teams;
import smashcards.Command.ClickableCommand;
import smashcards.Command.CommandInvoker;
import smashcards.Command.CommandReceivers.BonfireCmds.LevelUpCmd;
import smashcards.Command.CommandReceivers.BonfireCmds.MarketCmd;
import smashcards.Command.CommandReceivers.BonfireCmds.MemoriesCmd;

import java.util.Vector;

public class OpenBonfire extends Event{
    
    private Vector<Vector<ClickableCommand>> matrix;
    private MatrixTraversal matrixIterator;

    public OpenBonfire(ScreenManager screenManager, Teams teams)
    {
        super(screenManager);
        this.team = teams;
        makeOptions();
        matrixIterator = MatrixTraversal.getMatrixTraversal();
    }

    public void openBonfire()
    {
        resetMatrix();
        CommandInvoker commandInvoker = CommandInvoker.getCommandInvoker();

        while(true)
        {
            resetMatrix();
            screenManager.openBonfire(matrixIterator.selectedValueCoord());
            String str = screenManager.getInputScreen().keyTransform();
            if(str == "ESC")
                break;
            commandInvoker.selectCommand(str);
            screenManager.wait(50);
        }
    }

    private void resetMatrix()
    {
        if(matrix != matrixIterator.getMatrix())
            matrixIterator.setMatrix(matrix, 3,1);
    }

    private void makeOptions()
    {
        System.out.println("DEBUG em OpenBonfire: " + team);
        Vector<ClickableCommand> options = new Vector<>();
        options.add(new LevelUpCmd(screenManager, this.team));
        options.add(new MarketCmd(screenManager, this.team));
        options.add(new MemoriesCmd(screenManager, team));
        
        Vector<Vector<ClickableCommand>> matrix = new Vector<>();
        matrix.add(options);
        this.matrix = matrix;
    }


}
