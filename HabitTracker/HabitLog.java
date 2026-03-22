public class HabitLog {
    private String date;
    private boolean completed;
    public HabitLog(String date, boolean completed) {
        this.date = date;
        this.completed = completed;
    }
    public String getDate() {
        return date;
    }

    public boolean isCompleted() {
        return completed;
    }
    @Override
    public String toString() {
        return "  [" + (completed ? "✔" : "✘") + "] " + date;
    }
}