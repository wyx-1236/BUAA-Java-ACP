package Command;

import Data.UserMap;
import User.*;
import Util.CheckId;

public class Register implements Command{
    @Override
    public void execute(String[] args) {
        if(args.length!=6){
            System.out.println("Illegal argument count");
            return;
        }
        String id = args[1];
        String name = args[2];
        String password = args[3];
        String verify = args[4];
        String type = args[5];
        if(!CheckId.isValidId(id)){
            System.out.println("Illegal user id");
            return;
        }
        if(UserMap.Users.containsKey(id)){
            System.out.println("User id exists");
            return;
        }
        if(!name.matches("^[A-Za-z][A-Za-z_]{3,15}$")){
            System.out.println("Illegal user name");
            return;
        }
        if(!password.matches("^(?=.*[A-Za-z])(?=.*[0-9])(?=.*[@_%$])[A-Za-z0-9@_%$]{6,16}$")){
            System.out.println("Illegal password");
            return;
        }
        if(!password.equals(verify)){
            System.out.println("Passwords do not match");
            return;
        }
        if(!(type.equals("Student") || type.equals("Teacher") || type.equals("Administrator"))){
            System.out.println("Illegal identity");
            return;
        }
        Person person = switch (type) {
            case "Student" -> new Student(id, name, password, type);
            case "Teacher" -> new Teacher(id, name, password, type);
            default -> new Administrator(id, name, password, type);
        };
        UserMap.Users.put(id,person);
        System.out.println("Register success");
    }
}
