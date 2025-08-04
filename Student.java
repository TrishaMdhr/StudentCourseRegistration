package student.model;

import java.util.ArrayList;
import java.util.List;

public class Student {
    private String name, email, program;
    private int semester;
    private List<String> registeredCourses = new ArrayList<>();

    public Student() {}

    public Student(String name, String email, String program, int semester) {
        this.name = name;
        this.email = email;
        this.program = program;
        this.semester = semester;
    }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getProgram() { return program; }
    public void setProgram(String program) { this.program = program; }

    public int getSemester() { return semester; }
    public void setSemester(int semester) { this.semester = semester; }

    public List<String> getRegisteredCourses() {
        return registeredCourses;
    }

    public void setRegisteredCourses(List<String> registeredCourses) {
        this.registeredCourses = registeredCourses;
    }
}
