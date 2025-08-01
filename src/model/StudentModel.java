package model;

public class StudentModel {
    private int id;
    private String name;
    private String department;
    private int year;
    private double gpa;

    public StudentModel(int id, String name, String department, int year, double gpa) {
        this.id = id;
        this.name = name;
        this.department = department;
        this.year = year;
        this.gpa = gpa;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getDepartment() {
        return department;
    }

    public int getYear() {
        return year;
    }

    public double getGpa() {
        return gpa;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public void setYear(int year) {
        this.year = year;
    }

    public void setGpa(double gpa) {
        this.gpa = gpa;
    }

    @Override
    public String toString() {
        return "Student ID: " + id + ", Name: " + name + ", Department: " + department + ", Year: " + year + ", GPA: " + gpa;
    }
}
