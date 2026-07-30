package smashcards.Event.Bonfire.BonfireActions;

import java.util.Vector;

import smashcards.Dealer;
import smashcards.MatrixTraversal;
import smashcards.Teams;
import smashcards.Cards.Card;
import smashcards.Command.CommandInvoker;
import smashcards.Entities.Hero;
import smashcards.Event.Event;
import smashcards.UI.ScreenManager;;


public class Market extends Event{

    private Hero hero;
    private MatrixTraversal matrixTraversal;
    private int currency;

    private Vector<Vector<MarketCard>> marketCards;

    private static Market market;
    
    public Market(ScreenManager screenManager, Teams team)
    {
        super(screenManager);

        this.hero = team.getHeroes().get(0);
        this.matrixTraversal = MatrixTraversal.getMatrixTraversal();

        marketCards = new Vector<>();

        refreshCards();
    }

    public static Market getMarket(ScreenManager screenManager, Teams team){

        if(market == null){
            market = new Market(screenManager, team);
        }

        return market;

    }

    public boolean hasCards(){
        if(!marketCards.get(0).isEmpty())
        {
            return true;
        }

        return false;
    }

    public void refreshCards(){

        marketCards.clear();

        Vector<Card> avaibleCards = Dealer.generateRandomCards(4);

        Vector<MarketCard> cards = new Vector<>();

        for(Card card : avaibleCards){
            cards.add(new MarketCard(card, hero, cards));
            System.out.println(avaibleCards.size());
        }

        marketCards.add(cards);
    }

    public void showMarket()
    {

        matrixTraversal.setMatrix(marketCards, 4, 1);
        matrixTraversal.matrixRefresh(0, 0);

        CommandInvoker commandInvoker = CommandInvoker.getCommandInvoker();

        while(true)
        {
            refresh();
            screenManager.openMarketMenu(matrixTraversal.selectedValueCoord(), this.currency, marketCards);

            String str = screenManager.getInputScreen().keyTransform();

            if(str.equals("ESC")){
                break;
            }

            if(marketCards.get(0).size() == 0){
                screenManager.wait(50);
                continue;
            }

            commandInvoker.selectCommand(str);

            screenManager.wait(100);
        }
    }

    /**
     * Atualiza as moedas disponiveis na tela
     * E o valor para evoluir
     */
    private void refresh()
    {
        currency = hero.getCurrency();
    }
}
