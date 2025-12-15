package Command;

import Data.LoginList;
import Data.StaticVar;
import Data.UserMap;
import Util.CheckId;

public class PrintInfo implements Command{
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
            String userid = LoginList.LoginUser.get(LoginList.LoginUser.size()-1);
            String username = UserMap.Users.get(userid).getName();
            String usertype = UserMap.Users.get(userid).getType();
            System.out.println("User id: "+userid);
            System.out.println("Name: "+username);
            System.out.println("Type: "+usertype);
            System.out.println("Print information success");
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
            String userid = args[1];
            String username = UserMap.Users.get(args[1]).getName();
            String usertype = UserMap.Users.get(args[1]).getType();
            System.out.println("User id: "+userid);
            System.out.println("Name: "+username);
            System.out.println("Type: "+usertype);
            System.out.println("Print information success");
        }
    }
}
