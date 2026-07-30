package smashcards.UI.Animations;

import java.util.HashMap;

import com.googlecode.lanterna.TextColor;
import com.googlecode.lanterna.graphics.TextGraphics;

import smashcards.UI.LanternScreen;


public class BonfireAnim extends Blocks{
    

    private void createBonfire()
    {
        HashMap<Character,TextColor> colour = new HashMap<>();

        colour.put('*', TextColor.Factory.fromString("#FFFFFF"));
        colour.put('.', TextColor.Factory.fromString("#FFFFA0"));
        colour.put('@', TextColor.Factory.fromString("#FFFF00"));
        colour.put('=', TextColor.Factory.fromString("#FFD700"));
        colour.put('%', TextColor.Factory.fromString("#FF8C00"));
        colour.put('+', TextColor.Factory.fromString("#FF4500"));
        colour.put('&', TextColor.Factory.fromString("#E23300"));
        colour.put('^', TextColor.Factory.fromString("#B22222"));
        colour.put(':', TextColor.Factory.fromString("#8B0000"));
        colour.put('~', TextColor.Factory.fromString("#660000"));
        colour.put('(', TextColor.Factory.fromString("#440000"));
        colour.put(')', TextColor.Factory.fromString("#440000"));
        colour.put('{', TextColor.Factory.fromString("#330000"));
        colour.put('}', TextColor.Factory.fromString("#330000"));
        colour.put('/', TextColor.Factory.fromString("#280000"));
        colour.put('\\', TextColor.Factory.fromString("#280000"));
        colour.put('#', TextColor.Factory.fromString("#5C4033"));
        colour.put('X', TextColor.Factory.fromString("#2B1B17"));
        
        colour.put('X', TextColor.ANSI.DEFAULT);
        
        this.paletteColour = colour;
    }

    public BonfireAnim(LanternScreen lScreen, TextGraphics tg)
    {
        createBonfire();
        this.initialXCoord = AnimationSize.BONFIRE.getXLength(); //Comprimento da fogueira
        this.initialYCoord = AnimationSize.BONFIRE.getYLength(); //Altura da base da fogueira
        this.centerX = AnimationSize.BONFIRE.getXInitCood();
        this.lScreen = lScreen;
        this.tg = tg;
        this.frameIndex = 0;
    }

private String[] f1() { return new String[]{
    "                .                       ",
    "                                        ",
    "               * ",
    "              / \\             .         ",
    "             { ^ }           ~          ",
    "            ( : & : )       / \\         ",
    "           { : + % : }     { ^ }        ",
    "          ( : + @ @ + : ) ( : & : )     ",
    "         { : + @ = = @ + : } : + : )    ",
    "        ( : + @ = = = = @ + % % + : )   ",
    "       { : + @ = = = = = = @ @ @ + : }  ",
    "      ( : + % % % % % % % % % % % + : ) ",
    "     { : & & & & & & & & & & & & & & : }",
    "    ( : ^ ^ ^ ^ ^ ^ ^ ^ ^ ^ ^ ^ ^ ^ ^ : )",
    "     ( /    /     /     \\     \\     \\ ) ",
    "      /    /     /       \\     \\     \\  ",
    "     /    /     /         \\     \\     \\ ",
    "    /    /     /           \\     \\     \\",
    "#######XXXXXXXXXXXXXXXXXXXXXXXXXX#######"
}; }

private String[] f2() { return new String[]{
    "                                        ",
    "                .             * ",
    "               * ~          ",
    "              / \\           / \\         ",
    "             { ^ }         { ^ }        ",
    "            ( : & : )     ( : & : )     ",
    "           { : + % : }   { : + % : }    ",
    "          ( : + @ @ + : ( : + @ @ + : ) ",
    "         { : + @ = = @ + @ @ = = @ + : }",
    "        ( : + @ = = = = = = = = = @ + : )",
    "       { : + % % % % % % % % % % % % + : }",
    "      ( : & & & & & & & & & & & & & & : )",
    "     { : ^ ^ ^ ^ ^ ^ ^ ^ ^ ^ ^ ^ ^ ^ ^ : }",
    "    ( : ~ ~ ~ ~ ~ ~ ~ ~ ~ ~ ~ ~ ~ ~ ~ : )",
    "     ( /    /     /     \\     \\     \\ ) ",
    "      /    /     /       \\     \\     \\  ",
    "     /    /     /         \\     \\     \\ ",
    "    /    /     /           \\     \\     \\",
    "#######XXXXXXXXXXXXXXXXXXXXXXXXXX#######"
}; }

private String[] f3() { return new String[]{
    "          .                             ",
    "         ~                .             ",
    "        / \\              * ",
    "       { ^ }            / \\             ",
    "      ( : & : )        { ^ }            ",
    "     { : + % : }      ( : & : )         ",
    "    ( : + @ @ + : )  { : + % : }        ",
    "   { : + @ = = @ + : ( : + @ @ + : )    ",
    "  ( : + @ = = = = @ + @ @ = = @ + : )   ",
    " { : + @ = = = = = = = = = = = @ + : }  ",
    "( : + % % % % % % % % % % % % % % + : ) ",
    "{ : & & & & & & & & & & & & & & & & : } ",
    "( : ^ ^ ^ ^ ^ ^ ^ ^ ^ ^ ^ ^ ^ ^ ^ ^ : ) ",
    " { : ~ ~ ~ ~ ~ ~ ~ ~ ~ ~ ~ ~ ~ ~ ~ : }  ",
    "  ( /    /     /     \\     \\     \\ )    ",
    "   /    /     /       \\     \\     \\     ",
    "  /    /     /         \\     \\     \\    ",
    " /    /     /           \\     \\     \\   ",
    "#######XXXXXXXXXXXXXXXXXXXXXXXXXX#######"
}; }

private String[] f4() { return new String[]{
    "                          .             ",
    "          * ~              ",
    "         ~              / \\             ",
    "        / \\            { ^ }            ",
    "       { ^ }          ( : & : )         ",
    "      ( : & : )      { : + % : }        ",
    "     { : + % : }    ( : + @ @ + : )     ",
    "    ( : + @ @ + : ){ : + @ = = @ + : }  ",
    "   { : + @ = = @ + @ @ = = = = @ + : }  ",
    "  ( : + @ = = = = = = = = = = = @ + : ) ",
    " { : + % % % % % % % % % % % % % % + : }",
    "( : & & & & & & & & & & & & & & & & : ) ",
    "( : ^ ^ ^ ^ ^ ^ ^ ^ ^ ^ ^ ^ ^ ^ ^ ^ : ) ",
    " (  ~ ~ ~ ~ ~ ~ ~ ~ ~ ~ ~ ~ ~ ~ ~ ~  )  ",
    "  ( /    /     /     \\     \\     \\ )    ",
    "   /    /     /       \\     \\     \\     ",
    "  /    /     /         \\     \\     \\    ",
    " /    /     /           \\     \\     \\   ",
    "#######XXXXXXXXXXXXXXXXXXXXXXXXXX#######"
}; }

private String[] f5() { return new String[]{
    "                                        ",
    "                                .       ",
    "                * ~        ",
    "               ^              / \\       ",
    "              / \\            { ^ }      ",
    "             { ^ }          ( : & : )   ",
    "            ( : & : )      { : + % : }  ",
    "           { : + % : }    ( : + @ @ + : )",
    "          ( : + @ @ + : ){ : + @ = = @ + : }",
    "         { : + @ = = @ + @ @ = = = = @ + : }",
    "        ( : + @ = = = = = = = = = = = @ + : )",
    "       { : + % % % % % % % % % % % % % % + : }",
    "      ( : & & & & & & & & & & & & & & & & : )",
    "     { : ^ ^ ^ ^ ^ ^ ^ ^ ^ ^ ^ ^ ^ ^ ^ ^ : }",
    "      ( /    /     /     \\     \\     \\ ) ",
    "       /    /     /       \\     \\     \\  ",
    "      /    /     /         \\     \\     \\ ",
    "     /    /     /           \\     \\     \\",
    "                                        ",
    "#######XXXXXXXXXXXXXXXXXXXXXXXXXX#######"
}; }

private String[] f6() { return new String[]{
    "                                        ",
    "                                        ",
    "                .               * ",
    "               ~               ^        ",
    "              / \\             / \\       ",
    "             { ^ }           { ^ }      ",
    "            ( : & : )       ( : & : )   ",
    "           { : + % : }     { : + % : }  ",
    "          ( : + @ @ + : ) ( : + @ @ + : )",
    "         { : + @ = = @ + : } : + @ @ + : )",
    "        ( : + @ = = = = @ + % % % % + : )",
    "       { : + % % % % % % % % % % % % % + : }",
    "      ( : & & & & & & & & & & & & & & & : )",
    "     { : ^ ^ ^ ^ ^ ^ ^ ^ ^ ^ ^ ^ ^ ^ ^ ^ : }",
    "      ( /    /     /     \\     \\     \\ ) ",
    "       /    /     /       \\     \\     \\  ",
    "      /    /     /         \\     \\     \\ ",
    "     /    /     /           \\     \\     \\",
    "                                        ",
    "#######XXXXXXXXXXXXXXXXXXXXXXXXXX#######"
}; }

private String[] f7() { return new String[]{
    "                                        ",
    "                                        ",
    "                          .             ",
    "                * ~              ",
    "               ^        / \\             ",
    "              / \\      { ^ }            ",
    "             { ^ }    ( : & : )         ",
    "            ( : & : ) { : + % : }       ",
    "           { : + % : } : + @ @ + : )    ",
    "          ( : + @ @ + : ) : + @ @ + : ) ",
    "         { : + @ = = @ + % % % % + : )  ",
    "        ( : + @ = = = = % % % % % + : ) ",
    "       { : + % % % % % % % % % % % % + : }",
    "      ( : & & & & & & & & & & & & & & : )",
    "     { : ^ ^ ^ ^ ^ ^ ^ ^ ^ ^ ^ ^ ^ ^ ^ : }",
    "      ( /    /     /     \\     \\     \\ ) ",
    "       /    /     /       \\     \\     \\  ",
    "      /    /     /         \\     \\     \\ ",
    "     /    /     /           \\     \\     \\",
    "#######XXXXXXXXXXXXXXXXXXXXXXXXXX#######"
}; }

private String[] f8() { return new String[]{
    "                .                       ",
    "               ~                        ",
    "              / \\                       ",
    "             { ^ }             * ",
    "            ( : & : )         ^         ",
    "           { : + % : }       / \\        ",
    "          ( : + @ @ + : )   { ^ }       ",
    "         { : + @ = = @ + : ( : & : )    ",
    "        ( : + @ = = = = @ + : + % : }   ",
    "       { : + @ = = = = = = @ @ @ + : }  ",
    "      ( : + % % % % % % % % % % % + : ) ",
    "     { : & & & & & & & & & & & & & & : }",
    "    ( : ^ ^ ^ ^ ^ ^ ^ ^ ^ ^ ^ ^ ^ ^ ^ : )",
    "    { : ~ ~ ~ ~ ~ ~ ~ ~ ~ ~ ~ ~ ~ ~ ~ : }",
    "     ( /    /     /     \\     \\     \\ ) ",
    "      /    /     /       \\     \\     \\  ",
    "     /    /     /         \\     \\     \\ ",
    "    /    /     /           \\     \\     \\",
    "                                        ",
    "#######XXXXXXXXXXXXXXXXXXXXXXXXXX#######"
}; }

private String[] f9() { return new String[]{
    "                 .                      ",
    "                * ",
    "               ~                        ",
    "              / \\             .         ",
    "             { ^ }           ~          ",
    "            ( : & : )       / \\         ",
    "           { : + % : }     { ^ }        ",
    "          ( : + @ @ + : ) ( : & : )     ",
    "         { : + @ = = @ + : } : + : )    ",
    "        ( : + @ = = = = @ + % % + : )   ",
    "       { : + @ = = = = = = @ @ @ + : }  ",
    "      ( : + % % % % % % % % % % % + : ) ",
    "     { : & & & & & & & & & & & & & & : }",
    "    ( : ^ ^ ^ ^ ^ ^ ^ ^ ^ ^ ^ ^ ^ ^ ^ : )",
    "     ( /    /     /     \\     \\     \\ ) ",
    "      /    /     /       \\     \\     \\  ",
    "     /    /     /         \\     \\     \\ ",
    "    /    /     /           \\     \\     \\",
    "#######XXXXXXXXXXXXXXXXXXXXXXXXXX#######"
}; }

private String[] f10() { return new String[]{
    "                                        ",
    "                  .                     ",
    "                 * ~                    ",
    "                / \\            * ",
    "               { ^ }          ^         ",
    "              ( : & : )      / \\        ",
    "             { : + % : }    { ^ }       ",
    "            ( : + @ @ + : )( : & : )    ",
    "           { : + @ = = @ + : + % : }    ",
    "          ( : + @ = = = = @ @ @ + : )   ",
    "         { : + % % % % % % % % % % + : }",
    "        ( : & & & & & & & & & & & & : ) ",
    "       { : ^ ^ ^ ^ ^ ^ ^ ^ ^ ^ ^ ^ ^ : }",
    "      ( : ~ ~ ~ ~ ~ ~ ~ ~ ~ ~ ~ ~ ~ ~ : )",
    "     ( /    /     /     \\     \\     \\ ) ",
    "      /    /     /       \\     \\     \\  ",
    "     /    /     /         \\     \\     \\ ",
    "    /    /     /           \\     \\     \\",
    "#######XXXXXXXXXXXXXXXXXXXXXXXXXX#######"
}; }

private String[] f11() { return new String[]{
    "                                        ",
    "                                        ",
    "                          .             ",
    "                * ~              ",
    "               ^        / \\             ",
    "              / \\      { ^ }            ",
    "             { ^ }    ( : & : )         ",
    "            ( : & : ) { : + % : }       ",
    "           { : + % : } : + @ @ + : )    ",
    "          ( : + @ @ + : ) : + @ @ + : ) ",
    "         { : + @ = = @ + % % % % + : )  ",
    "        ( : + @ = = = = % % % % % + : ) ",
    "       { : + % % % % % % % % % % % % + : }",
    "      ( : & & & & & & & & & & & & & & : )",
    "     { : ^ ^ ^ ^ ^ ^ ^ ^ ^ ^ ^ ^ ^ ^ ^ : }",
    "      ( /    /     /     \\     \\     \\ ) ",
    "       /    /     /       \\     \\     \\  ",
    "      /    /     /         \\     \\     \\ ",
    "     /    /     /           \\     \\     \\",
    "#######XXXXXXXXXXXXXXXXXXXXXXXXXX#######"
}; }

private String[] f12() { return new String[]{
    "                .                       ",
    "                                        ",
    "               * ",
    "              / \\                       ",
    "             { ^ }             .        ",
    "            ( : & : )         ~         ",
    "           { : + % : }       / \\        ",
    "          ( : + @ @ + : )   { ^ }       ",
    "         { : + @ = = @ + : ( : & : )    ",
    "        ( : + @ = = = = @ + : + % : }   ",
    "       { : + @ = = = = = = @ @ @ + : }  ",
    "      ( : + % % % % % % % % % % % + : ) ",
    "     { : & & & & & & & & & & & & & & : }",
    "    ( : ^ ^ ^ ^ ^ ^ ^ ^ ^ ^ ^ ^ ^ ^ ^ : )",
    "     ( /    /     /     \\     \\     \\ ) ",
    "      /    /     /       \\     \\     \\  ",
    "     /    /     /         \\     \\     \\ ",
    "    /    /     /           \\     \\     \\",
    "#######XXXXXXXXXXXXXXXXXXXXXXXXXX#######"
}; }


    protected String [][] getFrames()
    {
        String [][] allFrames = new String[22][]; //sao 22 frames
        String [][] stage = {f1(),f2(),f3(),f4(),f5(),
            f6(),f7(),f8(),f9(),f10(),f11(),f12()};

        for(int i = 0; i < stage.length; i++)
            allFrames[i] = stage[i];
        int temp = 12;
        for(int i = stage.length - 2; i > 0; i--)
        {
            allFrames[temp] = stage[i];
            temp++;
        }
        return allFrames;
    }

}

