package n3;

import f3.E;
import f3.u;
import java.io.Closeable;

public interface d extends Closeable {
    int cleanUp();

    long getNextCallTime(E arg1);

    boolean hasPendingEventsFor(E arg1);

    Iterable loadActiveContexts();

    Iterable loadBatch(E arg1);

    m persist(E arg1, u arg2);

    void recordFailure(Iterable arg1);

    void recordNextCallTime(E arg1, long arg2);

    void recordSuccess(Iterable arg1);
}

