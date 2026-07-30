package smashcards.Command;

import java.util.HashMap;

import smashcards.Command.CommandReceivers.BonfireCmds.OpenBonfireCmd;
import smashcards.Command.CommandReceivers.InputCmds.ArrowDown;
import smashcards.Command.CommandReceivers.InputCmds.ArrowLeft;
import smashcards.Command.CommandReceivers.InputCmds.ArrowRight;
import smashcards.Command.CommandReceivers.InputCmds.ArrowUp;
import smashcards.Command.CommandReceivers.InputCmds.Enter;
import smashcards.Command.CommandReceivers.InputCmds.Null;
import smashcards.UI.ScreenManager;
import smashcards.Teams;

public class CommandInvoker {
    
    private HashMap<String, Command> commandMap;
    private static CommandInvoker commandInvoker;

    private CommandInvoker(ScreenManager screenManager, Teams teams)
    {
        createCommandMap(screenManager,teams);
    }

    public static void Init(ScreenManager screenManager, Teams teams){

        if(commandInvoker == null){
            commandInvoker = new CommandInvoker(screenManager, teams);
        }
    }

    /**
     * Metodo Singleton para garantir que ha apenas um invocador para receber comando
     * @return Retorna a propria instancia command Invoker
     */
    public static CommandInvoker getCommandInvoker()
    {

        if(commandInvoker == null){
            throw new IllegalStateException("Command invoker não foi inicializado, inicialize-o");
        }
        
        return commandInvoker;
    }

    /**
     * Metodo para Mapear a lista de comandos e o que fazer em cada situacao
     */
    private void createCommandMap(ScreenManager screenManager, Teams teams)
    {
        HashMap<String,Command> map = new HashMap<>();
        //map.put("E",new OpenBonfireCmd(screenManager, teams));
        map.put("NULL",new Null());
        map.put("ARROWLEFT",new ArrowLeft());
        map.put("ARROWRIGHT", new ArrowRight());
        map.put("ARROWDOWN", new ArrowDown());
        map.put("ARROWUP",new ArrowUp());
        map.put("ENTER",new Enter());
        this.commandMap = map;
    }

    public void selectCommand(String key)
    {
        Command command = commandMap.getOrDefault(key,new Null());
        if(! key.equals("NULL"))
            System.out.println(key);
        command.execute();
    }

}
