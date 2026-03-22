import java.util.Scanner;
public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("╔══════════════════════════════╗");
        System.out.println("║      HABIT TRACKER APP       ║");
        System.out.println("╚══════════════════════════════╝");
        System.out.print("  Enter your name: ");
        String userName = scanner.nextLine().trim();
        User user = new User(userName);
        HabitTracker tracker = new HabitTracker(user);

        System.out.println("\n  Welcome, " + userName + "! Let's build great habits.\n");

        boolean running = true;
        while (running) {
            printMenu();
            System.out.print("  Choose an option: ");
            String input = scanner.nextLine().trim();

            switch (input) {
                case "1":
                    System.out.print("  Habit name: ");
                    String hName = scanner.nextLine().trim();
                    System.out.print("  Frequency (Daily/Weekly/Monthly): ");
                    String freq = scanner.nextLine().trim();
                    tracker.addHabit(hName, freq);
                    break;

                case "2":
                    tracker.viewAllHabits();
                    System.out.print("  Enter Habit ID to remove: ");
                    int removeId = parseId(scanner.nextLine());
                    if (removeId != -1) tracker.removeHabit(removeId);
                    break;

                case "3":
                    tracker.viewAllHabits();
                    System.out.print("  Enter Habit ID to mark done: ");
                    int markId = parseId(scanner.nextLine());
                    if (markId != -1) {
                        System.out.print("  Enter date (YYYY-MM-DD): ");
                        String date = scanner.nextLine().trim();
                        tracker.markHabitDone(markId, date);
                    }
                    break;

                case "4":
                    tracker.viewAllHabits();
                    break;

                case "5":
                    tracker.viewAllHabits();
                    System.out.print("  Enter Habit ID to view logs: ");
                    int logId = parseId(scanner.nextLine());
                    if (logId != -1) tracker.viewHabitLogs(logId);
                    break;

                case "6":
                    tracker.viewAllHabits();
                    System.out.print("  Enter Habit ID to view streak: ");
                    int streakId = parseId(scanner.nextLine());
                    if (streakId != -1) tracker.viewStreak(streakId);
                    break;

                case "7":
                    tracker.viewAllHabits();
                    System.out.print("  Enter Habit ID to edit: ");
                    int editId = parseId(scanner.nextLine());
                    if (editId != -1) {
                        System.out.print("  New habit name: ");
                        String newName = scanner.nextLine().trim();
                        tracker.editHabitName(editId, newName);
                    }
                    break;

                case "8":
                    tracker.viewAllHabits();
                    System.out.print("  Enter Habit ID to copy: ");
                    int copyId = parseId(scanner.nextLine());
                    if (copyId != -1) {
                        Habit original = user.getHabit(copyId);
                        if (original != null) {
                            Habit copy = new Habit(original);
                            System.out.print("  Name for the copied habit: ");
                            String copyName = scanner.nextLine().trim();
                            copy.setName(copyName);
                            user.addHabit(copy);
                            System.out.println("  ✔  Copied as new habit: " + copyName);
                        } else {
                            System.out.println("  ✘  Habit not found.");
                        }
                    }
                    break;

                case "0":
                    running = false;
                    System.out.println("\n  Goodbye, " + userName + "! Stay consistent! 💪");
                    break;

                default:
                    System.out.println("  ⚠  Invalid option. Please try again.");
            }

            System.out.println(); 
        }

        scanner.close();
    }

    private static void printMenu() {
        System.out.println("┌──────────────────────────────┐");
        System.out.println("│           MENU               │");
        System.out.println("├──────────────────────────────┤");
        System.out.println("│  1. Add Habit                │");
        System.out.println("│  2. Remove Habit             │");
        System.out.println("│  3. Mark Habit Done          │");
        System.out.println("│  4. View All Habits          │");
        System.out.println("│  5. View Habit Logs          │");
        System.out.println("│  6. View Streak              │");
        System.out.println("│  7. Edit Habit Name          │");
        System.out.println("│  8. Copy a Habit             │");
        System.out.println("│  0. Exit                     │");
        System.out.println("└──────────────────────────────┘");
    }
    private static int parseId(String input) {
        try {
            return Integer.parseInt(input.trim());
        } catch (NumberFormatException e) {
            System.out.println("  ⚠  Invalid ID. Please enter a number.");
            return -1;
        }
    }
}