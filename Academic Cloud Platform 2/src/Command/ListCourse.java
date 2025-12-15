package Command;

import Database.CourseMap;
import Database.LoginList;
import Database.StaticVar;
import Database.UserMap;
import Util.CheckId;
import Util.Print;

public class ListCourse implements Command{
    @Override
    public void execute(String[] args) {
        if (args.length > 2) {
            System.out.println("Illegal argument count");
            return;
        }
        if(LoginList.LoginUser.isEmpty()){
            System.out.println("No one is online");
            return;
        }
        String type = StaticVar.getUsertype();
        if(args.length == 1){
            if(type.equals("Teacher")){
                if(UserMap.Users.get(StaticVar.getCur_user()).courselist.isEmpty()){
                    System.out.println("Course does not exist");
                    return;
                }
                String id = StaticVar.getCur_user();
                Print.teacherPrint(id);
            }
            else{
                if(CourseMap.courses.isEmpty()){
                    System.out.println("Course does not exist");
                    return;
                }
                Print.allPrint();
            }
        }
        else if(args.length == 2){
            if(!type.equals("Administrator")){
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
            String optype = UserMap.Users.get(args[1]).getType();
            if(!optype.equals("Teacher")){
                System.out.println("User id does not belong to a Teacher");
                return;
            }
            if(UserMap.Users.get(args[1]).courselist.isEmpty()){
                System.out.println("Course does not exist");
                return;
            }
            Print.opPrint(args[1]);
        }
    }
}
