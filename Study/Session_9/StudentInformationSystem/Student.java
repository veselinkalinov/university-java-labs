package Study.Session_9.StudentInformationSystem;

import java.util.ArrayList;
import java.util.List;

public class Student {
    private String facultyNumber;
    private String name;
    private List<Grade> grades = new ArrayList<>();

    public Student(String facultyNumber, String name) {
        this.facultyNumber = facultyNumber;
        this.name = name;
    }

    public List<Grade> getGrades() {
        return grades;
    }

    public String getFacultyNumber() {
        return facultyNumber;
    }

    public String getName() {
        return name;
    }
}
