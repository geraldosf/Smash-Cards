package smashcards;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

import org.jgrapht.Graph;
import org.jgrapht.graph.DefaultEdge;

import smashcards.Command.ClickableCommand;
import smashcards.Command.CommandInvoker;
import smashcards.Entities.Hero;
import smashcards.Entities.Heroes.Wizard;
import smashcards.Event.Bonfire.BonfireActions.Market;
import smashcards.GameSaver.*;
import smashcards.Map.GameMap;
import smashcards.Map.Stage;
import smashcards.UI.ScreenManager;

import java.util.HashSet;
import java.util.Set;
import java.util.Vector;

/**
 * Classe principal do jogo, ela gerancia o jogo no maior nível.
 */
public class GameManager {
    
    private Teams team;
    private boolean running;

    private GameMap gameMap;

    private Stage currentStage;

    private ScreenManager screenManager;
    private Set<Integer> startedStages = new HashSet<>();
    private CommandInvoker commandInvoker;

    /**
     * Instancia o gerenciador do jogo.
     */
    public GameManager() 
    {
        team = new Teams();
    }

    /**
     * Inicializa o herói do jogo e a tela.
     * @Return Retorna true, se for para carregar o jogo, falso se nao for para carregar
     */
    public boolean Init(){
        
        screenManager = new ScreenManager();
        String choice = screenManager.showLauncher();
        boolean load = true;

        if(choice.equals("New Game")){
            NewGame();
        } else{
            LoadGame();
        }

        CommandInvoker.Init(screenManager, team);
        this.commandInvoker = CommandInvoker.getCommandInvoker();
        running = true;

        return load;
    }

    private void LoadGame(){
        
        Hero player = HeroLoader.loadHero();
        team.addPlayer(player);

        gameMap = new GameMap(false);
        currentStage = gameMap.loadMap();
    }

    private void NewGame(){

        Hero player = new Wizard();
        team.addPlayer(player);

        gameMap = new GameMap(true);
        currentStage = gameMap.getRoot();
    }

    /**
     * Comeca o jogo
     */
    public void Run(boolean load) {

        while(running){

            Market.getMarket(screenManager, team).refreshCards();

            SaveGame.saveGame(team.getHeroes(), gameMap, currentStage);

            Graph<Stage, DefaultEdge> graph = gameMap.getGraph();

            // Se o estágio atual não possui arestas de saída, eh no boss
            if(graph.outgoingEdgesOf(currentStage).isEmpty()){
                // Se esse estágio ainda nao foi iniciado, inicia o encontro do boss
                if(!startedStages.contains(currentStage.getId())){
                    boolean victory = currentStage.Start(team, screenManager);
                    startedStages.add(currentStage.getId());

                    if(victory){
                        screenManager.VictoryMessage();
                    } else {
                        screenManager.DefeatMessage();
                    }

                    running = false;
                    break;
                }

                // Se não houver mais inimigos, jogador venceu
                if(team.getEnemies().size() == 0){
                    screenManager.VictoryMessage();
                } else {
                    // Se o jogador morreu, exibe mensagem de derrota
                    screenManager.DefeatMessage();
                }

                // encerra a execução do jogo após o boss (vitoria ou derrota)
                running = false;
                break;
            }

            StartNextStage();
        }
    }

    /**
     * Inicia um novo andar de desafio.
     */
    private void StartNextStage(){

        Graph<Stage, DefaultEdge> graph = gameMap.getGraph();

        List<Stage> edges = new ArrayList<>();

        for(DefaultEdge edge : graph.outgoingEdgesOf(currentStage)){
            edges.add(graph.getEdgeTarget(edge));
        }

        edges.sort(Comparator.comparing(Object::toString));

        int index = playerSelectStage(graph, edges);

        currentStage = edges.get(index);
        boolean victory = currentStage.Start(team, screenManager);
        startedStages.add(currentStage.getId());

        if(!victory){
            // jogador perdeu durante a batalha do stage
            screenManager.DefeatMessage();
            running = false;
        }

    }

    
    private int playerSelectStage(Graph<Stage, DefaultEdge> graph, List<Stage> edges)
    {
        CommandInvoker commandInvoker = CommandInvoker.getCommandInvoker();
        MatrixTraversal matrixTraversal = MatrixTraversal.getMatrixTraversal();

        Vector<Vector<ClickableCommand>> matrix = new Vector<>();

        while (true) 
        {
            if(matrixTraversal.getMatrix() != matrix){
                matrixTraversal.setMatrix(matrix, edges.size(), 1);
            }
            
            edges.get(matrixTraversal.selectedValueCoord()[1]).highlight();
            screenManager.printMap(gameMap);

            String str = screenManager.getInputScreen().keyTransform();

            if(str.equals("ENTER")){
                return matrixTraversal.selectedValueCoord()[1];
            }

            screenManager.wait(30);
            commandInvoker.selectCommand(str);
        }
    }
}
