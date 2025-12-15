package User;

import Course.Course;

import java.util.ArrayList;
import java.util.List;

public class Person {
    private String id;
    private String name;
    private String type;
    private String code;
    public List<Course> courselist = new ArrayList<>();
    public Person(String id, String name, String code, String type) {
        this.id = id;
        this.name = name;
        this.code = code;
        this.type = type;
    }
    public String getId() {
        return id;
    }
    public void setId(String id) {
        this.id = id;
    }
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public String getCode() {
        return code;
    }
    public void setCode(String code) {
        this.code = code;
    }
    public String getType() {
        return type;
    }
    public void setType(String type) {
        this.type = type;
    }
}
