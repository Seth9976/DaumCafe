package io.reactivex.internal.schedulers;

import G7.a;
import io.reactivex.disposables.b;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.SequentialDisposable;
import io.reactivex.internal.functions.L;
import java.util.concurrent.atomic.AtomicReference;

final class ExecutorScheduler.DelayedRunnable extends AtomicReference implements a, b, Runnable {
    final SequentialDisposable direct;
    private static final long serialVersionUID = -4101336210206799084L;
    final SequentialDisposable timed;

    public ExecutorScheduler.DelayedRunnable(Runnable runnable0) {
        super(runnable0);
        this.timed = new SequentialDisposable();
        this.direct = new SequentialDisposable();
    }

    @Override  // io.reactivex.disposables.b
    public void dispose() {
        if(this.getAndSet(null) != null) {
            this.timed.dispose();
            this.direct.dispose();
        }
    }

    @Override  // G7.a
    public Runnable getWrappedRunnable() {
        Runnable runnable0 = (Runnable)this.get();
        return runnable0 == null ? L.EMPTY_RUNNABLE : runnable0;
    }

    @Override  // io.reactivex.disposables.b
    public boolean isDisposed() {
        return this.get() == null;
    }

    @Override
    public void run() {
        Runnable runnable0 = (Runnable)this.get();
        if(runnable0 != null) {
            try {
                runnable0.run();
            }
            catch(Throwable throwable0) {
                this.lazySet(null);
                this.timed.lazySet(DisposableHelper.DISPOSED);
                this.direct.lazySet(DisposableHelper.DISPOSED);
                throw throwable0;
            }
            this.lazySet(null);
            this.timed.lazySet(DisposableHelper.DISPOSED);
            this.direct.lazySet(DisposableHelper.DISPOSED);
        }
    }
}

