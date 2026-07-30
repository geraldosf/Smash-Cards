package smashcards.Command.CommandReceivers.BonfireCmds;

import smashcards.Command.ClickableCommand;
import smashcards.UI.ScreenManager;
import smashcards.Event.Bonfire.BonfireActions.LevelUp;

import smashcards.Teams;

public class LevelUpCmd implements ClickableCommand{
    
    LevelUp levelUpInstance;

    public LevelUpCmd(ScreenManager screenManager, Teams teams)
    {
        this.levelUpInstance = new LevelUp(screenManager, teams);
    }

    public void execute()
    {
        levelUpInstance.showLevelUP();
    }

    public void click()
    {
        execute();
    }


}
