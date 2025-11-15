import java.util.*;
public class Q5 {

    // Method to implement Dijkstra's Shortest Path algorithm
    public static void dijkstra(int[][] graph, int startVertex) {
        int n = graph.length; // Number of vertices in the graph

        // Array to store the minimum distance from the start vertex to each vertex
        int[] dist = new int[n];

        // A priority queue to store vertices that are being processed, with their distance from the start vertex
        PriorityQueue<Vertex> pq = new PriorityQueue<>(Comparator.comparingInt(v -> v.distance));

        // Initialize the distance array with a large value (infinity) except for the start vertex
        Arrays.fill(dist, Integer.MAX_VALUE);
        dist[startVertex] = 0;

        // Add the start vertex to the priority queue with distance 0
        pq.add(new Vertex(startVertex, 0));

        while (!pq.isEmpty()) {
            // Extract the vertex with the smallest distance from the priority queue
            Vertex current = pq.poll();

            int u = current.vertex; // Current vertex
            int currentDist = current.distance; // Distance of the current vertex from the start vertex

            // If the current distance is greater than the stored distance, we already found a shorter path
            if (currentDist > dist[u]) {
                continue;
            }

            // Explore all adjacent vertices of the current vertex
            for (int v = 0; v < n; v++) {
                if (graph[u][v] != 0) { // If there is an edge between u and v
                    int newDist = currentDist + graph[u][v]; // Calculate the new distance to vertex v

                    // If the new calculated distance is shorter, update the distance and add vertex v to the priority queue
                    if (newDist < dist[v]) {
                        dist[v] = newDist;
                        pq.add(new Vertex(v, dist[v]));
                    }
                }
            }
        }

        // Output the shortest distance from the start vertex to all other vertices
        System.out.println("Shortest distances from vertex " + startVertex + ":");
        for (int i = 0; i < n; i++) {
            System.out.println("Vertex " + i + " -> Distance: " + dist[i]);
        }
    }

    // Helper class to represent a vertex in the priority queue, storing the vertex index and its distance
    static class Vertex {
        int vertex;
        int distance;

        public Vertex(int vertex, int distance) {
            this.vertex = vertex;
            this.distance = distance;
        }
    }

    public static void main(String[] args) {
        // Example: Graph represented as an adjacency matrix
        // 0 means no edge between two vertices
        int[][] graph = {
                {0, 4, 0, 0, 0, 0},
                {4, 0, 8, 0, 0, 0},
                {0, 8, 0, 7, 0, 4},
                {0, 0, 7, 0, 9, 14},
                {0, 0, 0, 9, 0, 10},
                {0, 0, 4, 14, 10, 0}
        };

        // Start vertex is 0
        dijkstra(graph, 0);
    }
}

