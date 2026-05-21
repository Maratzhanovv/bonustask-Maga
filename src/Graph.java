import java.util.ArrayList;
import java.util.Arrays;

public class Graph {
    int size;
    ArrayList<Edge>[] graph;

    public Graph(int size) {
        this.size = size;
        graph = new ArrayList[size];

        for (int i = 0; i < size; i++) {
            graph[i] = new ArrayList<>();
        }
    }

    public void addEdge(int from, int to, int weight) {
        graph[from].add(new Edge(to, weight));
    }

    public void dijkstra(int start) {
        int[] dist = new int[size];
        boolean[] visited = new boolean[size];

        Arrays.fill(dist, 999999);
        dist[start] = 0;

        for (int i = 0; i < size; i++) {
            int v = -1;

            for (int j = 0; j < size; j++) {
                if (!visited[j] && (v == -1 || dist[j] < dist[v])) {
                    v = j;
                }
            }

            if (v == -1 || dist[v] == 999999) {
                break;
            }

            visited[v] = true;

            for (Edge edge : graph[v]) {
                if (dist[v] + edge.weight < dist[edge.to]) {
                    dist[edge.to] = dist[v] + edge.weight;
                }
            }
        }

        System.out.println("Dijkstra result from vertex " + start + ":");

        for (int i = 0; i < size; i++) {
            if (dist[i] == 999999) {
                System.out.println("To " + i + " = unreachable");
            } else {
                System.out.println("To " + i + " = " + dist[i]);
            }
        }
    }
}