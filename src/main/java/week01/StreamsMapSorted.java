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
        // Stampa tutti i titoli in ordine alfabetico.
        tasks.stream()
                .map(Task::title) // 'Fix login bug', 'Write README', 'Add tests', 'Update docs', 'Deploy app'
                .sorted() // 'Add tests', 'Deploy app', 'Fix login bug', 'Update docs', 'Write README'
                .forEach(System.out::println); // lo stesso

        System.out.println("====== 2 =======");
        // Crea una List<String> con i titoli dei task "TODO", in ordine alfabetico, usando collect. Poi stampa la lista.
        List<String> titles = tasks.stream()
                .filter(t -> t.status().equals("TODO")) //  3 Task TODO
                .map(Task::title)
                .sorted() //  'Add tests', 'Update docs', 'Write README'
                .collect(Collectors.toList());
        //  ['Add tests', 'Update docs', 'Write README']

        titles.forEach(System.out::println); //  'Add tests', 'Update docs', 'Write README'

        System.out.println("====== 3 =======");
        // Stampa i titoli ordinati per id dal più alto al più basso.
        tasks.stream()
                .sorted(Comparator.comparing(Task::id).reversed())
                .map(Task::title)
                .forEach(System.out::println);
        // Deploy app, Update docs, Add tests, Write README, Fix login bug

        // Il titolo del primo task dell'utente 2,
        // Oppure "No task".
        System.out.println("====== 4.1 =======");
        String title = tasks.stream()
                .filter(t -> t.userId() != null && t.userId() == 2)
                .map(Task::title)
                .findFirst()
                .orElse("No task");

        System.out.println(title); // Add tests

        // Poi prova con l'utente 3 (Luca)
        System.out.println("====== 4.2 =======");
        String title2 = tasks.stream()
                .filter(t -> t.userId() != null && t.userId() == 3)
                .map(Task::title)
                .findFirst()
                .orElse("No task");

        System.out.println(title2); // "No task"


    }
}
