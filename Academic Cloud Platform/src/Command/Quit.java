package Command;


import Data.StaticVar;

import static Data.LoginList.LoginUser;

public class Quit implements Command{
    @Override
    public void execute(String[] args) {
        if(args.length!=1){
            System.out.println("Illegal argument count");
            return;
        }
        for(int i = 0; i<StaticVar.getCnt_login(); i++){
            System.out.println(LoginUser.get(i)+" Bye~");
        }
        StaticVar.setCnt_login(0);
        LoginUser.clear();
        System.out.println("----- Good Bye! -----");
        System.exit(0);
    }
}
