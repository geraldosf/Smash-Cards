package smashcards.UI;

import com.googlecode.lanterna.graphics.TextGraphics;

import com.googlecode.lanterna.Symbols;
import com.googlecode.lanterna.TerminalPosition;
import com.googlecode.lanterna.TerminalSize;
import com.googlecode.lanterna.TextColor;
import com.googlecode.lanterna.TextColor.ANSI;

/**
 * Classe helper que auxilia no desenho de figuras na tela.
 */
public final class Designer {

    /**
     * Designer deve ser usada staticamente.
     */
    private Designer(){}

    /**
     * Constante do tamanho x padrão da carta.
     */
    public static final int CARD_WIDHT = 11;

    /**
     * Constante do tamanho y padrão da carta.
     */
    public static final int CARD_HEIGHT = 7;

    /**
     * Desenha uma caixa estilizada nos parâmetros dados.
     * @param tg Controlador de texto da tela.
     * @param x Posição x inicial da caixa.
     * @param y Posição y inicial da caixa.
     * @param size_x Tamanho x para a direita da caixa.
     * @param size_y Tamanho y para baixo da caixa.
     */
    public static void drawBox(TextGraphics tg, int x, int y, int size_x, int size_y,boolean highlight){

        if(highlight)
            tg.setForegroundColor(TextColor.ANSI.BLUE);
        else
            tg.setForegroundColor(TextColor.ANSI.DEFAULT);

        tg.drawLine(new TerminalPosition(x, y), new TerminalPosition(x + size_x, y), '─');
        tg.drawLine(new TerminalPosition(x, y + size_y), new TerminalPosition(x + size_x, y + size_y), '─');
        tg.drawLine(new TerminalPosition(x, y), new TerminalPosition(x, y + size_y), '│');
        tg.drawLine(new TerminalPosition(x + size_x, y), new TerminalPosition(x + size_x, y + size_y), '│');

        tg.putString(new TerminalPosition(x, y), "┌");
        tg.putString(new TerminalPosition(x + size_x, y), "┐");
        tg.putString(new TerminalPosition(x, y + size_y), "└");
        tg.putString(new TerminalPosition(x + size_x, y + size_y), "┘");
    }

    /**
     * Limpa todos os carácteres da caixa imaginária com o parâmetros dados.
     * @param tg Controlador de texto da tela.
     * @param x Posição x inicial da caixa.
     * @param y Posição y inicial da caixa.
     * @param size_x Tamanho x para a direita da caixa.
     * @param size_y Tamanho y para baixo da caixa.
     */
    public static void clearBox(TextGraphics tg, int x, int y, int size_x, int size_y){
        tg.fillRectangle(new TerminalPosition(x, y), new TerminalSize(size_x, size_y), ' ');
    }

    /**
     * Desenha uma barra de vida com os parâmetros dados.
     * @param tg Controlador de texto da tela.
     * @param HP vida atual.
     * @param Max_HP Vida máxima.
     * @param x Posição x inicial da barra de mana.
     * @param y Posição y inicial da barra de mana.
     */
    public static void drawHealthBar(TextGraphics tg, int HP, int Max_HP, int x, int y){

        String healthMonomer = "■";
        String healthBar;
        String healthLessMonomer = "□";
        String healthLessBar;

        double healthRatio = (double) HP / Max_HP;
        int monomerRepetition = (int) (20 * healthRatio);

        healthLessBar = healthLessMonomer.repeat(20 - monomerRepetition); 
        healthBar = healthMonomer.repeat(monomerRepetition);
        
        tg.putString(x, y, "[");
        tg.setForegroundColor(ANSI.GREEN);
        tg.putString(x + 1, y, healthBar);
        tg.setForegroundColor(ANSI.RED);
        tg.putString(x + healthBar.length() + 1, y, healthLessBar);
        tg.setForegroundColor(ANSI.WHITE);
        tg.putString(x + 21, y, "] " + HP + " / " + Max_HP);
    }

    /**
     * Desenha uma barra de mana com os parâmetros dados.
     * @param tg Controlador de texto da tela.
     * @param MP Mana atual.
     * @param Max_MP Mana máxima.
     * @param x Posição x inicial da barra de mana.
     * @param y Posição y inicial da barra de mana.
     */
    public static void drawManaBar(TextGraphics tg, int MP, int Max_MP, int x, int y){
        String manaMonomer = String.valueOf(Symbols.DIAMOND);
        String manaBar;

        double manaRatio = (double) MP / Max_MP;
        int monomerRepetition = (int) (20 * manaRatio);

        manaBar = manaMonomer.repeat(monomerRepetition);

        tg.putString(x, y, "[");
        tg.setForegroundColor(ANSI.BLUE_BRIGHT);
        tg.putString(x + 1, y, manaBar);
        tg.setForegroundColor(ANSI.WHITE);
        tg.putString(x + 21, y, "] " + MP + " / " + Max_MP);
    }

    /**
     * Desenha uma barra de escudo com os parâmetros dados.
     * @param tg Controlador de texto da tela.
     * @param SP Shield atual.
     * @param x Posição x inicial da barra de escudo.
     * @param y Posição y inicial da barra de escudo.
     */
    public static void drawShieldBar(TextGraphics tg, int SP, int x, int y){
        String shieldMonomer = String.valueOf(Symbols.WHITE_CIRCLE);
        String shieldBar;

        int shieldCount = SP / 10;
        shieldBar = shieldMonomer.repeat(shieldCount);

        tg.putString(x, y, "[");
        tg.setForegroundColor(ANSI.YELLOW_BRIGHT);
        tg.putString(x + 1, y, shieldBar);
        tg.setForegroundColor(ANSI.WHITE);
        tg.putString(x + 21, y, "] " + SP);
    }

    /**
     * Desenha uma carta placeholder com as medidas padrões de uma carta.
     * @param tg Controlador de texto da tela.
     * @param x Posição x inicial da carta.
     * @param y Posição y inicial da carta.
     */
    public static void drawPlaceholderCard(TextGraphics tg, int x, int y){

        tg.putString(x, y, "┌─────────┐");
        tg.putString(x, y + 1, "|         |");
        tg.putString(x, y + 2, "|         |");
        tg.putString(x, y + 3, "|   X     |");
        tg.putString(x, y + 4, "|         |");
        tg.putString(x, y + 5, "|         |");
        tg.putString(x, y + 6, "└─────────┘");

        tg.setForegroundColor(ANSI.WHITE);
    }

    /**
     * Desenha uma carta com o desenho de uma espada.
     * @param tg Controlador de texto da tela.
     * @param x Posição x inicial da carta.
     * @param y Posição y inicial da carta.
     */
    public static void drawSwordCard(TextGraphics tg, int x, int y){
        tg.putString(x, y, "┌─────────┐");
        tg.putString(x, y + 1, "|    /|   |");
        tg.putString(x, y + 2, "|   | |   |");
        tg.putString(x, y + 3, "|  _| |_  |");
        tg.putString(x, y + 4, "| |_____| |");
        tg.putString(x, y + 5, "|   |_|   |");
        tg.putString(x, y + 6, "└─────────┘");
    }

    /**
     * Desenha uma carta com o desenho de um raio.
     * @param tg Controlador de texto da tela.
     * @param x Posição x inicial da carta.
     * @param y Posição y inicial da carta.
     */
    public static void drawThunderCard(TextGraphics tg, int x, int y){
        tg.putString(x, y, "┌─────────┐");
        tg.putString(x, y + 1, "|    |    |");
        tg.putString(x, y + 2, "|   /|    |");
        tg.putString(x, y + 3, "|  / |\\   |");
        tg.putString(x, y + 4, "| |  |  \\ |");
        tg.putString(x, y + 5, "|   /\\   ||");
        tg.putString(x, y + 6, "└─────────┘");
    }

    /**
     * Desenha uma carta com o desenho de um vento.
     * @param tg Controlador de texto da tela.
     * @param x Posição x inicial da carta.
     * @param y Posição y inicial da carta.
     */
    public static void drawWindCard(TextGraphics tg, int x, int y){
        tg.putString(x, y, "┌─────────┐");
        tg.putString(x, y + 1, "|         |");
        tg.putString(x, y + 2, "| = = = = |");
        tg.putString(x, y + 3, "|  = = =  |");
        tg.putString(x, y + 4, "| = = = = |");
        tg.putString(x, y + 5, "|         |");
        tg.putString(x, y + 6, "└─────────┘");
    }

    /**
     * Desenha uma carta com o desenho de uma chama.
     * @param tg Controlador de texto da tela.
     * @param x Posição x inicial da carta.
     * @param y Posição y inicial da carta.
     */
    public static void drawFlameCard(TextGraphics tg, int x, int y){
        tg.putString(x, y, "┌─────────┐");
        tg.putString(x, y + 1, "|         |");
        tg.putString(x, y + 2, "|    (    |");
        tg.putString(x, y + 3, "|   ) )   |");
        tg.putString(x, y + 4, "|  ( (    |");
        tg.putString(x, y + 5, "| ------- |");
        tg.putString(x, y + 6, "└─────────┘");
    }

    /**
     * Desenha uma carta com o desenho de uma pedra.
     * @param tg Controlador de texto da tela.
     * @param x Posição x inicial da carta.
     * @param y Posição y inicial da carta.
     */
    public static void drawEarthCard(TextGraphics tg, int x, int y){
        tg.putString(x, y, "┌─────────┐");
        tg.putString(x, y + 1, "|         |");
        tg.putString(x, y + 2, "|  .---.  |");
        tg.putString(x, y + 3, "|  ( @ )  |");
        tg.putString(x, y + 4, "|  '---'  |");
        tg.putString(x, y + 5, "|         |");
        tg.putString(x, y + 6, "└─────────┘");
    }

    /**
     * Desenha uma carta com o desenho de um frasco.
     * @param tg Controlador de texto da tela.
     * @param x Posição x inicial da carta.
     * @param y Posição y inicial da carta.
     */
    public static void drawPoisonCard(TextGraphics tg, int x, int y){
        tg.putString(x, y, "┌─────────┐");
        tg.putString(x, y + 1, "|   __    |");
        tg.putString(x, y + 2, "|  _| |_  |");
        tg.putString(x, y + 3, "| |     | |");
        tg.putString(x, y + 4, "| |     | |");
        tg.putString(x, y + 5, "| \\____/  |");
        tg.putString(x, y + 6, "└─────────┘");
    }

    /**
     * Desenha uma carta com o desenho de um escudo.
     * @param tg Controlador de texto da tela.
     * @param x Posição x inicial da carta.
     * @param y Posição y inicial da carta.
     */
    public static void drawShieldCard(TextGraphics tg, int x, int y){
        tg.putString(x, y, "┌─────────┐");
        tg.putString(x, y + 1, "|  ______ |");
        tg.putString(x, y + 2, "| |     | |");
        tg.putString(x, y + 3, "| |     | |");
        tg.putString(x, y + 4, "| |     | |");
        tg.putString(x, y + 5, "| \\____/  |");
        tg.putString(x, y + 6, "└─────────┘");
    }

    /**
     * Desenha uma entidade com o visual de cavaleiro.
     * @param tg Controlador de texto da tela.
     * @param x Posição x inicial da carta.
     * @param y Posição y inicial da carta.
     */
    public static void drawKnight(TextGraphics tg, int x, int y){
        tg.putString(x, y - 11, "  /\\   _____ ");
        tg.putString(x, y - 10, " /  \\ /_   _\\");
        tg.putString(x, y - 9, " |  | /  /\\ \\ ");
        tg.putString(x, y - 8, " |__| |0||0|| ");
        tg.putString(x, y - 7, "  ||__|:::::|____");
        tg.putString(x, y - 6, "   \\__      __ __\\_");
        tg.putString(x, y - 5, "      |     | \\    |");
        tg.putString(x, y - 4, "      |_____| |    |");
        tg.putString(x, y - 3, "      |  _  | \\____/  ");
        tg.putString(x, y - 2, "      | | | |     ");
        tg.putString(x, y - 1, "     _| | | |_    ");
        tg.putString(x, y    , "    (___| |___)   ");
    }

    /**
     * Desenha uma entidade com o visual de Wizard.
     * @param tg Controlador de texto da tela.
     * @param x Posição x inicial da carta.
     * @param y Posição y inicial da carta.
     */
    public static void drawWizard(TextGraphics tg, int x, int y){
        tg.setForegroundColor(ANSI.YELLOW);
        tg.putString(x, y - 11, "         __   ");
        tg.putString(x, y - 10, "      __/  \\__");
        tg.putString(x, y - 9, "     <________>");
        tg.setForegroundColor(ANSI.BLUE_BRIGHT);
        tg.putString(x, y - 8, "         0 0 ");
        tg.setForegroundColor(ANSI.WHITE);
        tg.putString(x, y - 8, "       |");
        tg.putString(x + 12, y - 8, "|");
        tg.putString(x, y - 7, "    ___|   _|____");
        tg.putString(x, y - 6, "   /        _____|");
        tg.putString(x, y - 5, " _/__/|     |");
        tg.putString(x, y - 4, "|    ||_____|");
        tg.putString(x, y - 3, "|Book|| | | |");
        tg.putString(x, y - 2, "|____|| | | |");
        tg.putString(x, y - 1, "     _| | | |_");
        tg.putString(x, y, "    (___| |___)");
    }

public static void drawDarkMage(TextGraphics tg, int x, int y){
        tg.setForegroundColor(ANSI.MAGENTA);
        tg.putString(x, y - 11, "       /\\");
        tg.putString(x, y - 10, "    __/  \\__");
        tg.putString(x, y - 9, "   <________>");
        tg.setForegroundColor(ANSI.RED_BRIGHT);
        tg.putString(x, y - 8, "      X X  ");
        tg.setForegroundColor(ANSI.WHITE);
        tg.putString(x, y - 8, "     |");
        tg.putString(x + 11, y - 8, "|");
        tg.putString(x, y - 7, " ____|__   |___");
        tg.putString(x, y - 6, "|_____        \\");
        tg.putString(x, y - 5, "     |     |\\__\\");
        tg.putString(x, y - 4, "     |_____|      ");
        tg.putString(x, y - 3, "     | | | |      ");
        tg.putString(x, y - 2, "     | | | |      ");
        tg.putString(x, y - 1, "    _| | | |_");
        tg.putString(x, y, "   (___| |___)");
    }

/**
     * Desenha uma entidade com o visual de Arqueiro.
     * @param tg Controlador de texto da tela.
     * @param x Posição x inicial da carta.
     * @param y Posição y inicial da carta.
     */
    public static void drawArcher(TextGraphics tg, int x, int y){
        tg.putString(x, y - 11, "          /\\         ");
        tg.putString(x, y - 10, "         /  <\\__  ");
        tg.putString(x, y - 9, "         /_____///   ");
        tg.putString(x, y - 8, "    _(   |X  x |      ");
        tg.putString(x, y - 7, "   ( |___|     |____  ");
        tg.putString(x, y - 6, "<--(_|___|     _____| ");
        tg.putString(x, y - 5, "   (_|   |     |      ");
        tg.putString(x, y - 4, "     (   |__ __|      ");
        tg.putString(x, y - 3, "         |  |  |      ");
        tg.putString(x, y - 2, "         | | | |      ");
        tg.putString(x, y - 1, "        _| | | |_     ");
        tg.putString(x, y    , "       (___| |___)    ");
        tg.setForegroundColor(ANSI.WHITE);
    }

    /**
     * Desenha uma entidade placeholder com as medidas padrões.
     * @param tg Controlador de texto da tela.
     * @param x Posição x inicial da carta.
     * @param y Posição y inicial da carta.
     */
    public static void drawPlaceholderEntity(TextGraphics tg, int x, int y){
        tg.putString(x, y - 11, "----------------");
        tg.putString(x, y - 10, "|              |");
        tg.putString(x, y - 9, "|              |");
        tg.putString(x, y - 8, "|              |");
        tg.putString(x, y - 7, "|              |");
        tg.putString(x, y - 6, "|              |");
        tg.putString(x, y - 5, "|              |");
        tg.putString(x, y - 4, "|              |");
        tg.putString(x, y - 3, "|              |");
        tg.putString(x, y - 2, "|              |");
        tg.putString(x, y - 1, "|              |");
        tg.putString(x, y, "----------------");
    }


    /**
     * Encontra qual a posicao deve imprimir a string para que ela fique centralizada
     * </p> Lembre de transladar depois somando a posicao inical da caixa
     * @return retona um arr de tamanho 2 da forma [x,y]
     */
    public static Integer[] findCenterPrint(int boxLength, int stringLength, int boxHeight)
    {
        return new Integer[]{(boxLength - stringLength)/2,boxHeight/2};
    }

}
