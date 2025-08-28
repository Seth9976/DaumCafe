package io.reactivex.internal.schedulers;

import io.reactivex.disposables.b;

public final class f implements Runnable {
    public final ExecutorScheduler.DelayedRunnable b;
    public final i c;

    public f(i i0, ExecutorScheduler.DelayedRunnable executorScheduler$DelayedRunnable0) {
        super();
        this.c = i0;
        this.b = executorScheduler$DelayedRunnable0;
    }

    @Override
    public void run() {
        b b0 = this.c.scheduleDirect(this.b);
        this.b.direct.replace(b0);
    }
}

