import Command.*;
import Util.CommandManager;

import java.util.Scanner;

import static Data.CommandMap.cmdmap;

public class Test {
    public static void main(String[] args) {
        cmdmap.put("quit",new Quit());
        cmdmap.put("register",new Register());
        cmdmap.put("login",new Login());
        cmdmap.put("logout",new Logout());
        cmdmap.put("printInfo",new PrintInfo());
        cmdmap.put("createCourse",new CreateCourse());
        cmdmap.put("listCourse",new ListCourse());
        cmdmap.put("selectCourse",new SelectCourse());
        cmdmap.put("cancelCourse",new CancelCourse());
        Scanner scan = new Scanner(System.in);
        int cnt = 1;
        while(scan.hasNextLine()){
            String str = scan.nextLine();

            if(str.trim().isEmpty()) continue;
            //按照空格进行分割
            String[] strs = str.split("\\s+");
            CommandManager.executeCommand(strs);
        }
    }
}

