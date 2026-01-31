package crisisaid.graph;

import java.util.*;

public class Graph {

    private final Map<String, List<Edge>> adj = new HashMap<>();

    public void addEdge(String from, String to, int weight) {
        adj.computeIfAbsent(from, k -> new ArrayList<>()).add(new Edge(to, weight));
        adj.computeIfAbsent(to, k -> new ArrayList<>()).add(new Edge(from, weight));
    }

    public List<Edge> neighbors(String node) {
        return adj.getOrDefault(node, List.of());
    }

    public static class Edge {
        private final String to;
        private final int weight;

        public Edge(String to, int weight) {
            this.to = to;
            this.weight = weight;
        }

        public String getTo() {
            return to;
        }

        public int getWeight() {
            return weight;
        }
    }
}
