package smashcards.Event;

import smashcards.UI.ScreenManager;
import smashcards.Teams;

public abstract class Event {
    
    protected  ScreenManager screenManager;
    protected  Teams team;

    public Event(ScreenManager setScreenManager)
    {
        screenManager = setScreenManager;
    }
}
