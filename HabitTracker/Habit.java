import java.util.ArrayList;
import java.util.List;

public class Habit {
    private int id;
    private String name;
    private String frequency;
    private List<HabitLog> logs;

    public Habit(int id, String name, String frequency) {
        this.id = id;
        this.name = name;
        this.frequency = frequency;
        this.logs = new ArrayList<>();
    }

    public Habit(Habit other) {
        this.id = other.id;
        this.name = other.name;
        this.frequency = other.frequency;
        this.logs = new ArrayList<>(other.logs);
    }

    public void markDone(String date) {
        for (HabitLog log : logs) {
            if (log.getDate().equals(date)) {
                System.out.println("Already marked for " + date);
                return;
            }
        }
        logs.add(new HabitLog(date, true));
        System.out.println("Habit '" + name + "' marked done on " + date);
    }

    public int getStreak() {
        int streak = 0;
        for (HabitLog log : logs) {
            if (log.isCompleted()) streak++;
        }
        return streak;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getFrequency() {
        return frequency;
    }

    public void setFrequency(String frequency) {   
        this.frequency = frequency;                
    }

    public List<HabitLog> getLogs() {
        return logs;
    }

    @Override
    public String toString() {
        return String.format("  [ID: %d] %-20s | Frequency: %-8s | Streak: %d day(s)",
                id, name, frequency, getStreak());
    }
}