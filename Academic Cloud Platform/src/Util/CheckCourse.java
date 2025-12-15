package Util;

public class CheckCourse {
    public static boolean isValidName(String course_name){
        return course_name.matches("[A-Za-z][A-Za-z0-9-_]{0,19}");
    }
    public static boolean isValidTime(String course_time,int start,int end){
        if(!course_time.matches("[1-7]_(?:[1-9]|1[0-4])-(?:[1-9]|1[0-4])")){
            return false;
        }
        return start <= end;
    }
    public static boolean isValidCredit(double course_credit){
        return !(course_credit <= 0) && !(course_credit > 12);
    }
    public static boolean isValidPeriod(int course_period){
        return course_period > 0 && course_period <= 1280;
    }
    public static boolean isValidId(String course_id){
        return course_id.matches("C-[1-9]\\d*");
    }
}
