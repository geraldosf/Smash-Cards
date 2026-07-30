package smashcards.GameSaver;

import smashcards.Entities.*;
import smashcards.Map.GameMap;
import smashcards.Map.Stage;

import org.jgrapht.Graph;
import org.jgrapht.graph.DefaultEdge;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

import java.io.File;
import java.util.Vector;
import java.util.HashMap;
import java.io.FileWriter;
import java.io.IOException;


public class SaveGame {

    public static void saveGame(Vector<Hero> heroTeam,GameMap map, Stage currentStage)
    {
        saveToJsonHero(heroTeam.get(0));
        saveToJsonMap(map.getGraph(),currentStage);
    }

    public static void saveToJsonHero(Entity hero)
    {
        Gson gson = new GsonBuilder()
            .excludeFieldsWithoutExposeAnnotation()
            .setPrettyPrinting()
            .create();

        String directory = "src/main/java/smashcards/GameSaver";
        String jsonName = "HeroProperties.json";   
        String json = gson.toJson(hero);
        File file = new File(directory,jsonName);

        try(FileWriter fileWriter = new FileWriter(file))
        {
            fileWriter.write(json);
        }
        catch(IOException error)
        {
            System.err.println(error.getMessage());
        }
    }

        private static void saveToJsonMap(Graph<Stage, DefaultEdge> map, Stage currentStage)
        {
            Gson gson = new GsonBuilder()
                .excludeFieldsWithoutExposeAnnotation()
                .setPrettyPrinting()
                .create();

            String directory = "src/main/java/smashcards/GameSaver";
            String jsonName = "MapProperties.json"; 
            File file = new File(directory,jsonName);

            HashMap<Integer,Stage> vertex = getVertex(map);
            Vector<HashMap<String,Integer>> edgesMap = getEdges(map);
            MapToJson converter = new MapToJson(vertex, edgesMap,currentStage);

            String json = gson.toJson(converter);
            try(FileWriter fileWriter = new FileWriter(file))
            {
                fileWriter.write(json);
            }
            catch(IOException error)
            {
                System.err.println(error.getMessage());
            }

        }

    private static HashMap<Integer,Stage> getVertex(Graph<Stage, DefaultEdge> map)
    {
        HashMap<Integer,Stage> vertex = new HashMap<>();
        for(Stage v : map.vertexSet())
        {
            vertex.put(v.getId(),v);
        }
        return vertex;
    }

    private static Vector<HashMap<String,Integer>> getEdges(Graph<Stage, DefaultEdge> map)
    {
        Vector<HashMap<String,Integer>> arrayMaps = new Vector<>();
        for(DefaultEdge edge : map.edgeSet())
        {
            HashMap<String,Integer> targetSourceMap = new HashMap<>();
            int targetID = map.getEdgeTarget(edge).getId();
            int sourceID = map.getEdgeSource(edge).getId();
            targetSourceMap.put("target", targetID);
            targetSourceMap.put("source",sourceID);
            arrayMaps.add(targetSourceMap);
        }

        return arrayMaps;
    }

}
