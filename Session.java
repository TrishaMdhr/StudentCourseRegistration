package student;

import student.model.Student;

import java.util.List;

public class Session {
    private static Student currentStudent;
    private static List<Student> allStudents;

    public static Student getCurrentStudent() {
        return currentStudent;
    }

    public static void setCurrentStudent(Student student) {
        currentStudent = student;
    }

    public static List<Student> getAllStudents() {
        return allStudents;
    }

    public static void setAllStudents(List<Student> students) {
        allStudents = students;
    }
}
