package coil.disk;

import kotlin.f;
import okio.V;

public interface b {
    void abort();

    void commit();

    @f
    c commitAndGet();

    c commitAndOpenSnapshot();

    V getData();

    V getMetadata();
}

