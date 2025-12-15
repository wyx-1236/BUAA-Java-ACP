package Command;

import Course.Course;
import Database.LoginList;
import Database.StaticVar;
import Database.UserMap;
import Util.CheckId;

import java.util.*;

public class ListCourseSchedule implements Command {

    @Override
    public void execute(String[] args) {

        /*-------------------- 参数数量 --------------------*/
        if (args.length < 1 || args.length > 2) {
            System.out.println("Illegal argument count");
            return;
        }

        /*-------------------- 登录状态 --------------------*/
        if (LoginList.LoginUser.isEmpty()) {
            System.out.println("No one is online");
            return;
        }

        String curUser = StaticVar.getCur_user();
        String curType = StaticVar.getUsertype();

        /*===================== 情况一：无参数 =====================*/
        if (args.length == 1) {

            /* 权限检查 */
            if (!curType.equals("Student")) {
                System.out.println("Permission denied");
                return;
            }

            /* 是否选课 */
            if (UserMap.Users.get(curUser).courselist.isEmpty()) {
                System.out.println("Student does not select course");
                return;
            }

            /* 排序 */
            List<Course> list = new ArrayList<>(UserMap.Users.get(curUser).courselist);
            list.sort(this::compareCourseTime);

            /* 输出 */
            for (Course c : list) {
                String teacherName = UserMap.Users.get(c.getTeacherId()).getName();
                System.out.println(c.getTime() + " " + c.getName() + " "
                        + c.getCredit() + " " + c.getPeriod() + " " + teacherName);
            }

            System.out.println("List course schedule success");
            return;
        }


        /*===================== 情况二：有参数 =====================*/
        String stuId = args[1];

        /* 权限检查 */
        if (!curType.equals("Administrator")) {
            System.out.println("Permission denied");
            return;
        }

        /* 学工号合法性 */
        if (!CheckId.isValidId(stuId)) {
            System.out.println("Illegal user id");
            return;
        }

        /* 用户存在性 */
        if (!UserMap.Users.containsKey(stuId)) {
            System.out.println("User does not exist");
            return;
        }

        /* 必须为学生 */
        if (!UserMap.Users.get(stuId).getType().equals("Student")) {
            System.out.println("User id does not belong to a Student");
            return;
        }

        /* 是否选课 */
        if (UserMap.Users.get(stuId).courselist.isEmpty()) {
            System.out.println("Student does not select course");
            return;
        }

        /* 排序 */
        List<Course> list = new ArrayList<>(UserMap.Users.get(stuId).courselist);
        list.sort(this::compareCourseTime);

        /* 输出 */
        for (Course c : list) {
            String teacherName = UserMap.Users.get(c.getTeacherId()).getName();
            System.out.println(c.getTime() + " " + c.getName() + " "
                    + c.getCredit() + " " + c.getPeriod() + " " + teacherName);
        }

        System.out.println("List course schedule success");
    }



    /*==================== 课程时间比较器 ====================*/
    private int compareCourseTime(Course c1, Course c2) {
        // 格式："1_1-2"
        // 星期 = 第一个数字
        // 时间段 = 第二部分

        String[] p1 = c1.getTime().split("[_\\-]");
        String[] p2 = c2.getTime().split("[_\\-]");

        int weekday1 = Integer.parseInt(p1[0]);
        int weekday2 = Integer.parseInt(p2[0]);

        if (weekday1 != weekday2) return weekday1 - weekday2;

        int start1 = Integer.parseInt(p1[1]);
        int start2 = Integer.parseInt(p2[1]);

        return start1 - start2;
    }
}
