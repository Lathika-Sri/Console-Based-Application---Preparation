public interface TrackerOperations {

    void addHabit(String name, String frequency);

    void removeHabit(int id);

    void markHabitDone(int id, String date);

    void viewAllHabits();

    void viewHabitLogs(int id);

    void viewStreak(int id);
}