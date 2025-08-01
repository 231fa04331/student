package model;

import java.util.ArrayList;
import java.util.List;

public class StudentDatabase {
    private List<StudentModel> students=new ArrayList<>();;

    

    public void addStudent(StudentModel student) {
        students.add(student);
    }

    public List<StudentModel> getAllStudents() {
        return students;
    }

    public StudentModel findById(int id) {
        for (StudentModel student : students) {
            if (student.getId() == id) {
                return student;
            }
        }
        return null;
    }

    public void updateStudent(StudentModel updatedStudent) {
        StudentModel existingStudent = findById(updatedStudent.getId());
        if (existingStudent != null) {
            existingStudent.setName(updatedStudent.getName());
            existingStudent.setDepartment(updatedStudent.getDepartment());
            existingStudent.setYear(updatedStudent.getYear());
            existingStudent.setGpa(updatedStudent.getGpa());
        }
    }

    public void deleteStudent(int id) {
        StudentModel student = findById(id);
        if (student != null) {
            students.remove(student);
        }
    }
}
