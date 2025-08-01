package controller;

import model.StudentModel;
import model.StudentDatabase;
import view.StudentView;
import java.util.List;

public class StudentController {
    private StudentDatabase db;
    private StudentView view;

    public StudentController(StudentDatabase db, StudentView view) {
        this.db = db;
        this.view = view;
    }

    public void start() {
        boolean running = true;

        while (running) {
            int choice = view.showMenuAndGetChoice();
            switch (choice) {
                case 1:
                    StudentModel newStudent = view.getStudentInput();
                    db.addStudent(newStudent);
                    break;
                case 2:
                    List<StudentModel> allStudents = db.getAllStudents();
                    view.showAll(allStudents);
                    break;
                case 3:
                    int searchId = view.getStudentIdInput();
                    StudentModel found = db.findById(searchId);
                    view.showStudent(found);
                    break;
                case 4:
                    int updateId = view.getStudentIdInput();
                    StudentModel updatedStudent = view.getUpdatedStudentDetails(updateId);
                    db.updateStudent(updatedStudent);
                    break;
                case 5:
                    int deleteId = view.getStudentIdInput();
                    db.deleteStudent(deleteId);
                    break;
                case 6:
                    running = false;
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }
    }
}
