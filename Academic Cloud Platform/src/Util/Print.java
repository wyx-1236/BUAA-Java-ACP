package Util;

import Course.Course;
import Data.CourseMap;
import Data.UserMap;
import User.Person;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class Print {

    // ----------- 1. teacherPrint 按课程编号数字排序 ----------
    public static void teacherPrint(String id){
        List<Course> list = new ArrayList<>(UserMap.Users.get(id).courselist);

        list.sort(Comparator.comparingInt(
                c -> Integer.parseInt(c.getCourseid().split("-")[1])
        ));

        for(Course c : list){
            System.out.println(c.getCourseid()+" "+c.getName()+" "+c.getTime()+" "+c.getCredit()+" "+c.getPeriod());
        }
        System.out.println("List course success");
    }

    // ----------- 2. allPrint 老师姓名排序 → 再按课程编号数字排序 ----------
    public static void allPrint(){
        CourseMap.courses.values().stream()
                .sorted((c1, c2) -> {
                    Person t1 = UserMap.Users.get(c1.getTeacherId());
                    Person t2 = UserMap.Users.get(c2.getTeacherId());

                    int nameCmp = t1.getName().compareTo(t2.getName());
                    if (nameCmp != 0) return nameCmp;

                    // 二次排序：按 courseid 数字大小排序
                    int id1 = Integer.parseInt(c1.getCourseid().split("-")[1]);
                    int id2 = Integer.parseInt(c2.getCourseid().split("-")[1]);
                    return Integer.compare(id1, id2);
                })
                .forEach(course -> {
                    Person teacher = UserMap.Users.get(course.getTeacherId());
                    System.out.println(
                            teacher.getName() + " " +
                                    course.getCourseid() + " " +
                                    course.getName() + " " +
                                    course.getTime() + " " +
                                    course.getCredit() + " " +
                                    course.getPeriod()
                    );
                });

        System.out.println("List course success");
    }

    // ----------- 3. opPrint 按课程编号数字排序 ----------
    public static void opPrint(String id){
        List<Course> list = new ArrayList<>(UserMap.Users.get(id).courselist);

        list.sort(Comparator.comparingInt(
                c -> Integer.parseInt(c.getCourseid().split("-")[1])
        ));

        for(Course c : list){
            Person teacher = UserMap.Users.get(c.getTeacherId());
            System.out.println(
                    teacher.getName()+" "+
                            c.getCourseid()+" "+
                            c.getName()+" "+
                            c.getTime()+" "+
                            c.getCredit()+" "+
                            c.getPeriod()
            );
        }
        System.out.println("List course success");
    }
}
