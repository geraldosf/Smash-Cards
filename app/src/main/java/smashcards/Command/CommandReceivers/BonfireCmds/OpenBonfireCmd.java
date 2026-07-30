package smashcards.Command.CommandReceivers.BonfireCmds;


import smashcards.Command.Command;
import smashcards.Event.Bonfire.*;
import smashcards.UI.ScreenManager;
import smashcards.Teams;

public class OpenBonfireCmd implements Command{
    
    OpenBonfire bonfire;

    public OpenBonfireCmd(ScreenManager screenManager, Teams teams)
    {
        this.bonfire = new OpenBonfire(screenManager, teams);
    }

    public void execute()
    {
        bonfire.openBonfire();
    }

    
}
