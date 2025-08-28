package io.reactivex.internal.schedulers;

import io.reactivex.disposables.b;
import java.util.concurrent.TimeUnit;
import v7.L;

public final class j extends L {
    @Override  // v7.L
    public void dispose() {
    }

    @Override  // v7.L
    public boolean isDisposed() {
        return false;
    }

    @Override  // v7.L
    public b schedule(Runnable runnable0) {
        runnable0.run();
        return k.e;
    }

    @Override  // v7.L
    public b schedule(Runnable runnable0, long v, TimeUnit timeUnit0) {
        throw new UnsupportedOperationException("This scheduler doesn\'t support delayed execution");
    }

    @Override  // v7.L
    public b schedulePeriodically(Runnable runnable0, long v, long v1, TimeUnit timeUnit0) {
        throw new UnsupportedOperationException("This scheduler doesn\'t support periodic execution");
    }
}

