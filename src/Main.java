import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import java.util.Scanner;
import java.util.UUID;

public class Main {
    // Simple CLI interface to interact with the StudyPlanner.
    public static void main(String[] args) {
        StudyPlanner planner = new StudyPlanner();
        Scanner sc = new Scanner(System.in);

        System.out.println("=== AI Study Planner (CLI) ===");
        System.out.println("Commands: add, list, done, plan, exit");
// add: Add a new task
// list: List all tasks
// done: Mark a task as completed by ID
// plan: Generate a weekly study plan
// exit: Quit the program
        while (true) {
            System.out.print("\n> ");
            String cmd = sc.nextLine().trim().toLowerCase();

            if (cmd.equals("add")) {
                System.out.print("Title: ");
                String title = sc.nextLine().trim();

                System.out.print("Course (e.g., Discrete): ");
                String course = sc.nextLine().trim();

                System.out.print("Estimated minutes: ");
                int mins = Integer.parseInt(sc.nextLine().trim());// In a real app, you'd want to handle invalid input more gracefully. For simplicity, we assume correct input here.

                System.out.print("Priority (1-5): ");
                int pr = Integer.parseInt(sc.nextLine().trim());

                System.out.print("Due date (YYYY-MM-DD): ");
                LocalDate due = LocalDate.parse(sc.nextLine().trim());

                String id = UUID.randomUUID().toString().substring(0, 8);
                planner.addTask(new Task(id, title, course, mins, pr, due));
                System.out.println("Added task with ID: " + id);

            } else if (cmd.equals("list")) {
                planner.listAll();

            } else if (cmd.equals("done")) {
                System.out.print("Task ID: ");
                String id = sc.nextLine().trim();
                System.out.println(planner.completeTask(id) ? "Marked complete." : "Task not found.");

            } else if (cmd.equals("plan")) {
                System.out.print("Week start (YYYY-MM-DD): ");
                LocalDate start = LocalDate.parse(sc.nextLine().trim());

                System.out.print("Daily minutes limit (e.g., 180): ");
                int limit = Integer.parseInt(sc.nextLine().trim());

                Map<LocalDate, List<Task>> plan = planner.generateWeeklyPlan(start, limit);
                System.out.println("\n=== Weekly Plan ===");
                for (var entry : plan.entrySet()) {
                    System.out.println("\n" + entry.getKey() + ":");
                    if (entry.getValue().isEmpty()) System.out.println("  (no scheduled tasks)");
                    for (Task t : entry.getValue()) System.out.println("  - " + t);
                }

            } else if (cmd.equals("exit")) {
                System.out.println("Bye!");
                break;

            } else {
                System.out.println("Unknown command. Try: add, list, done, plan, exit");
            }
        }
        sc.close();
    }
}
// This is a simple command-line interface to interact with the StudyPlanner.