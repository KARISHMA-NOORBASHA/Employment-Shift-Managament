import java.util.Scanner;

public class Main {
    private static UserService userService = new UserService();
    private static ShiftService shiftService = new ShiftService(userService);

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("=== Employee Shift Manager ===");

        while (true) {
            System.out.println("\n1. Register\n2. Login\n3. Exit");
            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1 -> userService.register(sc);
                case 2 -> {
                    User user = userService.login(sc);
                    if (user != null) {
                        if (user.isAdmin()) {
                            adminMenu(sc);
                        } else {
                            employeeMenu(sc, user);
                        }
                    }
                }
                case 3 -> {
                    System.out.println("Exiting...");
                    sc.close();
                    return;
                }
                default -> System.out.println("Invalid choice, try again.");
            }
        }
    }

    private static void adminMenu(Scanner sc) {
        while (true) {
            System.out.println("\n=== Admin Menu ===");
            System.out.println("1. Create Shift\n2. View All Shifts\n3. Logout");
            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1 -> shiftService.createShift(sc);
                case 2 -> shiftService.viewAllShifts();
                case 3 -> { return; }
                default -> System.out.println("Invalid choice, try again.");
            }
        }
    }

    private static void employeeMenu(Scanner sc, User user) {
        while (true) {
            System.out.println("\n=== Employee Menu ===");
            System.out.println("1. View My Shifts\n2. Logout");
            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1 -> shiftService.viewShiftsForUser(user);
                case 2 -> { return; }
                default -> System.out.println("Invalid choice, try again.");
            }
        }
    }
}
