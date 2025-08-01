package main;

import controller.StudentController;
import model.StudentDatabase;
import view.StudentView;

public class StudentMain {
    public static void main(String[] args) {
        StudentDatabase db = new StudentDatabase();
        StudentView view = new StudentView();
        StudentController controller = new StudentController(db, view);
        controller.start();
    }
}
