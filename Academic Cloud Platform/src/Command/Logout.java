package Command;

import Data.LoginList;
import Data.StaticVar;
import Data.UserMap;
import Util.CheckId;

public class Logout implements Command{
    @Override
    public void execute(String[] args) {
        if(args.length>2){
            System.out.println("Illegal argument count");
            return;
        }
        if(LoginList.LoginUser.isEmpty()){
            System.out.println("No one is online");
            return;
        }
        if(args.length==1){
            int logincnt = StaticVar.getCnt_login();
            String curUser = StaticVar.getCur_user();
            System.out.println(curUser + " Bye~");
            LoginList.LoginUser.remove(curUser);
            logincnt--;
            StaticVar.setCnt_login(logincnt);
            if(logincnt>0){
                StaticVar.setCur_user(LoginList.LoginUser.get(logincnt-1));
                StaticVar.setUsertype(UserMap.Users.get(LoginList.LoginUser.get(logincnt-1)).getType());
            }
            else{
                StaticVar.setCur_user(null);
                StaticVar.setUsertype(null);
            }
        }
        else if(args.length==2){
            if(!StaticVar.getUsertype().equals("Administrator")){
                System.out.println("Permission denied");
                return;
            }
            if(!CheckId.isValidId(args[1])){
                System.out.println("Illegal user id");
                return;
            }
            if(!UserMap.Users.containsKey(args[1])){
                System.out.println("User does not exist");
                return;
            }
            if(!LoginList.LoginUser.contains(args[1])){
                System.out.println(args[1]+" is not online");
                return;
            }
            LoginList.LoginUser.remove(args[1]);
            System.out.println(args[1] + " Bye~");
            StaticVar.setCnt_login(StaticVar.getCnt_login() - 1);
            if(args[1].equals(StaticVar.getCur_user())){
                int logincnt = StaticVar.getCnt_login();
                if(logincnt>0){
                    StaticVar.setCur_user(LoginList.LoginUser.get(logincnt-1));
                    StaticVar.setUsertype(UserMap.Users.get(LoginList.LoginUser.get(logincnt-1)).getType());
                }
                else{
                    StaticVar.setCur_user(null);
                    StaticVar.setUsertype(null);
                }
            }
        }
    }
}
