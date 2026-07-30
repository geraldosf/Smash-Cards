package smashcards.UI.SpecialEvents.BonfireEvents;

import java.util.Vector;

import com.googlecode.lanterna.TextColor;
import com.googlecode.lanterna.TextColor.ANSI;
import com.googlecode.lanterna.graphics.TextGraphics;

import smashcards.Cards.Card;
import smashcards.Event.Bonfire.BonfireActions.MarketCard;
import smashcards.UI.Designer;
import smashcards.UI.LanternScreen;
import smashcards.UI.Animations.AnimationEnums.AnimationNames;
import smashcards.UI.Animations.AnimationInvoker;

public class MarketEvent {

    public static void openMarketMenu(LanternScreen lscreen, Integer[] selectedCoords, int currency, Vector<Vector<MarketCard>> marketCards)
    {
        TextGraphics tg = lscreen.getGraphics();
        AnimationInvoker invoker = AnimationInvoker.getAnimationInvoker(lscreen, tg);
        AnimationNames animationNames = AnimationNames.MARKET;

        int i = 0;

        lscreen.clear();
        invoker.startAnimation(animationNames);

        for(MarketCard mcard : marketCards.get(0)){

            Card card = mcard.getCard();

            if(i == selectedCoords[1]){
                tg.setForegroundColor(ANSI.BLUE);
            }

            card.setPosition(35 + (15 * i), 17);
            card.draw(tg);

            tg.setForegroundColor(ANSI.WHITE);
            tg.putString(35 + (15 * i) + Designer.CARD_WIDHT / 2 - card.getNickName().length() / 2, 16, card.getNickName());

            String price = String.valueOf(card.getPrice());
            tg.putString(35 + (15 * i) + Designer.CARD_WIDHT / 2 - price.length() / 2, 17 + Designer.CARD_HEIGHT, '$' + price); 
            i++;
        }

        if(i == 0){

            tg.setForegroundColor(ANSI.YELLOW_BRIGHT);
            tg.putString(60, 19, "[=========]");
            tg.putString(60, 20, "| S O L D |");
            tg.putString(60, 21, "|         |");
            tg.putString(60, 22, "| O U T ! |");
            tg.putString(60, 23, "[=========]");
            tg.setForegroundColor(ANSI.WHITE);
        }

        tg.setForegroundColor(TextColor.Factory.fromString("#33EE33"));
        tg.putString(92, 10, String.valueOf(currency)); 

        lscreen.refresh();

    }
    
}
