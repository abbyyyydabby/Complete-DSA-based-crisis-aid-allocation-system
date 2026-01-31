package crisisaid.priority;

import crisisaid.model.AidRequest;
import java.util.PriorityQueue;

public class AidPriorityQueue {

    private final PriorityQueue<AidRequest> pq =
            new PriorityQueue<>((a, b) -> b.priorityScore() - a.priorityScore());

    public void add(AidRequest r) {
        pq.add(r);
    }

    public AidRequest poll() {
        return pq.poll();
    }

    public boolean isEmpty() {
        return pq.isEmpty();
    }

    // ---- AGING LOGIC ----
    public void ageRequests() {
        for (AidRequest r : pq) {
            r.incrementWaitingTime();
        }
    }
}
