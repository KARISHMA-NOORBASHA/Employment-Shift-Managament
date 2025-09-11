import java.util.*;

public class ShiftService {
    private List<Shift> shifts = new ArrayList<>();
    private UserService userService;

    public ShiftService(UserService userService) {
        this.userService = userService;
    }

    public void createShift(Scanner sc) {
        List<User> employees = userService.getUsers();
        if (employees.isEmpty()) {
            System.out.println("No employees registered yet.");
            return;
        }

        System.out.println("Assign shift to employee: ");
        List<User> nonAdmins = new ArrayList<>();
        for (User u : employees) {
            if (!u.isAdmin()) {
                nonAdmins.add(u);
            }
        }

        if (nonAdmins.isEmpty()) {
            System.out.println("No employees available.");
            return;
        }

        for (int i = 0; i < nonAdmins.size(); i++) {
            System.out.println((i + 1) + ". " + nonAdmins.get(i).getUsername());
        }

        int empChoice = sc.nextInt() - 1;
        sc.nextLine();

        if (empChoice < 0 || empChoice >= nonAdmins.size()) {
            System.out.println("Invalid selection.");
            return;
        }

        System.out.print("Enter start time: ");
        String start = sc.nextLine();
        System.out.print("Enter end time: ");
        String end = sc.nextLine();

        User selectedEmp = nonAdmins.get(empChoice);
        shifts.add(new Shift(selectedEmp, start, end));
        System.out.println("Shift assigned to " + selectedEmp.getUsername());
    }

    public void viewAllShifts() {
        if (shifts.isEmpty()) {
            System.out.println("No shifts assigned yet.");
            return;
        }
        System.out.println("\nAll Shifts:");
        for (Shift s : shifts) {
            System.out.println(s);
        }
    }

    public void viewShiftsForUser(User user) {
        boolean found = false;
        for (Shift s : shifts) {
            if (s.getEmployee().equals(user)) {
                System.out.println(s);
                found = true;
            }
        }
        if (!found) {
            System.out.println("No shifts assigned to you.");
        }
    }
}
