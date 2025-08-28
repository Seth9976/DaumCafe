package io.reactivex.internal.schedulers;

import F7.a;
import G7.j;
import io.reactivex.disposables.b;
import io.reactivex.internal.disposables.EmptyDisposable;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import v7.L;
import v7.M;

public final class i extends M {
    public final boolean d;
    public final Executor e;
    public static final M f;

    static {
        i.f = j.single();
    }

    public i(Executor executor0, boolean z) {
        super();
        this.e = executor0;
        this.d = z;
    }

    @Override  // v7.M
    public L createWorker() {
        return new h(this.e, this.d);
    }

    @Override  // v7.M
    public b scheduleDirect(Runnable runnable0) {
        Executor executor0 = this.e;
        Runnable runnable1 = a.onSchedule(runnable0);
        try {
            if(executor0 instanceof ExecutorService) {
                b b0 = new ScheduledDirectTask(runnable1);
                ((AbstractDirectTask)b0).setFuture(((ExecutorService)executor0).submit(((Callable)b0)));
                return b0;
            }
            if(this.d) {
                b b1 = new ExecutorScheduler.ExecutorWorker.InterruptibleRunnable(runnable1, null);
                executor0.execute(((Runnable)b1));
                return b1;
            }
            b b2 = new ExecutorScheduler.ExecutorWorker.BooleanRunnable(runnable1);
            executor0.execute(((Runnable)b2));
            return b2;
        }
        catch(RejectedExecutionException rejectedExecutionException0) {
        }
        a.onError(rejectedExecutionException0);
        return EmptyDisposable.INSTANCE;
    }

    @Override  // v7.M
    public b scheduleDirect(Runnable runnable0, long v, TimeUnit timeUnit0) {
        Runnable runnable1 = a.onSchedule(runnable0);
        Executor executor0 = this.e;
        if(executor0 instanceof ScheduledExecutorService) {
            try {
                b b0 = new ScheduledDirectTask(runnable1);
                ((AbstractDirectTask)b0).setFuture(((ScheduledExecutorService)executor0).schedule(((Callable)b0), v, timeUnit0));
                return b0;
            }
            catch(RejectedExecutionException rejectedExecutionException0) {
                a.onError(rejectedExecutionException0);
                return EmptyDisposable.INSTANCE;
            }
        }
        b b1 = new ExecutorScheduler.DelayedRunnable(runnable1);
        f f0 = new f(this, ((ExecutorScheduler.DelayedRunnable)b1));
        b b2 = i.f.scheduleDirect(f0, v, timeUnit0);
        b1.timed.replace(b2);
        return b1;
    }

    @Override  // v7.M
    public b schedulePeriodicallyDirect(Runnable runnable0, long v, long v1, TimeUnit timeUnit0) {
        Executor executor0 = this.e;
        if(executor0 instanceof ScheduledExecutorService) {
            Runnable runnable1 = a.onSchedule(runnable0);
            try {
                b b0 = new ScheduledDirectPeriodicTask(runnable1);
                ((AbstractDirectTask)b0).setFuture(((ScheduledExecutorService)executor0).scheduleAtFixedRate(((Runnable)b0), v, v1, timeUnit0));
                return b0;
            }
            catch(RejectedExecutionException rejectedExecutionException0) {
                a.onError(rejectedExecutionException0);
                return EmptyDisposable.INSTANCE;
            }
        }
        return super.schedulePeriodicallyDirect(runnable0, v, v1, timeUnit0);
    }
}

