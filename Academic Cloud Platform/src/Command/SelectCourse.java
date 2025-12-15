package Command;

import Course.Course;
import Data.CourseMap;
import Data.LoginList;
import Data.StaticVar;
import Data.UserMap;
import User.Person;
import User.Student;
import Util.CheckCourse;

public class SelectCourse implements Command{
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
        String type = StaticVar.getUsertype();
        if(!type.equals("Student")){
            System.out.println("Permission denied");
            return;
        }
        String id = args[1];
        if(!CheckCourse.isValidId(id)){
            System.out.println("Illegal course id");
            return;
        }
        if(!CourseMap.courses.containsKey(id)){
            System.out.println("Course does not exist");
            return;
        }
        int week = CourseMap.courses.get(id).getWeek();
        int start = CourseMap.courses.get(id).getStart();
        int end = CourseMap.courses.get(id).getEnd();
        Person stu = UserMap.Users.get(StaticVar.getCur_user());
        for(Course c : stu.courselist){
            if (c.getWeek() == week) {
                if (!(end < c.getStart() || start > c.getEnd())) {
                    System.out.println("Course time conflicts");
                    return;
                }
            }
        }

        stu.courselist.add(CourseMap.courses.get(id));
        System.out.println("Select course success (courseId: " + id + ")");
    }
}
