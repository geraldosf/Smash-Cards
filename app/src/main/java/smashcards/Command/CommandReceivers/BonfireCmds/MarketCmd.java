package smashcards.Command.CommandReceivers.BonfireCmds;

import smashcards.Teams;
import smashcards.Command.ClickableCommand;
import smashcards.UI.ScreenManager;
import smashcards.Event.Bonfire.BonfireActions.Market;

public class MarketCmd implements ClickableCommand{
    
    private Market markteInstance;

    public MarketCmd(ScreenManager screenManager, Teams team)
    {
        this.markteInstance = Market.getMarket(screenManager, team);
    }

    public void execute()
    {
        markteInstance.showMarket();
    }

    public void click()
    {
        execute();
    }
}