package smashcards.GameSaver;

import java.util.HashMap;
import java.util.Vector;

import com.google.gson.annotations.Expose;

import smashcards.Map.Stage;

/**
 * Classe usada para converter o que eh de interesse do mapa para Json
 */
public class MapToJson {
    
    @Expose
    private HashMap<Integer,Stage> vertexStages;
    @Expose
    private Vector<HashMap<String,Integer>> edges;
    @Expose
    private Stage currentStage;

    MapToJson(HashMap<Integer,Stage> vertexStages, Vector<HashMap<String,Integer>> edges,
         Stage stage)
    {
        this.vertexStages = vertexStages;
        this.edges = edges;
        this.currentStage = stage;
    }

    protected HashMap<Integer,Stage> getVertex()
    {
        return vertexStages;
    }

    protected Vector<HashMap<String,Integer>> getEdges()
    {
        return edges;
    }

    protected Stage getCurrentStage()
    {
        return currentStage;
    }
    
}   
