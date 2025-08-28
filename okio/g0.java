package okio;

import java.io.Closeable;

public interface g0 extends Closeable {
    @Override
    void close();

    long read(l arg1, long arg2);

    j0 timeout();
}

