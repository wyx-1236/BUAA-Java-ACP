package Command;

import Database.CourseMap;
import Database.LoginList;
import Database.StaticVar;
import Database.UserMap;
import User.Person;
import Util.CheckCourse;

public class CancelCourse implements Command{
    @Override
    public void execute(String[] args) {
        if(args.length!=2){
            System.out.println("Illegal argument count");
            return;
        }
        if(LoginList.LoginUser.isEmpty()){
            System.out.println("No one is online");
            return;
        }
        String id = args[1];
        if(!CheckCourse.isValidId(id)){
            System.out.println("Illegal course id");
            return;
        }
        String type = StaticVar.getUsertype();
        String userid = StaticVar.getCur_user();
        if(type.equals("Student")){
            if(!UserMap.Users.get(userid).courselist.contains(CourseMap.courses.get(id))){
                System.out.println("Course does not exist");
                return;
            }
            UserMap.Users.get(userid).courselist.remove(CourseMap.courses.get(id));
            System.out.println("Cancel course success (courseId: " + id + ")");
        }
        else if(type.equals("Teacher")){
            if(!UserMap.Users.get(userid).courselist.contains(CourseMap.courses.get(id))){
                System.out.println("Course does not exist");
                return;
            }
            // 清理所有学生与老师的course列表
            for (Person u : UserMap.Users.values()) {
                u.courselist.remove(CourseMap.courses.get(id));
            }
            UserMap.Users.get(userid).courselist.remove(CourseMap.courses.get(id));
            CourseMap.courses.remove(id);
            System.out.println("Cancel course success (courseId: " + id + ")");
        }
        else{
            if(!CourseMap.courses.containsKey(id)){
                System.out.println("Course does not exist");
                return;
            }
            for (Person u : UserMap.Users.values()) {
                u.courselist.remove(CourseMap.courses.get(id));
            }
            CourseMap.courses.remove(id);
            System.out.println("Cancel course success (courseId: " + id + ")");
        }
    }
}
