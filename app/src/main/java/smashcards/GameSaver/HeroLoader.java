package smashcards.GameSaver;

import java.io.File;
import java.io.FileReader;
import java.io.IOException;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonObject;

import smashcards.Entities.*;
import smashcards.Entities.Heroes.Programmer;
import smashcards.Entities.Heroes.Wizard;

public class HeroLoader {
    
    public static Hero loadHero()
    {
        Gson gson = new GsonBuilder()
            .excludeFieldsWithoutExposeAnnotation()
            .create();

        Hero temp = null;
        Hero player;
        String directory = "src/main/java/smashcards/GameSaver";
        String jsonName = "HeroProperties.json"; 
        File file = new File(directory,jsonName);

        try(FileReader fileReader = new FileReader(file))
        {
            JsonObject json = gson.fromJson(fileReader,JsonObject.class);
            String type = json.get("classType").getAsString();
            if(type.equals("Programmer"))
            {
                Programmer hero = gson.fromJson(json,Programmer.class);
                temp = hero;
            }
            else if(type.equals("Wizard"))
            {
                Wizard hero = gson.fromJson(json,Wizard.class);
                temp = hero;
            }
        }
        catch(IOException error)
        {
            System.err.println(error.getMessage());
        }
        
        if(temp.getType() == Hero.Classes.Programmer)
        {
            player = new Programmer();
        }
        else
        {
            player = new Wizard();
        }
        copyParameters(temp,player);
        return player;
    }

    /**
     * Metodo auxiliar para repassar o que foi absorvido no arquivo JSON
     * @param copyFrom Heroi temporario a ser copiado
     * @param toCopy Heroi a copiar os valores
     */
    public static void copyParameters(Hero copyFrom, Hero toCopy)
    {
        toCopy.setHP(copyFrom.getHealth());
        toCopy.setMaxMP(copyFrom.getMaxMana());
        toCopy.setMaxHealth(copyFrom.getMaxHealth());
    }
}
