package crisisaid.service;

import crisisaid.model.AidRequest;
import crisisaid.priority.AidPriorityQueue;
import crisisaid.graph.*;
import crisisaid.cache.LRUCache;

import java.util.logging.Logger;

public class CrisisEngine {

    private static final Logger logger =
            Logger.getLogger(CrisisEngine.class.getName());

    private final AidPriorityQueue queue = new AidPriorityQueue();
    private final Graph graph = new Graph();
    private final LRUCache<String, Integer> routeCache = new LRUCache<>(5);

    public CrisisEngine() {
        graph.addEdge("A", "B", 5);
        graph.addEdge("B", "C", 4);
        graph.addEdge("A", "C", 12);
    }

    public void submit(AidRequest r) {
        queue.add(r);
    }

    public void process() {
    while (!queue.isEmpty()) {

        // Step 1: age all waiting requests (fairness)
        queue.ageRequests();

        // Step 2: pick the highest-priority request
        AidRequest r = queue.poll();

        int cost = routeCache.computeIfAbsent(
                r.getRegion(),
                region -> Dijkstra.shortestPath(graph, "A", region)
        );

        logger.info(() -> String.format(
                "Dispatching aid to %s | Region: %s | Route Cost: %d | Priority: %d",
                r.getId(),
                r.getRegion(),
                cost,
                r.priorityScore()
        ));
    }
}

}
