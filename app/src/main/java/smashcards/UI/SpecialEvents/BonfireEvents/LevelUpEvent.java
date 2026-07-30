package smashcards.UI.SpecialEvents.BonfireEvents;

import smashcards.Event.Bonfire.BonfireActions.LevelUpAuxiliar;
import smashcards.UI.Designer;
import smashcards.UI.LanternScreen;
import smashcards.UI.Animations.AnimationInvoker;
import smashcards.UI.Animations.AnimationEnums.AnimationNames;
import smashcards.UI.Resolution.InitialPosition;
import smashcards.UI.Resolution.ResolutionSize;

import java.util.Vector;

import com.googlecode.lanterna.SGR;
import com.googlecode.lanterna.TerminalPosition;
import com.googlecode.lanterna.TextColor;
import com.googlecode.lanterna.graphics.TextGraphics;

public class LevelUpEvent {
    
     /**
     * Abre a secao de upar o nivel
     * @param lscreen Tela do lanterna
     * @param selectedCoords Vetor das coordenadas selecionadas da forma [row,column]=>[x,y]
     * @param matrix Matriz de vetores relacionados aos status do heroi
     * @param currency Moedas do heroi
     * @param cost Preco para upar de nivel 
     */
    public static void openLevelUpMenu(LanternScreen lscreen, Integer[] selectedCoords, Vector<LevelUpAuxiliar> matrix, int currency, int cost)
    {
        TextGraphics tg = lscreen.getGraphics();
        AnimationInvoker invoker = AnimationInvoker.getAnimationInvoker(lscreen, tg);
        int chosenYCoord = selectedCoords[0];
        AnimationNames animationNames = defineAnimation(matrix.get(chosenYCoord));

        lscreen.clear();
        printCurrency(tg, currency, cost);
        levelUpMenu(tg, matrix,selectedCoords);
        invoker.startAnimation(animationNames);
        lscreen.refresh();
    }

    private static void printCurrency(TextGraphics tg, int currency, int cost)
    {
        String currencyStr = "Moedas: " + Integer.toString(currency);
        String costStr = "Custo: " + Integer.toString(cost);
        int xCurrency = Designer.findCenterPrint(ResolutionSize.LEVEL_UP_BOX.getColumn(),
            currencyStr.length(),1)[0];
        int xCost = Designer.findCenterPrint(ResolutionSize.LEVEL_UP_BOX.getColumn(),
            costStr.length(),1)[0];
        tg.putString(InitialPosition.LEVEL_UP_BOX.getInitX()+ xCurrency, 3, currencyStr);
        tg.putString(InitialPosition.LEVEL_UP_BOX.getInitX()+ xCost, 5, costStr);
    }

    private static AnimationNames defineAnimation(LevelUpAuxiliar value)
    {
        String str = value.getNameStatus();
        if(str.equals("Vida"))
            return AnimationNames.HEART;
        else
            return AnimationNames.SOUL;
    }

    /**
     * Menu printavel da secao de evoluir de nivel
     * @param tg editor grafico
     * @param matrix matriz com os status do heroi
     * @param selectedCoords coordenadas cque o usuario selecionou
     */
    private static void levelUpMenu(TextGraphics tg,
        Vector<LevelUpAuxiliar> matrix, Integer[] selectedCoords)
    {
        int xInitCood = InitialPosition.LEVEL_UP_BOX.getInitX();
        int yInitCoord = InitialPosition.LEVEL_UP_BOX.getInitY();
        int pivot = 0;
        int selectedRow = selectedCoords[0];
        boolean highlight;

        for(LevelUpAuxiliar values : matrix)
        {
            if(matrix.get(selectedRow).getNameStatus().equals(values.getNameStatus()))
                highlight = true;
            else
                highlight = false;
            levelUpBox(tg, xInitCood, yInitCoord + pivot, highlight, values);
            pivot += ResolutionSize.LEVEL_UP_BOX_DISTANCE.getRow();
        }

    }

    /**
     * Caixa a ser mosrada para upar de nivel
     * @param tg editor de textp
     * @param x posicao X inicial no lantern, ditado pelas colunas
     * @param y posicao inicial no lanterm ditado pelas linhas
     * @param highlight booleana para definir se eh para fazer destacar ou nao a caixa
     */
    private static void levelUpBox(TextGraphics tg, int x, int y,boolean highlight, LevelUpAuxiliar value)
    {
        int size_x = ResolutionSize.LEVEL_UP_BOX.getColumn();
        int size_y = ResolutionSize.LEVEL_UP_BOX.getRow();

        int textCenterX = x + Designer.findCenterPrint(size_x,value.getNameStatus().length(),size_y)[0]; //translacao em x
        int textCenterY = y + size_y/2; //A altura eh 1, entao eh so dividir por 2

        if(highlight)
        {
            tg.setForegroundColor(TextColor.Factory.fromString("#000000")); 
            tg.setBackgroundColor(TextColor.Factory.fromString("#FFD700")); 
            tg.enableModifiers(SGR.BOLD);
        }
        else
        {
            tg.setForegroundColor(TextColor.Factory.fromString("#AAAAAA"));
            tg.setBackgroundColor(TextColor.ANSI.DEFAULT);
            tg.disableModifiers(SGR.BOLD);
        }   

        tg.drawLine(new TerminalPosition(x + 1, y), new TerminalPosition(x + size_x - 1, y), '═');
        tg.drawLine(new TerminalPosition(x + 1, y + size_y), new TerminalPosition(x + size_x - 1, y + size_y), '═');
        tg.drawLine(new TerminalPosition(x, y + 1), new TerminalPosition(x, y + size_y - 1), '║');
        tg.drawLine(new TerminalPosition(x + size_x, y + 1), new TerminalPosition(x + size_x, y + size_y - 1), '║');

        tg.setCharacter(x, y, '╔');
        tg.setCharacter(x + size_x, y, '╗');
        tg.setCharacter(x, y + size_y, '╚');
        tg.setCharacter(x + size_x, y + size_y, '╝');

        for (int i = 1; i < size_y; i++) 
            tg.putString(x + 1, y + i, " ".repeat(size_x - 1));

        tg.putString(textCenterX, textCenterY, value.getNameStatus() + "  >");
        tg.putString(textCenterX + 8,textCenterY,Integer.toString(value.getLevel()));
    }

}
