package crisisaid.model;

public class AidRequest {

    private final String id;
    private final String region;
    private final int severity;
    private final int vulnerability;
    private int waitingTime;

    public AidRequest(String id, String region, int severity, int vulnerability) {
        this.id = id;
        this.region = region;
        this.severity = severity;
        this.vulnerability = vulnerability;
        this.waitingTime = 0;
    }

    public String getId() {
        return id;
    }

    public String getRegion() {
        return region;
    }

    public int priorityScore() {
    return severity * 3 + vulnerability * 2 + waitingTime;
    }

    public void incrementWaitingTime() {
        this.waitingTime++;
    }
}
