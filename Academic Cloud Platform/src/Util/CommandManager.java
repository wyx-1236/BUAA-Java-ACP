package Util;

import Command.*;

import static Data.CommandMap.cmdmap;

public class CommandManager {
    public static void executeCommand(String[] args){
        if(args.length==0) return;
        String cmd = args[0];
        Command command = cmdmap.get(cmd);
        if(command==null){
            System.out.println("Command '" + cmd + "' not found");
            return;
        }
        command.execute(args);
    }
}
