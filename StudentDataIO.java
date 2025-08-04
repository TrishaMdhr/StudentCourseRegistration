package student.util;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import student.model.Student;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class StudentDataIO {
    private static final String DATA_FILE = "student_data.json";
    private static final ObjectMapper mapper = new ObjectMapper();

    public static void saveStudent(Student newStudent) {
        List<Student> students = loadStudents();
        students.add(newStudent);
        saveAllStudents(students);
    }

    public static void saveAllStudents(List<Student> students) {
        try {
            mapper.writerWithDefaultPrettyPrinter().writeValue(new File(DATA_FILE), students);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static List<Student> loadStudents() {
        try {
            File file = new File(DATA_FILE);
            if (file.exists()) {
                return mapper.readValue(file, new TypeReference<>() {});
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return new ArrayList<>();
    }
}
