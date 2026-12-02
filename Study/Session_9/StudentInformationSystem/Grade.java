package Study.Session_9.StudentInformationSystem;

public class Grade {
    private String subject;
    private int semester;
    private double value;

    public Grade(String subject, int semester, double value) {
        this.subject = subject;
        this.semester = semester;
        this.value = value;
    }

    public String getSubject() {
        return subject;
    }

    public int getSemester() {
        return semester;
    }

    public double getValue() {
        return value;
    }
}
