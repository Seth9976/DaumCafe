package io.reactivex.internal.schedulers;

import io.reactivex.disposables.b;
import io.reactivex.internal.disposables.SequentialDisposable;

public final class g implements Runnable {
    public final SequentialDisposable b;
    public final Runnable c;
    public final h d;

    public g(h h0, SequentialDisposable sequentialDisposable0, Runnable runnable0) {
        super();
        this.d = h0;
        this.b = sequentialDisposable0;
        this.c = runnable0;
    }

    @Override
    public void run() {
        b b0 = this.d.schedule(this.c);
        this.b.replace(b0);
    }
}

