package okio;

import java.io.Closeable;
import java.io.Flushable;

public interface e0 extends Closeable, Flushable {
    @Override
    void close();

    @Override
    void flush();

    j0 timeout();

    void write(l arg1, long arg2);
}

