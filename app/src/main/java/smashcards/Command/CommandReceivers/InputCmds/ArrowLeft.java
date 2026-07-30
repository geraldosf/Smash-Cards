package smashcards.Command.CommandReceivers.InputCmds;

import smashcards.MatrixTraversal;
import smashcards.Command.Command;

public class ArrowLeft implements Command{
    

    public ArrowLeft()
    {

    }
    public void execute()
    {
        MatrixTraversal matrixTraversal = MatrixTraversal.getMatrixTraversal();
        matrixTraversal.matrixRefresh(0, -1);
    }
}
