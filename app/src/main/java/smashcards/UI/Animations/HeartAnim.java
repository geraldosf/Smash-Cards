package smashcards.UI.Animations;

import com.googlecode.lanterna.TextColor;
import com.googlecode.lanterna.graphics.TextGraphics;

import smashcards.UI.LanternScreen;
import java.util.HashMap;


public class HeartAnim extends Blocks{
    
    private void createHeart()
    {
        HashMap<Character,TextColor> colour = new HashMap<>();
        colour.put('@', TextColor.Factory.fromString("#FF1111")); // Vermelho Principal
        colour.put('%', TextColor.Factory.fromString("#CC0000")); // Vermelho Médio
        colour.put('#', TextColor.Factory.fromString("#880000")); // Sombra/Borda
        colour.put('*', TextColor.Factory.fromString("#FF8888")); // Brilho/Reflexo
        colour.put('.', TextColor.Factory.fromString("#FFFFFF")); // Pontos de Luz Máxima
        colour.put(' ', TextColor.Factory.fromString("#000000")); // Fundo Transparente/Vazio


        this.paletteColour = colour;
    }

    public HeartAnim(LanternScreen lScreen, TextGraphics tg)
    {
        this.initialXCoord = 40;
        this.initialYCoord = 30;
        this.centerX = AnimationSize.HEART.getXInitCood();
        this.lScreen = lScreen;
        this.tg = tg;
        this.frameIndex = 0;
        createHeart();

    }

private String[] heartFrame1() { return new String[]{
    "                                        ",
    "                                        ",
    "                                        ",
    "                                        ",
    "           ++++          ++++           ",
    "         ++%%%%++      ++%%%%++         ",
    "        +%%%@@%%%+    +%%%@@%%%+        ",
    "        +%%@@@@@@%++++%@@@@@@%%+        ",
    "        +%%@@@@@@@@@@@@@@@@@@%%+        ",
    "         +%%@@@@@@@@@@@@@@@@%%+         ",
    "          +%%@@@@@@@@@@@@@@%%+          ",
    "           +%%@@@@@@@@@@@@%%+           ",
    "             +%%@@@@@@@@%%+             ",
    "               +%%@@@@%%+               ",
    "                 +%%%%+                 ",
    "                   ++                   ",
    "                                        ",
    "                                        "
}; }

private String[] heartFrame2() { return new String[]{
    "                                        ",
    "                                        ",
    "                                        ",
    "          +++++          +++++          ",
    "        ++%%%%%++      ++%%%%%++        ",
    "       +%%%%@@%%%+    +%%%@@%%%%+       ",
    "      +%%%%@@@@@@%++++%@@@@@@%%%%+      ",
    "      +%%%@@@@@@@@@@@@@@@@@@@@%%%+      ",
    "      +%%%@@@@@@@@@@@@@@@@@@@@%%%+      ",
    "       +%%%@@@@@@@@@@@@@@@@@@%%%+       ",
    "        +%%%@@@@@@@@@@@@@@@@%%%+        ",
    "          +%%%@@@@@@@@@@@@%%%+          ",
    "            +%%%@@@@@@@@%%%+            ",
    "              +%%%@@@@%%%+              ",
    "                +%%%%%%+                ",
    "                  ++++                  ",
    "                                        ",
    "                                        "
}; }

private String[] heartFrame3() { return new String[]{
    "                                        ",
    "                                        ",
    "         ++++++          ++++++         ",
    "       ++%%%%%%++      ++%%%%%%++       ",
    "      +%%%%%@@%%%+    +%%%@@%%%%%+      ",
    "     +%%%%%@@@@@@%++++%@@@@@@%%%%%+     ",
    "     +%%%%@@@@@@@@@@@@@@@@@@@@%%%%+     ",
    "     +%%%%@@@@@@@@@@@@@@@@@@@@%%%%+     ",
    "     +%%%%@@@@@@@@@@@@@@@@@@@@%%%%+     ",
    "      +%%%%@@@@@@@@@@@@@@@@@@%%%%+      ",
    "       +%%%%@@@@@@@@@@@@@@@@%%%%+       ",
    "         +%%%%@@@@@@@@@@@@%%%%+         ",
    "           +%%%%@@@@@@@@%%%%+           ",
    "             +%%%%@@@@%%%%+             ",
    "               +%%%%%%%%+               ",
    "                 ++++++                 ",
    "                                        ",
    "                                        "
}; }

    protected String [][] getFrames()
    {
        String [][] allFrames = new String[4][]; //sao 4 frames
        String [][] stage = {heartFrame1(),heartFrame2(),heartFrame3()};

        for(int i = 0; i < stage.length; i++)
            allFrames[i] = stage[i];
        int temp = 3;
        for(int i = stage.length - 2; i > 0; i--)
        {
            allFrames[temp] = stage[i];
            temp++;
        }
        return allFrames;
    }

}
