package smashcards.Command.CommandReceivers.BonfireCmds;

import smashcards.Command.ClickableCommand;
import smashcards.UI.ScreenManager;
import smashcards.Event.Bonfire.BonfireActions.Memories;
import smashcards.Teams;

public class MemoriesCmd implements ClickableCommand{
    
    Memories memoryInstace;

    public MemoriesCmd(ScreenManager screenManager, Teams teams)
    {
        this.memoryInstace = new Memories(screenManager, teams);
    }

    public void execute()
    {
        memoryInstace.openMemories();
    }

    public void click()
    {
        execute();
    }

}
