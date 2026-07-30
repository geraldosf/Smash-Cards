package smashcards.UI.Animations;

import java.util.HashMap;

import com.googlecode.lanterna.TextColor;
import com.googlecode.lanterna.graphics.TextGraphics;

import smashcards.UI.LanternScreen;

public class MarketAnim extends Blocks{

    private int frame = 0;
    
   private void createMarket()
    {
        HashMap<Character,TextColor> colour = new HashMap<>();

        TextColor[] rainbow = {
            TextColor.Factory.fromString("#FF1111"),
            TextColor.Factory.fromString("#FF7700"),
            TextColor.Factory.fromString("#FFCC00"),
            TextColor.Factory.fromString("#33EE33"),
            TextColor.Factory.fromString("#00CC77"),
            TextColor.Factory.fromString("#00EEEE"),
            TextColor.Factory.fromString("#0077FF"),
            TextColor.Factory.fromString("#1111FF"),
            TextColor.Factory.fromString("#7700EE"),
            TextColor.Factory.fromString("#CC00EE"),
            TextColor.Factory.fromString("#FF00AA"),
            TextColor.Factory.fromString("#FF4444")
        };

        String texto = "THEMYSICDALR";

        for (int i = 0; i < texto.length(); i++){
            colour.put(texto.charAt(i), rainbow[(i + frame) % texto.length()]);
        }

        texto = "currency:$";

        for(int i = 0; i < texto.length(); i++){
            colour.put(texto.charAt(i), rainbow[4]);
        }

        frame++;

        this.paletteColour = colour;
    }

    public MarketAnim(LanternScreen lScreen, TextGraphics tg)
    {
        this.initialXCoord = -5;
        this.initialYCoord = 32;
        this.lScreen = lScreen;
        this.tg = tg;
        this.frameIndex = 0;
        createMarket();
    }

private String[] marketFrame1() { 
    return new String[]{
        "                                                                             ____________________                        ",
        "                                                                            | currency: $        |                          ",
        "                                                                             --------------------                         ",
        "                 .===================================================================================.                   ",
        "                //                                                                                   \\\\                ",
        "               //|                   +     T H E   M Y S T I C   D E A L E R     +                   |\\\\               ",
        "              //=======================================================================================\\\\              ",
        "             ||           |                                                                   |           ||             ",
        "             ||    |      |                                                                   |      |    ||             ",
        "             ||   -+-     |                                                                   |     -+-   ||             ",
        "             ||    |      |                                                                   |      |    ||             ",
        "             ||   [|]     |                                                                   |     [|]   ||             ",
        "             ||   (.)     |                                                                   |     (.)   ||             ",
        "             ||    V      |                                                                   |      V    ||             ",
        "             ||           |                                                                   |           ||             ",
        "             ||           |                                                                 * |           ||             ",
        "             ||           |                                                                   |           ||             ",
        "             ||           |             _            .-'-.              _____           _     |           ||             ",
        "             ||           |           _( )_          |:::|             [__O__]        _( )_   |           ||             ",
        "         ====||===========|==========(_____)=========|___|=============[_____]=======(_____)==|===========||====         ",
        "             ||           |                                                                   |           ||             ",
        "            _||_         _|_                                                                 _|_         _||_            ",
        "           |____|       |___|                                                               |___|       |____|           "
    }; 
}

private String[] marketFrame2() { 
    return new String[]{
        "                                                                             ____________________                        ",
        "                                                                            | currency: $        |                          ",
        "                                                                             --------------------                         ",
        "                 .===================================================================================.                 ",
        "                //                                                                                   \\\\                ",
        "               //|                   *     T H E   M Y S T I C   D E A L E R     *                   |\\\\               ",
        "              //=======================================================================================\\\\              ",
        "             ||           |                                                                   |           ||             ",
        "             ||    |      |                                                                   |      |    ||             ",
        "             ||   -+-     |                                                                   |     -+-   ||             ",
        "             ||    |      |                                                                   |      |    ||             ",
        "             ||   [|]     |                                                                   |     [|]   ||             ",
        "             ||   (o)     |                                                                   |     (o)   ||             ",
        "             ||    V      |                                                                   |      V    ||             ",
        "             ||           |                                                                   |           ||             ",
        "             ||           |                                                                   |           ||             ",
        "             ||           |                 .                                                 |           ||             ",
        "             ||           |             _            .-'-.              _____           _     |           ||             ",
        "             ||           |           _( )_          |:::|             [__O__]        _( )_   |           ||             ",
        "         ====||===========|==========(_____)=========|___|=============[_____]=======(_____)==|===========||====         ",
        "             ||           |                                                                   |           ||             ",
        "            _||_         _|_                                                                 _|_         _||_            ",
        "           |____|       |___|                                                               |___|       |____|           "
    }; 
}

private String[] marketFrame3() { 
    return new String[]{
        "                                                                             ____________________                        ",
        "                                                                            | currency: $        |                          ",
        "                                                                             --------------------                         ",
        "                 .===================================================================================.                 ",
        "                //                                                                                   \\\\                ",
        "               //|                   x     T H E   M Y S T I C   D E A L E R     x                   |\\\\               ",
        "              //=======================================================================================\\\\              ",
        "             ||           |                                                                   |           ||             ",
        "             ||    |      |                                                                   |      |    ||             ",
        "             ||   -+-     |                                                                   |     -+-   ||             ",
        "             ||    |      |                                                                   |      |    ||             ",
        "             ||   [|]     |                                                                   |     [|]   ||             ",
        "             ||   (O)     |                                                                   |     (O)   ||             ",
        "             ||    V      |                                                                   |      V    ||             ",
        "             ||           |                                                                   |           ||             ",
        "             ||           |                 o                                                 |           ||             ",
        "             ||           |                                                                 . |           ||             ",
        "             ||           |             _            .-'-.              _____           _     |           ||             ",
        "             ||           |           _( )_          |:::|             [__O__]        _( )_   |           ||             ",
        "         ====||===========|==========(_____)=========|___|=============[_____]=======(_____)==|===========||====         ",
        "             ||           |                                                                   |           ||             ",
        "            _||_         _|_                                                                 _|_         _||_            ",
        "           |____|       |___|                                                               |___|       |____|           "
    }; 
}

private String[] marketFrame4() { 
    return new String[]{
        "                                                                             ____________________                        ",
        "                                                                            | currency: $        |                          ",
        "                                                                             --------------------                         ",
        "                 .===================================================================================.                 ",
        "                //                                                                                   \\\\                ",
        "               //|                   * T H E   M Y S T I C   D E A L E R                           * |\\\\               ",
        "              //=======================================================================================\\\\              ",
        "             ||           |                                                                   |           ||             ",
        "             ||    |      |                                                                   |      |    ||             ",
        "             ||   -+-     |                                                                   |     -+-   ||             ",
        "             ||    |      |                                                                   |      |    ||             ",
        "             ||   [|]     |                                                                   |     [|]   ||             ",
        "             ||   (o)     |                                                                   |     (o)   ||             ",
        "             ||    V      |                                                                   |      V    ||             ",
        "             ||           |                                                                   |           ||             ",
        "             ||           |                 * o                                               |           ||             ",
        "             ||           |                                                                   |           ||             ",
        "             ||           |             _            .-'-.              _____           _     |           ||             ",
        "             ||           |           _( )_          |:::|             [__O__]        _( )_   |           ||             ",
        "         ====||===========|==========(_____)=========|___|=============[_____]=======(_____)==|===========||====         ",
        "             ||           |                                                                   |           ||             ",
        "            _||_         _|_                                                                 _|_         _||_            ",
        "           |____|       |___|                                                               |___|       |____|           "
    }; 
}


    protected String [][] getFrames()
    {
        createMarket();

        String [][] allFrames = new String[5][]; //sao 4 frames
        String [][] stage = {marketFrame1(),marketFrame2(), marketFrame3(), marketFrame4()};

        for(int i = 0; i < stage.length; i++){
            allFrames[i] = stage[i];
        }

        int temp = 3;
        for(int i = stage.length - 2; i > 0; i--)
        {
            allFrames[temp] = stage[i];
            temp++;
        }
        return allFrames;
    }

}
