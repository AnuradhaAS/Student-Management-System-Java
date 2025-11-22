package model;

public class Student {
    private int id;
    private String name;
    private String course;
    private String type;

    public Student(int id, String name, String course, String type) {
        this.id = id;
        this.name = name;
        this.course = course;
        this.type = type;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public String getCourse() { return course; }
    public String getType() { return type; }
}
