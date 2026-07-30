package smashcards.UI.Animations;

import java.util.HashMap;

import com.googlecode.lanterna.TextColor;
import com.googlecode.lanterna.graphics.TextGraphics;

import smashcards.UI.LanternScreen;

public class SoulAnim extends Blocks{
    
    private void createSoul()
    {
        HashMap<Character,TextColor> colour = new HashMap<>();
        colour.put('b', TextColor.Factory.fromString("#0022AA")); // Azul Escuro (Contorno)
        colour.put('C', TextColor.Factory.fromString("#0077FF")); // Azul Vibrante
        colour.put('c', TextColor.Factory.fromString("#00FFFF")); // Ciano (Energia)
        colour.put('W', TextColor.Factory.fromString("#E0FFFF")); // Centro da Alma (Quase Branco)
        colour.put('~', TextColor.Factory.fromString("#000055")); // Rastro da Cauda (Enevado)
        colour.put('.', TextColor.Factory.fromString("#FFFFFF")); // Partículas ao redor
        colour.put(' ', TextColor.Factory.fromString("#000000")); // Fundo Transparente/Vazio


        this.paletteColour = colour;
    }


    public SoulAnim(LanternScreen lScreen, TextGraphics tg)
    {
        this.initialXCoord = 40;
        this.initialYCoord = 30;
        this.centerX = AnimationSize.SOUL.getXInitCood();
        this.lScreen = lScreen;
        this.tg = tg;
        this.frameIndex = 0;
        createSoul();

    }

private String[] manaFrame1() { return new String[]{
    "                              ",
    "              ~~              ",
    "             ~~~~             ",
    "            bCccCb            ",
    "           bCccccCb           ",
    "          bCcWWWWcCb          ",
    "         bCccWWWWccCb         ",
    "         bCCcWWWWcCCb         ",
    "         bCCcWWWWcCCb         ",
    "          bCCccccCCb          ",
    "          bbCCCCCCbb          ",
    "            bbbbbb            ",
    "             .  .             ",
    "                              ",
    "                              "
}; }

private String[] manaFrame2() { return new String[]{
    "            ~                 ",
    "             ~~               ",
    "            b~~~              ",
    "           bCccCb   .         ",
    "          bCccccCb            ",
    "         bCcWWWWcCb           ",
    "        bCccWWWWccCb          ",
    "        bCCcWWWWcCCb          ",
    "        bCCcWWWWcCCb          ",
    "         bCCccccCCb           ",
    "         bbCCCCCCbb           ",
    "           bbbbbb             ",
    "             .                ",
    "                              ",
    "                              "
}; }

private String[] manaFrame3() { return new String[]{
    "                 ~            ",
    "               ~~             ",
    "              ~~~b            ",
    "         .   bCccCb           ",
    "            bCccccCb          ",
    "           bCcWWWWcCb         ",
    "          bCccWWWWccCb        ",
    "          bCCcWWWWcCCb        ",
    "          bCCcWWWWcCCb        ",
    "           bCCccccCCb         ",
    "           bbCCCCCCbb         ",
    "             bbbbbb           ",
    "                .             ",
    "                              ",
    "                              "
}; }

    protected String [][] getFrames()
    {
        String [][] allFrames = new String[4][]; //sao 22 frames
        String [][] stage = {manaFrame1(),manaFrame2(),manaFrame3()};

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
