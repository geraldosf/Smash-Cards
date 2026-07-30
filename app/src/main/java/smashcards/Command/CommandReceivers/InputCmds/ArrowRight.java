package smashcards.Command.CommandReceivers.InputCmds;

import smashcards.MatrixTraversal;
import smashcards.Command.Command;

public class ArrowRight implements Command{
    
    public ArrowRight()
    {

    }
    public void execute()
    {
        MatrixTraversal matrixTraversal = MatrixTraversal.getMatrixTraversal();
        matrixTraversal.matrixRefresh(0, +1);
    }

}
