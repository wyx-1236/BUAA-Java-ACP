package Command;

import Course.*;
import Database.CourseMap;
import Database.LoginList;
import Database.StaticVar;
import Database.UserMap;
import Util.FileUtil;

import java.io.File;
import java.util.List;

public class InputCourseBatch implements Command {
    public void execute(String[] args){
        if(args.length!=2){
            System.out.println("Illegal argument count");
            return;
        }
        if (StaticVar.getCur_user() == null) {
            System.out.println("No one is online");
            return;
        }
        if (!"Teacher".equals(StaticVar.getUsertype())) {
            System.out.println("Permission denied");
            return;
        }
        String realpath = FileUtil.convertPath(args[1]);
        File file = new File(realpath);
        if(!file.exists()){
            System.out.println("File does not exist");
            return;
        }
        if(file.isDirectory()){
            System.out.println("File is a directory");
            return;
        }
        List<simpleCourse> courses = null;
        try {
            Object obj = FileUtil.readObjectFromFile(realpath);
            // 文件格式校验
            if (!(obj instanceof List<?>)) {
                System.out.println("file format invalid");
                return;
            }
            courses = (List<simpleCourse>) obj;
        } catch (Exception e) {
            System.out.println("file format invalid");
            return;
        }

        for (simpleCourse c : courses) {
            if(UserMap.Users.get(StaticVar.getCur_user()).courselist.size()>=10){
                System.out.println("Course count reaches limit");
                continue;
            }
            int flag = 1;
            for(Course c2: UserMap.Users.get(StaticVar.getCur_user()).courselist){
                if(c2.getName().equals(c.getName())){
                    System.out.println("Course name already exists");
                    flag = 0;
                    break;
                }
            }
            if(flag==0){
                continue;
            }
            flag = 1;
            for (Course c1 : UserMap.Users.get(StaticVar.getCur_user()).courselist) {
                if (c1.getWeek() == c.getWeek()) {
                    if (!(c.getEnd() < c1.getStart() || c.getStart() > c1.getEnd())) {
                        System.out.println("Course time conflicts");
                        flag = 0;
                        break;
                    }
                }
            }
            if(flag == 0){
                continue;
            }
            int num = StaticVar.getCnt_course();
            num++;
            String courseid = "C-" + num;

            Course course = new Course(courseid, c.getName(), c.getTime(), c.getCredit(), c.getPeriod(), c.getWeek(), c.getStart(), c.getEnd(), StaticVar.getCur_user());
            CourseMap.courses.put(courseid, course);
            UserMap.Users.get(StaticVar.getCur_user()).courselist.add(course);
            StaticVar.setCnt_course(num);

            System.out.println("Create course success (courseId: " + courseid + ")");
        }
        System.out.println("Input course batch success");
    }
}
