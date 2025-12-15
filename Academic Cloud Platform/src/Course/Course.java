package Course;

public class Course {
    private String name;
    private String time;
    private double credit;
    private int period;
    private String courseid;
    private int week;
    private int start;
    private int end;
    private String teacherId;
    public Course(String courseid,String name, String time, double credit, int period, int week, int start, int end, String teacherId) {
        this.courseid = courseid;
        this.name = name;
        this.time = time;
        this.credit = credit;
        this.period = period;
        this.week = week;
        this.start = start;
        this.end = end;
        this.teacherId = teacherId;
    }
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public String getTime() {
        return time;
    }
    public void setTime(String time) {
        this.time = time;
    }
    public double getCredit() {
        return credit;
    }
    public void setCredit(double credit) {
        this.credit = credit;
    }
    public int getPeriod() {
        return period;
    }
    public void setPeriod(int period) {
        this.period = period;
    }
    public String getCourseid() {
        return courseid;
    }
    public void setCourseid(String courseid) {
        this.courseid = courseid;
    }
    public int getWeek() {
        return week;
    }
    public void setWeek(int week) {
        this.week = week;
    }
    public int getStart() {
        return start;
    }
    public void setStart(int start) {
        this.start = start;
    }
    public int getEnd() {
        return end;
    }
    public void setEnd(int end) {
        this.end = end;
    }
    public String getTeacherId() {
        return teacherId;
    }
    public void setTeacherId(String teacherId) {
        this.teacherId = teacherId;
    }
}
