package smashcards.UI.Animations;

import java.util.HashMap;

import com.googlecode.lanterna.TextColor;
import com.googlecode.lanterna.graphics.TextGraphics;
import smashcards.UI.LanternScreen;

/**
 * Classe estritamente decorativa. Usada para determinar os blocos em que vao apareecer
 * os eventos
 */
public abstract class Blocks implements Animation{

    protected HashMap<Character,TextColor> paletteColour;
    protected LanternScreen lScreen;
    protected TextGraphics tg;
    protected int initialXCoord;
    protected int initialYCoord;
    protected int centerX;
    protected int frameIndex; //Preciso dele pra poder salvar o frame
    protected long lastCheck = System.currentTimeMillis();

    protected void makePrintable(String[] frame)
    {   
        for(int j = 0; j < frame.length; j++)
        {
            String s = frame[j];
            int coordY = initialYCoord + j;
            int coordX = centerX - initialXCoord/2;
            for(int i = 0; i < s.length(); i++)
            {
                char c = s.charAt(i);
                TextColor charColor = paletteColour.getOrDefault(c, TextColor.ANSI.DEFAULT);
                tg.setForegroundColor(charColor);
                tg.putString(coordX + i, coordY - frame.length, String.valueOf(c));
            }
        }
    }

    protected abstract String[][] getFrames();

    public void animation()
    {
        String[][] allFrames = getFrames();
        String[] frame = allFrames[frameIndex];
        makePrintable(frame);

        if(waitedEnough())
            frameIndex = (frameIndex + 1) % allFrames.length;
    }

    private boolean waitedEnough()
    {
        long SLEEP = 200;
        long currentTime = System.currentTimeMillis();
        if(currentTime - lastCheck > SLEEP)
        {
            lastCheck = currentTime;
            return true;
        }
        return false;
    }

}
