import java.util.HashMap;
import java.util.List;
public class HabitTracker implements TrackerOperations {

    private User user;
    private int idCounter;  

    public HabitTracker(User user) {
        this.user = user;
        this.idCounter = 1;
    }
    @Override
    public void addHabit(String name, String frequency) {
        Habit habit = new Habit(idCounter++, name, frequency);
        user.addHabit(habit);
    }

    @Override
    public void removeHabit(int id) {
        user.removeHabit(id);
    }
    @Override
    public void markHabitDone(int id, String date) {
        Habit habit = user.getHabit(id);
        if (habit == null) {
            System.out.println("  ✘  No habit found with ID " + id);
            return;
        }
        habit.markDone(date);
    }
    @Override
    public void viewAllHabits() {
        HashMap<Integer, Habit> habits = user.getHabits();
        if (habits.isEmpty()) {
            System.out.println("  No habits found. Start by adding one!");
            return;
        }
        System.out.println("\n  === Habits for " + user.getName() + " ===");
        for (Habit h : habits.values()) {
            System.out.println(h);  
        }
    }

    @Override
    public void viewHabitLogs(int id) {
        Habit habit = user.getHabit(id);
        if (habit == null) {
            System.out.println(" No habit found with ID " + id);
            return;
        }
        List<HabitLog> logs = habit.getLogs();
        System.out.println("\n  === Logs for: " + habit.getName() + " ===");
        if (logs.isEmpty()) {
            System.out.println(" No logs yet. Mark it done first!");
        } else {
            for (HabitLog log : logs) {
                System.out.println(log);  
            }
        }
    }

    @Override
    public void viewStreak(int id) {
        Habit habit = user.getHabit(id);
        if (habit == null) {
            System.out.println(" No habit found with ID " + id);
            return;
        }
        System.out.println(" Streak for '" + habit.getName() + "': "
                + habit.getStreak() + " day(s)");
    }
    public void editHabitName(int id, String newName) {
        Habit habit = user.getHabit(id);
        if (habit == null) {
            System.out.println(" No habit found with ID " + id);
            return;
        }
        String oldName = habit.getName();
        habit.setName(newName);  
        System.out.println(" Habit renamed: '" + oldName + "' → '" + newName + "'");
    }

    public User getUser() { return user; }
}