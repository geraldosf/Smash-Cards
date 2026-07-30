package smashcards.Command.CommandReceivers.InputCmds;

import smashcards.MatrixTraversal;
import smashcards.Command.Command;

public class ArrowDown implements Command{
    

    public ArrowDown()
    {

    }
    
    public void execute()
    {
        MatrixTraversal matrixTraversal = MatrixTraversal.getMatrixTraversal();
        matrixTraversal.matrixRefresh(+1, 0);
    }

}
