package Command;

import Course.Course;
import Database.CourseMap;
import Database.LoginList;
import Database.StaticVar;
import Database.UserMap;
import Util.CheckCourse;

public class CreateCourse implements Command {
    @Override
    public void execute(String[] args) {
        // 1. 参数数量
        if (args.length != 5) {
            System.out.println("Illegal argument count");
            return;
        }

        // 2. 登录状态
        if (LoginList.LoginUser.isEmpty()) {
            System.out.println("No one is online");
            return;
        }

        // 3. 权限
        if (!"Teacher".equals(StaticVar.getUsertype())) {
            System.out.println("Permission denied");
            return;
        }

        String teacherId = StaticVar.getCur_user();

        // 4. 课程数量限制
        if (UserMap.Users.get(teacherId).courselist.size() >= 10) {
            System.out.println("Course count reaches limit");
            return;
        }

        // 参数解析
        String name = args[1];
        String time = args[2];
        double credit;
        int period;

        // 5. 课程名称合法性
        if (!CheckCourse.isValidName(name)) {
            System.out.println("Illegal course name");
            return;
        }

        // 6. 名称重复
        for (Course c : UserMap.Users.get(teacherId).courselist) {
            if (c.getName().equals(name)) {
                System.out.println("Course name exists");
                return;
            }
        }

        // 7. 解析课程时间（有异常保护）
        int week, start, end;
        try {
            String[] parts = time.split("_");
            if (parts.length != 2) {
                System.out.println("Illegal course time");
                return;
            }
            week = Integer.parseInt(parts[0]);

            String[] seg = parts[1].split("-");
            if (seg.length != 2) {
                System.out.println("Illegal course time");
                return;
            }
            start = Integer.parseInt(seg[0]);
            end = Integer.parseInt(seg[1]);
        } catch (Exception e) {
            System.out.println("Illegal course time");
            return;
        }

        // 8. 检查课程时间合法性
        if (!CheckCourse.isValidTime(time, start, end)) {
            System.out.println("Illegal course time");
            return;
        }

        // 9. 时间冲突检查
        for (Course c : UserMap.Users.get(teacherId).courselist) {
            if (c.getWeek() == week) {
                if (!(end < c.getStart() || start > c.getEnd())) {
                    System.out.println("Course time conflicts");
                    return;
                }
            }
        }

        // 10. 学分校验（带异常保护）
        try {
            credit = Double.parseDouble(args[3]);
        } catch (Exception e) {
            System.out.println("Illegal course credit");
            return;
        }
        if (!CheckCourse.isValidCredit(credit)) {
            System.out.println("Illegal course credit");
            return;
        }

        // 11. 学时校验（带异常保护）
        try {
            period = Integer.parseInt(args[4]);
        } catch (Exception e) {
            System.out.println("Illegal course period");
            return;
        }
        if (!CheckCourse.isValidPeriod(period)) {
            System.out.println("Illegal course period");
            return;
        }

        // 12. 创建课程
        int num = StaticVar.getCnt_course();
        num++;
        String courseid = "C-" + num;

        Course course = new Course(courseid, name, time, credit, period, week, start, end, teacherId);
        CourseMap.courses.put(courseid, course);
        UserMap.Users.get(teacherId).courselist.add(course);
        StaticVar.setCnt_course(num);

        System.out.println("Create course success (courseId: " + courseid + ")");
    }
}
