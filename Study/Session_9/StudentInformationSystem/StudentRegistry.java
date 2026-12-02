package Study.Session_9.StudentInformationSystem;

import java.util.HashMap;
import java.util.Map;

public class StudentRegistry {
    private Map<String, Student> students = new HashMap<>();

    public boolean addStudent(Student student) {
        String id = student.getFacultyNumber();

        if (students.containsKey(id)) {
            return false;
        }

        students.put(id, student);
        return true;
    }

    public Student findStudent(String facultyNumber) {
        return students.get(facultyNumber);
    }

    public boolean addGrade(String facultyNumber, Grade grade) {
        Student student = findStudent(facultyNumber);

        if (student == null) {
            return false;
        }

        student.getGrades().add(grade);
        return true;
    }
}
