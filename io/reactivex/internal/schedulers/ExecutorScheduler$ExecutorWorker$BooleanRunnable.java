package io.reactivex.internal.schedulers;

import io.reactivex.disposables.b;
import java.util.concurrent.atomic.AtomicBoolean;

final class ExecutorScheduler.ExecutorWorker.BooleanRunnable extends AtomicBoolean implements b, Runnable {
    final Runnable actual;
    private static final long serialVersionUID = 0xDE657A0F3A4D2514L;

    public ExecutorScheduler.ExecutorWorker.BooleanRunnable(Runnable runnable0) {
        super();
        this.actual = runnable0;
    }

    @Override  // io.reactivex.disposables.b
    public void dispose() {
        this.lazySet(true);
    }

    @Override  // io.reactivex.disposables.b
    public boolean isDisposed() {
        return this.get();
    }

    @Override
    public void run() {
        if(this.get()) {
            return;
        }
        try {
            this.actual.run();
        }
        catch(Throwable throwable0) {
            this.lazySet(true);
            throw throwable0;
        }
        this.lazySet(true);
    }
}

