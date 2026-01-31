package crisisaid;

import crisisaid.model.AidRequest;
import crisisaid.service.CrisisEngine;

public class Main {

    public static void main(String[] args) {

        // Initialize the crisis response engine
        CrisisEngine engine = new CrisisEngine();

        // ---- STRESS TEST: submit many requests ----
        for (int i = 0; i < 1000; i++) {
            engine.submit(new AidRequest(
                    "REQ" + i,
                    i % 2 == 0 ? "B" : "C",
                    5 + (i % 5),
                    3 + (i % 4)
            ));
        }

        // ---- Time measurement starts ----
        long start = System.nanoTime();

        engine.process();

        long end = System.nanoTime();
        // ---- Time measurement ends ----

        System.out.println("Time taken (ns): " + (end - start));
    }
}
