import java.util.*;

public class Task5 {
    private final Map<String, List<Edge>> graph = new LinkedHashMap<>();

    static class Edge {
        String target;
        int weight;

        Edge(String target, int weight) {
            this.target = target;
            this.weight = weight;
        }
    }

    static class Node {
        String city;
        int distance;

        Node(String city, int distance) {
            this.city = city;
            this.distance = distance;
        }
    }

    public Task5() {
        addEdge("Edinburgh", "Glasgow", 70);
        addEdge("Edinburgh", "Stirling", 50);
        addEdge("Edinburgh", "Perth", 100);
        addEdge("Glasgow", "Stirling", 50);
        addEdge("Stirling", "Perth", 40);
        addEdge("Perth", "Dundee", 60);
    }

    public static void run() {
        Task5 task = new Task5();
        task.dijkstra("Edinburgh", "Dundee");
    }

    private void addEdge(String from, String to, int weight) {
        graph.putIfAbsent(from, new ArrayList<>());
        graph.putIfAbsent(to, new ArrayList<>());

        graph.get(from).add(new Edge(to, weight));
        graph.get(to).add(new Edge(from, weight));
    }

    private void dijkstra(String source, String destination) {
        Map<String, Integer> distance = new HashMap<>();
        Map<String, String> previous = new HashMap<>();

        for (String city : graph.keySet()) {
            distance.put(city, Integer.MAX_VALUE);
        }

        distance.put(source, 0);

        PriorityQueue<Node> queue = new PriorityQueue<>(
                Comparator.comparingInt(node -> node.distance)
        );

        queue.add(new Node(source, 0));

        while (!queue.isEmpty()) {
            Node current = queue.poll();

            if (current.distance > distance.get(current.city)) {
                continue;
            }

            for (Edge edge : graph.get(current.city)) {
                int newDistance = distance.get(current.city) + edge.weight;

                if (newDistance < distance.get(edge.target)) {
                    distance.put(edge.target, newDistance);
                    previous.put(edge.target, current.city);
                    queue.add(new Node(edge.target, newDistance));
                }
            }
        }

        List<String> path = new ArrayList<>();
        String current = destination;

        while (current != null) {
            path.add(current);
            current = previous.get(current);
        }

        Collections.reverse(path);

        System.out.println("Shortest path: " + String.join(" -> ", path));
        System.out.println("Total distance: " + distance.get(destination));
    }
}