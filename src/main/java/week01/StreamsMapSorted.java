package week01;

import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class StreamsMapSorted {

    public static void main(String[] args) {

        record Task(int id, String title, String status, Integer userId) {}

        List<Task> tasks = List.of(
                new Task(1, "Fix login bug", "DONE", 1),
                new Task(2, "Write README", "TODO", 1),
                new Task(3, "Add tests", "TODO", 2),
                new Task(4, "Update docs", "TODO", null),
                new Task(5, "Deploy app", "DONE", 4)
        );

        System.out.println("====== 1 =======");
        // Print all titles in alphabetical order.
        tasks.stream()
                .map(Task::title) // 'Fix login bug', 'Write README', 'Add tests', 'Update docs', 'Deploy app'
                .sorted() // 'Add tests', 'Deploy app', 'Fix login bug', 'Update docs', 'Write README'
                .forEach(System.out::println); // same as above

        System.out.println("====== 2 =======");
        // Create a List<String> with the titles of "TODO" tasks, in alphabetical order, using collect. Then print the list.
        List<String> titles = tasks.stream()
                .filter(t -> t.status().equals("TODO")) // 3 TODO tasks
                .map(Task::title) // 'Write README', 'Add tests', 'Update docs'
                .sorted() // 'Add tests', 'Update docs', 'Write README'
                .collect(Collectors.toList());
        // ['Add tests', 'Update docs', 'Write README']

        titles.forEach(System.out::println); // 'Add tests', 'Update docs', 'Write README'

        System.out.println("====== 3 =======");
        // Print titles sorted by id, from highest to lowest.
        tasks.stream()
                .sorted(Comparator.comparing(Task::id).reversed())
                .map(Task::title)
                .forEach(System.out::println);
        // Deploy app, Update docs, Add tests, Write README, Fix login bug

        // Title of the first task of user 2,
        // or "No task" if there is none.
        System.out.println("====== 4.1 =======");
        String title = tasks.stream()
                .filter(t -> t.userId() != null && t.userId() == 2) // null check first to avoid NPE (unboxing)
                .map(Task::title)
                .findFirst()
                .orElse("No task");

        System.out.println(title); // Add tests

        // Same query with user 3 (Luca), who has no tasks.
        System.out.println("====== 4.2 =======");
        String title2 = tasks.stream()
                .filter(t -> t.userId() != null && t.userId() == 3)
                .map(Task::title)
                .findFirst()
                .orElse("No task");

        System.out.println(title2); // No task
    }
}