package crisisaid.utils;

public class Timer {

    private long startTime;

    public void start() {
        startTime = System.nanoTime();
    }

    public long stop() {
        return System.nanoTime() - startTime;
    }

    public static String formatNanos(long nanos) {
        return nanos + " ns (" + (nanos / 1_000_000.0) + " ms)";
    }
}
