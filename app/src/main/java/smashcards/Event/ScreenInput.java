package smashcards.Event;

import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.input.KeyType;

import smashcards.UI.LanternScreen;

public class ScreenInput {
    
    private LanternScreen lscreen;

    public ScreenInput(LanternScreen lscreen){
        this.lscreen = lscreen;
    }

    /**
     * Pausa do jogo para obter um input.
     * @return KeyStroke contendo o ultimo input pressionado.
     */
    public KeyStroke getKey(){

        while(lscreen.pollInput() != null){
            continue;
        }

        return lscreen.getKey();
    }

    /**
     * Eh um metodo para lidar com o uso do terminal durante animacoes
     * </p> Um exemplo eh durante o evento de fogueira, pois a animacao deve continuar
     * mesmo que o usuario digite nada
     * @return retona a tecla pressionada, ou um delau, caso seja necessario
     */
    public KeyStroke waitKey()
    {
        try
        {
            return lscreen.pollInput();
        }
        catch(Exception e)
        {   
            return null;
        }
    }

    public String keyTransform()
    {
        KeyStroke key = waitKey();

        if(key == null){
            return "NULL";
        }

        KeyType type = key.getKeyType();
        String str;

        switch (type) {
            case KeyType.ArrowUp:
                str = "ARROWUP";
                break;
            case KeyType.ArrowDown:
                str = "ARROWDOWN";
                break;
            case KeyType.ArrowLeft:
                str = "ARROWLEFT";
                break;
            case KeyType.ArrowRight:
                str = "ARROWRIGHT";
                break;
            case KeyType.Enter:
                str = "ENTER";
                break;
            case KeyType.Character:
                str = key.getCharacter().toString().toUpperCase();
                break;
            case KeyType.Escape:
                str = "ESC";
                break;
            default:
                str = "NULL";
                break;
        }

        return str;
    }
}
