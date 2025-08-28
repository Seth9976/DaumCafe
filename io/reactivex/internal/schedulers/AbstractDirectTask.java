package io.reactivex.internal.schedulers;

import G7.a;
import io.reactivex.disposables.b;
import io.reactivex.internal.functions.L;
import java.util.concurrent.Future;
import java.util.concurrent.FutureTask;
import java.util.concurrent.atomic.AtomicReference;

abstract class AbstractDirectTask extends AtomicReference implements a, b {
    protected static final FutureTask DISPOSED = null;
    protected static final FutureTask FINISHED = null;
    protected final Runnable runnable;
    protected Thread runner;
    private static final long serialVersionUID = 0x1924F211B909B42FL;

    static {
        AbstractDirectTask.FINISHED = new FutureTask(L.EMPTY_RUNNABLE, null);
        AbstractDirectTask.DISPOSED = new FutureTask(L.EMPTY_RUNNABLE, null);
    }

    public AbstractDirectTask(Runnable runnable0) {
        super();
        this.runnable = runnable0;
    }

    @Override  // io.reactivex.disposables.b
    public final void dispose() {
        Future future0 = (Future)this.get();
        if(future0 != AbstractDirectTask.FINISHED && (future0 != AbstractDirectTask.DISPOSED && this.compareAndSet(future0, AbstractDirectTask.DISPOSED) && future0 != null)) {
            future0.cancel(this.runner != Thread.currentThread());
        }
    }

    @Override  // G7.a
    public Runnable getWrappedRunnable() {
        return this.runnable;
    }

    @Override  // io.reactivex.disposables.b
    public final boolean isDisposed() {
        Future future0 = (Future)this.get();
        return future0 == AbstractDirectTask.FINISHED || future0 == AbstractDirectTask.DISPOSED;
    }

    public final void setFuture(Future future0) {
        do {
            Future future1 = (Future)this.get();
            if(future1 == AbstractDirectTask.FINISHED) {
                break;
            }
            if(future1 == AbstractDirectTask.DISPOSED) {
                future0.cancel(this.runner != Thread.currentThread());
                return;
            }
        }
        while(!this.compareAndSet(future1, future0));
    }
}

