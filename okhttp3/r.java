package okhttp3;

import okio.j0;

public interface r extends Cloneable {
    void cancel();

    r clone();

    void enqueue(s arg1);

    D0 execute();

    boolean isCanceled();

    boolean isExecuted();

    w0 request();

    j0 timeout();
}

