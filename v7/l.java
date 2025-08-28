package v7;

import F7.a;
import io.reactivex.disposables.b;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.internal.disposables.SequentialDisposable;
import java.util.concurrent.TimeUnit;

public abstract class L implements b {
    public L() {
        super();
    }

    @Override  // io.reactivex.disposables.b
    public abstract void dispose();

    @Override  // io.reactivex.disposables.b
    public abstract boolean isDisposed();

    public long now(TimeUnit timeUnit0) {
        return M.b ? timeUnit0.convert(System.nanoTime(), TimeUnit.NANOSECONDS) : timeUnit0.convert(System.currentTimeMillis(), TimeUnit.MILLISECONDS);
    }

    public b schedule(Runnable runnable0) {
        return this.schedule(runnable0, 0L, TimeUnit.NANOSECONDS);
    }

    public abstract b schedule(Runnable arg1, long arg2, TimeUnit arg3);

    public b schedulePeriodically(Runnable runnable0, long v, long v1, TimeUnit timeUnit0) {
        SequentialDisposable sequentialDisposable0 = new SequentialDisposable();
        b b0 = new SequentialDisposable(sequentialDisposable0);
        Runnable runnable1 = a.onSchedule(runnable0);
        long v2 = timeUnit0.toNanos(v1);
        long v3 = this.now(TimeUnit.NANOSECONDS);
        b b1 = this.schedule(new K(this, timeUnit0.toNanos(v) + v3, runnable1, v3, ((SequentialDisposable)b0), v2), v, timeUnit0);
        if(b1 == EmptyDisposable.INSTANCE) {
            return b1;
        }
        sequentialDisposable0.replace(b1);
        return b0;
    }
}

