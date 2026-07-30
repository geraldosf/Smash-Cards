package smashcards.Map;

import java.util.Vector;

import org.jgrapht.Graph;
import org.jgrapht.graph.DefaultDirectedGraph;
import org.jgrapht.graph.DefaultEdge;

import smashcards.GameSaver.JsonToMap;
import smashcards.UI.ScreenManager;


/**
 * Representa o mapa do jogo como um grafo direcionado de `Stage`.
 * Cada vértice do grafo eh um `Stage` (no) e as arestas direcionadas
 * representam caminhos possíveis entre os estágios do mapa.
 */
public class GameMap {

    private Graph<Stage, DefaultEdge> directedGraph;
    private Stage root;
    
    /**
     * Constroi e gera o mapa do jogo (grafo de stages).
     */
    public GameMap(boolean newMap)
    {
        if(newMap)
            generate();

    }

    /**
     * Retorna o stage raiz do mapa (ponto de partida).
     * @return Stage raiz do mapa.
     */
    public Stage getRoot(){
        return root;
    }

    /**
     * Retorna o grafo direcionado que representa o mapa.
     * @return Grafo de Stage com arestas do tipo DefaultEdge.
     */
    public Graph<Stage, DefaultEdge> getGraph(){
        return directedGraph;
    }

    /**
     * Gera a topologia do mapa: cria os vertices (stages) e conecta
     * os nos com arestas direcionadas para formar o percurso do jogo
     */
    private void generate()
    {
        directedGraph = new DefaultDirectedGraph<Stage, DefaultEdge>(DefaultEdge.class);
        int id = 0;
        root = new Stage(true,false,id++);

        int gameScreen_x = ScreenManager.getScreenWidth();
        int gameScreen_y = ScreenManager.getScreenLenght();

        root.setPosition(gameScreen_x / 2, gameScreen_y - 10);

        Vector<Stage> stages = new Vector<>();

        for(int i = 0; i < 13; i++){
            Stage newStage = new Stage(false,false,id++);
            stages.add(newStage);
            directedGraph.addVertex(newStage);
        }

        Stage finalBoss = new Stage(false,true,id++);

        finalBoss.setPosition(gameScreen_x / 2, gameScreen_y - 34);

        directedGraph.addVertex(root);
        directedGraph.addVertex(finalBoss);

        Stage middleStage = stages.removeFirst();
        middleStage.setPosition(gameScreen_x / 2, gameScreen_y - 22);

        for(int i = 0; i < 3; i++){
            Stage temp1 = stages.removeFirst();
            temp1.setPosition(gameScreen_x / 2 - 20 + (20 * i), gameScreen_y - 14);

            Stage temp2 = stages.removeFirst();
            temp2.setPosition(gameScreen_x / 2 - 20 + (20 * i), gameScreen_y - 18);

            directedGraph.addEdge(root, temp1);

            directedGraph.addEdge(temp1, temp2);

            directedGraph.addEdge(temp2, middleStage);
        }

        for(int i = 0; i < 3; i++){
            Stage temp1 = stages.removeFirst();
            temp1.setPosition(gameScreen_x / 2 - 20 + (20 * i), gameScreen_y - 26);

            Stage temp2 = stages.removeFirst();
            temp2.setPosition(gameScreen_x / 2 - 20 + (20 * i), gameScreen_y - 30);

            directedGraph.addEdge(middleStage, temp1);

            directedGraph.addEdge(temp1, temp2);

            directedGraph.addEdge(temp2, finalBoss);
        }   
    }

    public Stage loadMap()
    {
        JsonToMap rebuild = new JsonToMap();
        directedGraph = rebuild.rebuildMap();
        root = rebuild.getRoot();

        return rebuild.getCurrentStage();
    }
}
