package Study.Session_10.UniversityAccountManagementSystem;

import java.util.HashMap;
import java.util.Map;

public class UserRegistry {
    private Map<String, User> users = new HashMap<>();

    public boolean register(User user) {
        if (user == null || !user.isValid()) {
            return false;
        }

        if (users.containsKey(user.getUsername())) {
            return false;
        }

        users.put(user.getUsername(), user);
        return true;

    }

    public User findUser(String username) {
        return users.get(username);
    }

    public User login(String username, String password) {
        User user = findUser(username);
        if (user == null) {
            return null;
        }

        if (user.getPassword().equals(password)) {
            return user;
        }

        return null;

    }
}
