package io.reactivex.internal.schedulers;

import B7.a;
import io.reactivex.disposables.b;
import io.reactivex.internal.disposables.EmptyDisposable;
import java.util.concurrent.Callable;
import java.util.concurrent.Future;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import v7.L;

public class r extends L {
    public final ScheduledExecutorService b;
    public volatile boolean c;

    public r(ThreadFactory threadFactory0) {
        super();
        this.b = y.create(threadFactory0);
    }

    @Override  // v7.L
    public void dispose() {
        if(!this.c) {
            this.c = true;
            this.b.shutdownNow();
        }
    }

    @Override  // v7.L
    public boolean isDisposed() {
        return this.c;
    }

    @Override  // v7.L
    public b schedule(Runnable runnable0) {
        return this.schedule(runnable0, 0L, null);
    }

    @Override  // v7.L
    public b schedule(Runnable runnable0, long v, TimeUnit timeUnit0) {
        return this.c ? EmptyDisposable.INSTANCE : this.scheduleActual(runnable0, v, timeUnit0, null);
    }

    public ScheduledRunnable scheduleActual(Runnable runnable0, long v, TimeUnit timeUnit0, a a0) {
        ScheduledRunnable scheduledRunnable0 = new ScheduledRunnable(F7.a.onSchedule(runnable0), a0);
        if(a0 != null && !a0.add(scheduledRunnable0)) {
            return scheduledRunnable0;
        }
        try {
            ScheduledExecutorService scheduledExecutorService0 = this.b;
            Future future0 = Long.compare(v, 0L) <= 0 ? scheduledExecutorService0.submit(scheduledRunnable0) : scheduledExecutorService0.schedule(scheduledRunnable0, v, timeUnit0);
            scheduledRunnable0.setFuture(future0);
            return scheduledRunnable0;
        label_11:
            if(a0 != null) {
                goto label_12;
            }
            goto label_13;
        }
        catch(RejectedExecutionException rejectedExecutionException0) {
            goto label_11;
        }
    label_12:
        a0.remove(scheduledRunnable0);
    label_13:
        F7.a.onError(rejectedExecutionException0);
        return scheduledRunnable0;
    }

    public b scheduleDirect(Runnable runnable0, long v, TimeUnit timeUnit0) {
        b b0 = new ScheduledDirectTask(F7.a.onSchedule(runnable0));
        ScheduledExecutorService scheduledExecutorService0 = this.b;
        try {
            Future future0 = Long.compare(v, 0L) <= 0 ? scheduledExecutorService0.submit(((Callable)b0)) : scheduledExecutorService0.schedule(((Callable)b0), v, timeUnit0);
            ((AbstractDirectTask)b0).setFuture(future0);
            return b0;
        }
        catch(RejectedExecutionException rejectedExecutionException0) {
        }
        F7.a.onError(rejectedExecutionException0);
        return EmptyDisposable.INSTANCE;
    }

    public b schedulePeriodicallyDirect(Runnable runnable0, long v, long v1, TimeUnit timeUnit0) {
        Runnable runnable1 = F7.a.onSchedule(runnable0);
        if(v1 <= 0L) {
            ScheduledExecutorService scheduledExecutorService0 = this.b;
            b b0 = new l(runnable1, scheduledExecutorService0);
            try {
                Future future0 = v <= 0L ? scheduledExecutorService0.submit(((Callable)b0)) : scheduledExecutorService0.schedule(((Callable)b0), v, timeUnit0);
                ((l)b0).a(future0);
                return b0;
            }
            catch(RejectedExecutionException rejectedExecutionException0) {
            }
            F7.a.onError(rejectedExecutionException0);
            return EmptyDisposable.INSTANCE;
        }
        b b1 = new ScheduledDirectPeriodicTask(runnable1);
        try {
            ((AbstractDirectTask)b1).setFuture(this.b.scheduleAtFixedRate(((Runnable)b1), v, v1, timeUnit0));
            return b1;
        }
        catch(RejectedExecutionException rejectedExecutionException1) {
            F7.a.onError(rejectedExecutionException1);
            return EmptyDisposable.INSTANCE;
        }
    }

    public void shutdown() {
        if(!this.c) {
            this.c = true;
            this.b.shutdown();
        }
    }
}

