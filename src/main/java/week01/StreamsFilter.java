package week01;

import java.util.List;

public class StreamsFilter {

    public static void main(String[] args) {

        record Task(int id, String title, String status, Integer userId) {}

        List<Task> tasks = List.of(
                new Task(1, "Fix login bug", "DONE", 1),
                new Task(2, "Write README", "TODO", 1),
                new Task(3, "Add tests", "TODO", 2),
                new Task(4, "Update docs", "TODO", null),
                new Task(5, "Deploy app", "DONE", 4)
        );

        // {"Write README", "Add tests", "Update docs"}
        tasks.stream()
                .filter(t -> t.status().equals("TODO"))
                .forEach(t -> System.out.println(t.title()));

        // { "Update docs" }
        tasks.stream()
                .filter(t -> t.userId() == null)
                .forEach(t -> System.out.println(t.title()));

        // { "Write README" }
        tasks.stream()
                .filter(t -> t.status().equals("TODO") && t.userId() != null && t.userId() == 1)
                .forEach(t -> System.out.println(t.title()));

    }
}
