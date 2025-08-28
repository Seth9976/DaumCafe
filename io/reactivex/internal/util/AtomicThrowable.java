package io.reactivex.internal.util;

import java.util.concurrent.atomic.AtomicReference;

public final class AtomicThrowable extends AtomicReference {
    private static final long serialVersionUID = 3949248817947090603L;

    public AtomicThrowable() {
        super();
    }

    public boolean addThrowable(Throwable throwable0) {
        return h.addThrowable(this, throwable0);
    }

    public boolean isTerminated() {
        return this.get() == h.TERMINATED;
    }

    public Throwable terminate() {
        return h.terminate(this);
    }
}

