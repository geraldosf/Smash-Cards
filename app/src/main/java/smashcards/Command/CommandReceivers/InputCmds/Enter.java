package smashcards.Command.CommandReceivers.InputCmds;

import smashcards.Command.Command;
import smashcards.MatrixTraversal;

public class Enter implements Command{
    
    public Enter(){}

    public void execute()
    {
        MatrixTraversal matrixTraversal = MatrixTraversal.getMatrixTraversal();
        matrixTraversal.confirm();
    }

}
