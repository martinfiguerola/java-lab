package week01;

import java.util.*;

public class CollectionsBasics {

    public static void main(String[] args) {

        record Task(int id, String title, String status, Integer userId, int hours) {}

        List<Task> tasks = List.of(
                new Task(1, "Fix login bug", "DONE", 1, 3),
                new Task(2, "Write README", "TODO", 1, 1),
                new Task(3, "Add tests", "TODO", 2, 5),
                new Task(4, "Update docs", "TODO", null, 2),
                new Task(5, "Deploy app", "DONE", 4, 4)
        );

        // 1. Create a Set<String> with the distinct task statuses and print it.
        Set<String> statuses = new HashSet<>();

        for ( int i = 0; i < tasks.size(); i++) {

            statuses.add(tasks.get(i).status());
        }

        for (String s : statuses) {
            System.out.println(s);
        }

        // Expected (order not guaranteed with HashSet):
        // DONE
        // TODO

        // 2. Create a Map<String, Integer> with total hours per status and print it.

        Map<String, Integer> hoursByStatus = new HashMap<>();

        for (Task t : tasks) {

            hoursByStatus.put(t.status(), hoursByStatus.getOrDefault(t.status(), 0) + t.hours());
        }

        System.out.println(hoursByStatus);

        // Expected (order not guaranteed with HashMap): {DONE=7, TODO=8}


        // 3. What happens with this line? Why?
        // tasks.add(new Task(6, "New", "TODO", 1, 2));
        // It compiles, but throws UnsupportedOperationException
        // List.of() creates an immutable list.


    }

}
