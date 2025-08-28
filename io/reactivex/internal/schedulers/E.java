package io.reactivex.internal.schedulers;

import io.reactivex.disposables.b;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;

public final class e implements Future {
    public final b b;

    public e(b b0) {
        super();
        this.b = b0;
    }

    @Override
    public boolean cancel(boolean z) {
        this.b.dispose();
        return false;
    }

    @Override
    public Object get() {
        return null;
    }

    @Override
    public Object get(long v, TimeUnit timeUnit0) {
        return null;
    }

    @Override
    public boolean isCancelled() {
        return false;
    }

    @Override
    public boolean isDone() {
        return false;
    }
}

