package view;

import java.util.List;
import java.util.Scanner;
import model.StudentModel;

public class StudentView {
    private Scanner sc;

    public StudentView() {
        sc = new Scanner(System.in);
    }

    public StudentModel getStudentInput() {
        System.out.print("Enter ID: ");
        int id = sc.nextInt();
        sc.nextLine(); // Fix: Consume leftover newline

        System.out.print("Enter Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Department: ");
        String department = sc.nextLine();

        System.out.print("Enter Year: ");
        int year = sc.nextInt();
        sc.nextLine(); // Fix: Consume leftover newline

        System.out.print("Enter GPA: ");
        double gpa = sc.nextDouble();
        sc.nextLine(); // Fix: Consume leftover newline

        
        return new StudentModel(id, name, department, year, gpa);
    }

    public int getStudentIdInput() {
        System.out.print("Enter Student ID: ");
        int id = sc.nextInt();
        sc.nextLine(); // Fix: Consume leftover newline
        return id;
    }

    public StudentModel getUpdatedStudentDetails(int id) {
        System.out.print("Enter Updated Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Updated Department: ");
        String department = sc.nextLine();

        System.out.print("Enter Updated Year: ");
        int year = sc.nextInt();
        sc.nextLine(); // Fix: Consume leftover newline

        System.out.print("Enter Updated GPA: ");
        double gpa = sc.nextDouble();
        sc.nextLine(); // Fix: Consume leftover newline

        return new StudentModel(id, name, department, year, gpa);
    }

    public void showStudent(StudentModel student) {
        if (student != null) {
            System.out.println(student);
        } else {
            System.out.println("Student not found!");
        }
    }

    public void showAll(List<StudentModel> students) {
        if (students.isEmpty()) {
            System.out.println("No students found.");
        } else {
            for (StudentModel student : students) {
                System.out.println(student);
            }
        }
    }

    public int showMenuAndGetChoice() {
        System.out.println("\n--- Student Management System ---");
        System.out.println("1. Add Student");
        System.out.println("2. View All Students");
        System.out.println("3. Find Student by ID");
        System.out.println("4. Update Student");
        System.out.println("5. Delete Student");
        System.out.println("6. Exit");
        System.out.print("Enter your choice: ");
        int choice = sc.nextInt();
        sc.nextLine(); // Fix: Consume leftover newline
        return choice;
    }
}
