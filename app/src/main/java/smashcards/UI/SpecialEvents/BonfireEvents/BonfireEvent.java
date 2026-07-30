package smashcards.UI.SpecialEvents.BonfireEvents;

import com.googlecode.lanterna.graphics.TextGraphics;

import smashcards.UI.Designer;
import smashcards.UI.LanternScreen;
import smashcards.UI.Resolution.InitialPosition;
import smashcards.UI.Resolution.ResolutionSize;
import smashcards.UI.Animations.AnimationInvoker;
import smashcards.UI.Animations.AnimationEnums.AnimationNames;

public final class BonfireEvent {
    

    /**
     * Desenha o menu da bonfire todo
     * @param lScreen menu no lanterna
     * @param selectedCoord Coordenada escolhida. Eh da forma (linha,coluna) => (y,x)
     */
    public static void bonfireBox(LanternScreen lScreen, Integer[] selectedCoord)
    {
        int distance = ResolutionSize.BONFIRE_BOX_DISTANCE.getColumn();
        TextGraphics tg = lScreen.getGraphics();
        int xLength = InitialPosition.BONFIRE_BOX.getInitX();
        int yLength = InitialPosition.BONFIRE_BOX.getInitY();
        boolean highlight;

        lScreen.clear();
        AnimationInvoker invoker = AnimationInvoker
                    .getAnimationInvoker(lScreen, tg);
        invoker.startAnimation(AnimationNames.BONFIRE);

        for(int i = 0; i < 3; i++) //sao so 3 eventos
        {
            int xCoord = (i+1)*(distance) + xLength*(i);
            if(selectedCoord[1] == i)
                highlight =true;
            else
                highlight = false;
            Designer.drawBox(tg, xCoord, yLength, xLength, yLength,highlight);
            drawMessage(tg,i,xCoord,yLength,xLength,yLength);
        }
        lScreen.refresh();
    }

    private static void drawMessage(TextGraphics tg,int index, 
        int xCoord, int yCoord, int sizeX, int sizeY)
    {
        String name = optionNames(index);
        Integer[] position = Designer.findCenterPrint(sizeX, name.length(),sizeY);
        int x = xCoord + position[0];
        int y = yCoord + position[1];
        tg.putString(x,y,name);
    }

    /**
     * Metodo que trata do que vai aparecer em cada caixa do menu fogueira
     * @param index Indice que estou percorrendo. Na fogueira vai de 0-2, pois sao 3 opcoes
     *
     */
    private static String optionNames(int index)
    {
        String name;
        switch (index) {
            case 0:
                name = "Evoluir";
                break;
            case 1:
                name = "Mercado";
                break;
            case 2:
                name = "Memorias";
                break;
            default:
                name = "teste";
                break;
        }
        return name;
    }
}
