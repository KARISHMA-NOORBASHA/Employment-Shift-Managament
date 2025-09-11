import java.util.*;

public class UserService {
    private List<User> users = new ArrayList<>();

    public void register(Scanner sc) {
        System.out.print("Enter username: ");
        String username = sc.nextLine();
        System.out.print("Enter password: ");
        String password = sc.nextLine();
        System.out.print("Is Admin? (yes/no): ");
        boolean isAdmin = sc.nextLine().equalsIgnoreCase("yes");

        users.add(new User(username, password, isAdmin));
        System.out.println("User registered successfully!");
    }

    public User login(Scanner sc) {
        System.out.print("Enter username: ");
        String username = sc.nextLine();
        System.out.print("Enter password: ");
        String password = sc.nextLine();

        for (User u : users) {
            if (u.getUsername().equals(username) && u.getPassword().equals(password)) {
                System.out.println("Login successful!");
                return u;
            }
        }
        System.out.println("Invalid credentials!");
        return null;
    }

    public List<User> getUsers() {
        return users;
    }
}
