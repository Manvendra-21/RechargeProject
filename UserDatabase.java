import java.util.Collection;
import java.util.HashMap;

public class UserDatabase {
    private HashMap<String, UserAccount> users = new HashMap<>();

    public UserDatabase() {
        // Pre-loaded sample users for testing
        addUser(new UserAccount("9876543210", "Aarav Sharma", 1500.0));
        addUser(new UserAccount("9123456780", "Priya Verma", 800.0));
    }

    public void addUser(UserAccount user) {
        users.put(user.getMobileNumber(), user);
    }

    public UserAccount getUser(String mobile) throws InvalidMobileException {
        if (!users.containsKey(mobile)) {
            throw new InvalidMobileException("No account found for mobile: " + mobile);
        }
        return users.get(mobile);
    }

    public Collection<UserAccount> getAllUsers() {
        return users.values();
    }
}
