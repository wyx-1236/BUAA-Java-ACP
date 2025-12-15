package Util;

public class CheckId {
    // 判断学工号是否合法（自动识别类型）
    public static boolean isValidId(String id) {
        if (id == null || id.isEmpty()) return false;

        // 管理员号：AD开头 + 3位数字
        if (id.matches("^AD\\d{3}$")) {
            return checkAdminId(id);
        }

        // 教师号：5位纯数字（但需排除学生号的8位）
        if (id.matches("^\\d{5}$")) {
            return checkTeacherId(id);
        }

        // 本科生：8位纯数字
        if (id.matches("^\\d{8}$")) {
            return checkUndergraduateId(id);
        }

        // 硕士生：SY/ZY开头 + 7位数字
        if (id.matches("^(SY|ZY)\\d{7}$")) {
            return checkMasterId(id);
        }

        // 博士生：BY开头 + 7位数字
        if (id.matches("^BY\\d{7}$")) {
            return checkDoctorId(id);
        }

        return false;
    }

    // ---------------- 各类型检查 ----------------

    // 本科生
    private static boolean checkUndergraduateId(String id) {
        int year = Integer.parseInt(id.substring(0, 2));
        int college = Integer.parseInt(id.substring(2, 4));
        int bigClass = Integer.parseInt(id.substring(4, 5));
        int classNum = Integer.parseInt(id.substring(5, 8));
        return (year >= 19 && year <= 24)
                && (college >= 1 && college <= 43)
                && (bigClass >= 1 && bigClass <= 6)
                &&(classNum >= 1 && classNum <= 999);
    }

    // 硕士生
    private static boolean checkMasterId(String id) {
        int year = Integer.parseInt(id.substring(2, 4));
        int college = Integer.parseInt(id.substring(4, 6));
        int bigClass = Integer.parseInt(id.substring(6, 7));
        int tail = Integer.parseInt(id.substring(7, 9));
        return (year >= 21 && year <= 24)
                && (college >= 1 && college <= 43)
                && (bigClass >= 1 && bigClass <= 6)
                &&(tail >= 1 && tail <= 99);
    }

    // 博士生
    private static boolean checkDoctorId(String id) {
        int year = Integer.parseInt(id.substring(2, 4));
        int college = Integer.parseInt(id.substring(4, 6));
        int bigClass = Integer.parseInt(id.substring(6, 7));
        int tail = Integer.parseInt(id.substring(7, 9));
        return (year >= 19 && year <= 24)
                && (college >= 1 && college <= 43)
                && (bigClass >= 1 && bigClass <= 6)
                &&(tail >= 1 && tail <= 99);
    }

    // 教师
    private static boolean checkTeacherId(String id) {
        int num = Integer.parseInt(id);
        return num >= 1 && num <= 99999;
    }

    // 管理员
    private static boolean checkAdminId(String id) {
        int num = Integer.parseInt(id.substring(2));
        return num >= 1 && num <= 999;
    }
}
