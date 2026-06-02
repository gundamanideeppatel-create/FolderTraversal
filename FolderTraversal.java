import java.util.*;

public class FolderTraversal {

    static Map<String, List<String>> graph =
            new LinkedHashMap<>();

    static void BFS(String start) {

        Set<String> visited = new HashSet<>();
        Queue<String> queue = new LinkedList<>();

        visited.add(start);
        queue.add(start);

        System.out.println("\nBFS Traversal:");

        while (!queue.isEmpty()) {

            String node = queue.poll();

            System.out.print(node + " ");

            for (String neighbour : graph.get(node)) {

                if (!visited.contains(neighbour)) {

                    visited.add(neighbour);
                    queue.add(neighbour);
                }
            }
        }
    }

    static void DFS(String node,
                    Set<String> visited) {

        visited.add(node);

        System.out.print(node + " ");

        for (String neighbour : graph.get(node)) {

            if (!visited.contains(neighbour))
                DFS(neighbour, visited);
        }
    }

    public static void main(String[] args) {

        graph.put("Events",
                Arrays.asList(
                        "Technical",
                        "Cultural",
                        "Sports"));

        graph.put("Technical",
                Collections.emptyList());

        graph.put("Cultural",
                Collections.emptyList());

        graph.put("Sports",
                Arrays.asList(
                        "Workshops",
                        "Seminars"));

        graph.put("Workshops",
                Collections.emptyList());

        graph.put("Seminars",
                Collections.emptyList());

        System.out.println("=================================");
        System.out.println("EventSphere Category Traversal");
        System.out.println("=================================");

        BFS("Events");

        System.out.println("\n\nDFS Traversal:");
        DFS("Events", new HashSet<>());

        System.out.println("\n\nTraversal Completed");
    }
}