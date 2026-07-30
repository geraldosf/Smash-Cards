package smashcards.GameSaver;

import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.util.HashMap;
import java.util.Vector;

import org.jgrapht.Graph;
import org.jgrapht.graph.DefaultDirectedGraph;
import org.jgrapht.graph.DefaultEdge;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.annotations.Expose;

import smashcards.Map.Stage;

public class JsonToMap {
    
    @Expose
    private HashMap<Integer,Stage> vertexStages;
    @Expose
    private Vector<HashMap<String,Integer>> edges;
    @Expose
    private Stage currentStage;

    public JsonToMap(){}

    public Graph<Stage, DefaultEdge> rebuildMap()
    {
        Graph<Stage, DefaultEdge> directedGraph;
        directedGraph = new DefaultDirectedGraph<Stage, DefaultEdge>(DefaultEdge.class);
        Gson gson = new GsonBuilder()
            .excludeFieldsWithoutExposeAnnotation()
            .create();

        String directory = "src/main/java/smashcards/GameSaver";
        String jsonName = "MapProperties.json"; 
        File file = new File(directory,jsonName);

        try(FileReader fileReader = new FileReader(file))
        {
            MapToJson values = gson.fromJson(fileReader, MapToJson.class);
            this.vertexStages = values.getVertex();
            this.edges = values.getEdges();
            this.currentStage = values.getVertex().get(values.getCurrentStage().getId());
        }
        catch(IOException error)
        {
            System.err.println(error.getMessage());
        }

        addVertex(directedGraph);
        addEdge(directedGraph);

        return directedGraph;
    }

    private void addEdge(Graph<Stage, DefaultEdge> directedGraph)
    {
        for(HashMap<String,Integer> edge: this.edges)
        {
            int sourceID = edge.get("source");
            int targetID = edge.get("target");
            Stage source = vertexStages.get(sourceID);
            Stage target = vertexStages.get(targetID);

            directedGraph.addEdge(source, target);
        }
    }

    private void addVertex(Graph<Stage, DefaultEdge> directedGraph)
    {
        for(Stage stage : vertexStages.values())
            directedGraph.addVertex(stage);
    }

    public Stage getCurrentStage()
    {
        return currentStage;
    }

    public Stage getRoot()
    {
        return vertexStages.get(0); //0 eh o ID da root sempre
    }
}
