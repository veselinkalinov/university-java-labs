package Study.Session_10.UniversityAccountManagementSystem;

public class Student extends User {
    private String fn;

    public Student(String username, String password, String fn) {
        super(username, password);
        this.fn = fn;
    }

    public String getFn() {
        return fn;
    }

    @Override
    public UserType getUserType() {
        return UserType.STUDENT;
    }

    @Override
    public boolean isValid() {
        return fn != null && fn.matches("[0-9]{9}") && super.isValid();
    }

}
