import java.util.*;

public class Task3 {
    private final Map<String, List<String>> graph = new LinkedHashMap<>();
    private final Set<String> visited = new LinkedHashSet<>();

    public Task3() {
        graph.put("A", Arrays.asList("C", "B", "D"));
        graph.put("B", Arrays.asList("A", "C", "E", "G"));
        graph.put("C", Arrays.asList("A", "B", "D"));
        graph.put("D", Arrays.asList("C", "A"));
        graph.put("E", Arrays.asList("G", "F", "B"));
        graph.put("F", Arrays.asList("G", "E"));
        graph.put("G", Arrays.asList("F", "B"));
    }

    public static void run() {
        Task3 task = new Task3();

        System.out.print("DFS order: ");
        task.dfs("A");

        System.out.println();

        System.out.print("BFS order: ");
        task.bfs("A");

        System.out.println();
    }

    private void dfs(String start) {
        visited.add(start);
        System.out.print(start + " ");

        for (String neighbor : graph.get(start)) {
            if (!visited.contains(neighbor)) {
                dfs(neighbor);
            }
        }
    }

    private void bfs(String start) {
        Set<String> discovered = new LinkedHashSet<>();
        Queue<String> queue = new LinkedList<>();

        discovered.add(start);
        queue.add(start);

        while (!queue.isEmpty()) {
            String current = queue.poll();
            System.out.print(current + " ");

            for (String neighbor : graph.get(current)) {
                if (!discovered.contains(neighbor)) {
                    discovered.add(neighbor);
                    queue.add(neighbor);
                }
            }
        }
    }
}