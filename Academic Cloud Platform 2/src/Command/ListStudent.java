package Command;

import Course.Course;
import Database.CourseMap;
import Database.LoginList;
import Database.StaticVar;
import Database.UserMap;
import Util.stuComparator;

import java.util.List;

public class ListStudent implements Command {
    public void execute(String[] args){
        if(args.length!=2){
            System.out.println("Illegal argument count");
            return;
        }
        if(StaticVar.getCur_user()==null){
            System.out.println("No one is online");
            return;
        }
        if(StaticVar.getUsertype().equals("Student")){
            System.out.println("Permission denied");
            return;
        }
        String courseid = args[1];
        if(!courseid.matches("^C-[1-9]\\d*$")){
            System.out.println("Illegal course id");
            return;
        }
        if(StaticVar.getUsertype().equals("Teacher")){
            boolean teachThis = false;
            for (Course c : UserMap.Users.get(StaticVar.getCur_user()).courselist) {
                if (c.getCourseid().equals(courseid)) {
                    teachThis = true;
                    break;
                }
            }
            if (!teachThis) {
                System.out.println("Course does not exist");
                return;
            }
        }
        if(StaticVar.getUsertype().equals("Administrator")){
            if(!CourseMap.courses.containsKey(courseid)){
                System.out.println("Course does not exist");
                return;
            }
        }
        if(CourseMap.courses.get(courseid).selectstu.isEmpty()){
            System.out.println("Student does not select course");
            return;
        }
        List<String> stulist = CourseMap.courses.get(courseid).selectstu;
        stulist.sort(new stuComparator());
        for(String stu : stulist){
            System.out.println(stu+": "+UserMap.Users.get(stu).getName());
        }
        System.out.println("List student success");
    }
}
