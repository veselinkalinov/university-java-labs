package Study.Session_10.UniversityAccountManagementSystem;

public class Teacher extends User {
    private String email;

    public Teacher(String username, String password, String email) {
        super(username, password);
        this.email = email;
    }

    public String getEmail() {
        return email;
    }

    @Override
    public UserType getUserType() {
        return UserType.TEACHER;
    }

    @Override
    public boolean isValid() {
        return email != null && email.matches("[a-z]+@tu-sofia\\.bg") && super.isValid();
    }

}
