package Command;

import Database.LoginList;
import Database.StaticVar;
import Database.UserMap;
import Util.CheckId;

public class Login implements Command{
    @Override
    public void execute(String[] args) {
        if(args.length!=3){
            System.out.println("Illegal argument count");
            return;
        }
        String id = args[1];
        String password = args[2];
        if(!CheckId.isValidId(id)) {
            System.out.println("Illegal user id");
            return;
        }
        if(!UserMap.Users.containsKey(id)){
            System.out.println("User does not exist");
            return;
        }
        if(LoginList.LoginUser.contains(id)){
            System.out.println(id+" is online");
            return;
        }
        if(!password.equals(UserMap.Users.get(id).getCode())){
            System.out.println("Wrong password");
            return;
        }
        System.out.println("Welcome to ACP, "+id);
        LoginList.LoginUser.add(id);
        int logincnt = StaticVar.getCnt_login();
        logincnt = logincnt + 1;
        StaticVar.setCnt_login(logincnt);
        StaticVar.setCur_user(id);
        StaticVar.setUsertype(UserMap.Users.get(id).getType());
    }
}
