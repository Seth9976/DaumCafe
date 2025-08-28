package kotlinx.coroutines;

import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicInteger;

public abstract class w1 {
    public static final A0 newFixedThreadPoolContext(int v, String s) {
        if(v < 1) {
            throw new IllegalArgumentException(("Expected at least one thread, but " + v + " specified").toString());
        }
        return C0.from(Executors.newScheduledThreadPool(v, new v1(v, s, new AtomicInteger())));
    }
}

