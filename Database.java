import java.util.HashMap;

public class Database {
    static HashMap<String, String> users = new HashMap<>();

    public static boolean register(String email, String password) {
        if (users.containsKey(email)) {
            return false;
        }
        users.put(email, password);
        return true;
    }

    public static boolean login(String email, String password) {
        return users.containsKey(email) && users.get(email).equals(password);
    }
}
