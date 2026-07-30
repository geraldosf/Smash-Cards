package smashcards;

/**
 * Entry point do código.
 */
public class App {

    public App(){}

    /**
     * Método entry point.
     * @param args Argumentos do programa.
     * @throws Exception Exceção de execução.
     */
    public static void main(String[] args) throws Exception {

        GameManager gameManager = new GameManager();

        gameManager.Init();
        gameManager.Run(false);
    }
}