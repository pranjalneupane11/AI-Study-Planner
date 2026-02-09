import java.time.LocalDate;
import java.util.*;
// Core logic for managing tasks and generating study plans.
public class StudyPlanner {
    private final ArrayList<Task> tasks = new ArrayList<>();
    private final HashMap<String, Task> byId = new HashMap<>();
// Adds a new task to the planner.
    public void addTask(Task task) {
        tasks.add(task);
        byId.put(task.getId(), task);
    }
// Marks a task as completed by its ID. Returns true if successful, false if not found.
    public boolean completeTask(String id) {
        Task t = byId.get(id);
        if (t == null) return false;
        t.markCompleted();
        return true;
    }
// Lists all tasks in the planner.
    public void listAll() {
        if (tasks.isEmpty()) {
            System.out.println("No tasks yet.");
            return;
        }
        tasks.forEach(System.out::println);
    }

    // Generates a weekly plan: picks tasks due soon/high priority first, splits into daily buckets.
    public Map<LocalDate, List<Task>> generateWeeklyPlan(LocalDate weekStart, int dailyMinutesLimit) {
        LocalDate weekEnd = weekStart.plusDays(6);

        List<Task> candidates = new ArrayList<>();
        for (Task t : tasks) {
            if (!t.isCompleted() && ( !t.getDueDate().isAfter(weekEnd) )) {
                candidates.add(t);
            }
        }

        candidates.sort((a, b) -> {
            // earlier due date first
            int cmp = a.getDueDate().compareTo(b.getDueDate());
            if (cmp != 0) return cmp;
            // higher priority first
            cmp = Integer.compare(b.getPriority(), a.getPriority());
            if (cmp != 0) return cmp;
            // shorter tasks first
            return Integer.compare(a.getEstimatedMinutes(), b.getEstimatedMinutes());
        });

        Map<LocalDate, List<Task>> plan = new LinkedHashMap<>();
        Map<LocalDate, Integer> usedMinutes = new HashMap<>();

        for (int i = 0; i < 7; i++) {
            LocalDate day = weekStart.plusDays(i);
            plan.put(day, new ArrayList<>());
            usedMinutes.put(day, 0);
        }

        for (Task t : candidates) {
            // Try schedule on or before due date, earliest day possible
            boolean placed = false;
            for (int i = 0; i < 7; i++) {
                LocalDate day = weekStart.plusDays(i);
                if (day.isAfter(t.getDueDate())) continue;

                int used = usedMinutes.get(day);
                if (used + t.getEstimatedMinutes() <= dailyMinutesLimit) {
                    plan.get(day).add(t);
                    usedMinutes.put(day, used + t.getEstimatedMinutes());
                    placed = true;
                    break;
                }
            }
            // If not placed, ignore (means plan is full)
            if (!placed) {
                // Optional: could print warning
            }
        }

        return plan;
    }
}
