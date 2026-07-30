package smashcards.UI;

import com.googlecode.lanterna.TerminalSize;
import com.googlecode.lanterna.screen.Screen;
import com.googlecode.lanterna.terminal.DefaultTerminalFactory;
import com.googlecode.lanterna.graphics.TextGraphics;
import com.googlecode.lanterna.input.KeyStroke;

/**
 * Classe wrapper para interação com a biblioteca Lanterna.
 */
public class LanternScreen {

    private DefaultTerminalFactory terminalFactory;
    private Screen screen;

    /**
     * Cria uma tela com as dimensões dadas
     */
    LanternScreen(int columns, int rows){
        TerminalSize mySize = new TerminalSize(columns, rows);

        terminalFactory = new DefaultTerminalFactory()
        .setInitialTerminalSize(mySize)
        .setForceAWTOverSwing(false);
    }

    /**
     * Inicializa uma tela
     */
    public void Init(){
        try {
            screen = terminalFactory.createScreen();
            screen.startScreen();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /**
     * Obtem o tamanho x da tela gerada.
     * @return Inteiro representando o tamanho x em caracteres.
     */
    public int getColumns(){
        return screen.getTerminalSize().getColumns();
    }

    /**
     * Obtem o tamanho y da tela gerada.
     * @return Inteiro representando o tamanho y em caracteres.
     */
    public int getRows(){
        return screen.getTerminalSize().getRows();
    }

    /**
     * Obtem o objeto de texto referente a tela
     * @return Controlador de texto da tela.
     */
    public TextGraphics getGraphics(){
        return screen.newTextGraphics();
    }

    /**
     * Obtém um input bloqueado o fluxo do jogo.
     * @return KeyStroke da tecla pressionada.
     */
    public KeyStroke getKey(){

        try {
            KeyStroke keyStroke = screen.readInput();

            return keyStroke;

        } catch(Exception e){
            e.printStackTrace();
        }

        return null;
    }

    /**
     * Obtém um input sem bloquear o fluxo do jogo.
     * @return KeyStroke da tecla pressionada.
     */
    public KeyStroke pollInput(){

        try {
            KeyStroke keyStroke = screen.pollInput();

            return keyStroke;

        } catch(Exception e){
            e.printStackTrace();
        }

        return null; 
    }

    /**
     * Limpa o Back Buffer
     */
    public void clear(){
        screen.clear();
    }

    /**
     * Troca o Back Buffer para o Front Buffer
     */
    public void refresh(){

        try{
            screen.refresh();

        } catch (Exception e){
            e.printStackTrace();
        }
    }
}
