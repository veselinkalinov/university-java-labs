package Study.Session_10.UniversityAccountManagementSystem;

public abstract class User {
    private String username;
    private String password;

    public User(String username, String password) {
        this.username = username;
        this.password = password;
    }

    public String getUsername() {
        return username;
    }

    public String getPassword() {
        return password;
    }

    public abstract UserType getUserType();

    public boolean isValid() {
        if (username != null && password != null && username.length() > 0 && password.length() >= 5) {
            return true;
        }
        return false;
    }

}
