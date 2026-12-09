package org.example.Entity;

public class Student {
    private int studentId;
    private String name;
    private String email;
    private String course;
    private int year;
    private boolean registered;

    public Student(int studentId, String name, String email, String course, int year, boolean registered) {
        this.studentId = studentId;
        this.name = name;
        this.email = email;
        this.course = course;
        this.year = year;
        this.registered = registered;
    }

    public Student(String name, String email, String course, int year, boolean registered) {
        this.name = name;
        this.email = email;
        this.course = course;
        this.year = year;
        this.registered = registered;
    }

    public int getStudentId() {
        return studentId;
    }

    public void setStudentId(int studentId) {
        this.studentId = studentId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getCourse() {
        return course;
    }

    public void setCourse(String course) {
        this.course = course;
    }

    public int getYear() {
        return year;
    }

    public void setYear(int year) {
        this.year = year;
    }

    public boolean isRegistered() {
        return registered;
    }

    public void setRegistered(boolean registered) {
        this.registered = registered;
    }

    @Override
    public String toString() {
        return "Student{" +
                "studentId=" + studentId +
                ", name='" + name + '\'' +
                ", email='" + email + '\'' +
                ", course='" + course + '\'' +
                ", year=" + year +
                ", registered=" + registered +
                '}';
    }
}
