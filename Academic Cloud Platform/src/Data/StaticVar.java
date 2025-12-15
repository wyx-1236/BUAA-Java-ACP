package Data;

public class StaticVar {
    public static int cnt_user = 0;//注册用户数量
    public static int cnt_login = 0;//登录用户数量

    public static String cur_user;//当前在线用户id

    public static String usertype;//当前在线用户类型

    public static int cnt_course = 0;//注册课程数量

    public static void setCnt_user(int cnt_user) {
        StaticVar.cnt_user = cnt_user;
    }
    public static void setCnt_login(int cnt_login) {
        StaticVar.cnt_login = cnt_login;
    }
    public static int getCnt_user() {
        return StaticVar.cnt_user;
    }
    public static int getCnt_login() {
        return StaticVar.cnt_login;
    }
    public static String getCur_user() {
        return StaticVar.cur_user;
    }
    public static void setCur_user(String cur_user) {
        StaticVar.cur_user = cur_user;
    }
    public static String getUsertype() {
        return StaticVar.usertype;
    }
    public static void setUsertype(String usertype) {
        StaticVar.usertype = usertype;
    }
    public static int getCnt_course() {
        return StaticVar.cnt_course;
    }
    public static void setCnt_course(int cnt_course) {
        StaticVar.cnt_course = cnt_course;
    }
}
