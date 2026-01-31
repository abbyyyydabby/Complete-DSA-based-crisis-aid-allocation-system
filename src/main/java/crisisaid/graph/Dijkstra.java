package crisisaid.graph;

import java.util.*;

public final class Dijkstra {

    private Dijkstra() {
        // utility class
    }

    public static int shortestPath(Graph g, String start, String end) {

        Map<String, Integer> dist = new HashMap<>();
        PriorityQueue<String> pq =
                new PriorityQueue<>(Comparator.comparingInt(dist::get));

        dist.put(start, 0);
        pq.add(start);

        while (!pq.isEmpty()) {
            String cur = pq.poll();

            if (cur.equals(end)) {
                return dist.get(cur);
            }

            for (Graph.Edge e : g.neighbors(cur)) {
                int newDist = dist.get(cur) + e.getWeight();

                if (newDist < dist.getOrDefault(e.getTo(), Integer.MAX_VALUE)) {
                    dist.put(e.getTo(), newDist);
                    pq.add(e.getTo());
                }
            }
        }
        return Integer.MAX_VALUE;
    }
}
