package io.reactivex.internal.schedulers;

import io.reactivex.disposables.b;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.internal.disposables.SequentialDisposable;
import io.reactivex.internal.queue.a;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import v7.L;

public final class h extends L implements Runnable {
    public final boolean b;
    public final Executor c;
    public final a d;
    public volatile boolean e;
    public final AtomicInteger f;
    public final io.reactivex.disposables.a g;

    public h(Executor executor0, boolean z) {
        super();
        this.f = new AtomicInteger();
        this.g = new io.reactivex.disposables.a();
        this.c = executor0;
        this.d = new a();
        this.b = z;
    }

    @Override  // v7.L
    public void dispose() {
        if(!this.e) {
            this.e = true;
            this.g.dispose();
            if(this.f.getAndIncrement() == 0) {
                this.d.clear();
            }
        }
    }

    @Override  // v7.L
    public boolean isDisposed() {
        return this.e;
    }

    @Override
    public void run() {
        Runnable runnable0;
        a a0 = this.d;
        int v = 1;
        while(true) {
            if(this.e) {
                a0.clear();
                return;
            }
        label_5:
            runnable0 = (Runnable)a0.poll();
            if(runnable0 != null) {
                break;
            }
            if(this.e) {
                a0.clear();
                return;
            }
            v = this.f.addAndGet(-v);
            if(v != 0) {
                continue;
            }
            return;
        }
        runnable0.run();
        if(!this.e) {
            goto label_5;
        }
        a0.clear();
    }

    @Override  // v7.L
    public b schedule(Runnable runnable0) {
        b b0;
        if(this.e) {
            return EmptyDisposable.INSTANCE;
        }
        Runnable runnable1 = F7.a.onSchedule(runnable0);
        if(this.b) {
            b0 = new ExecutorScheduler.ExecutorWorker.InterruptibleRunnable(runnable1, this.g);
            this.g.add(b0);
        }
        else {
            b0 = new ExecutorScheduler.ExecutorWorker.BooleanRunnable(runnable1);
        }
        this.d.offer(b0);
        if(this.f.getAndIncrement() == 0) {
            try {
                this.c.execute(this);
                return b0;
            }
            catch(RejectedExecutionException rejectedExecutionException0) {
                this.e = true;
                this.d.clear();
                F7.a.onError(rejectedExecutionException0);
                return EmptyDisposable.INSTANCE;
            }
        }
        return b0;
    }

    @Override  // v7.L
    public b schedule(Runnable runnable0, long v, TimeUnit timeUnit0) {
        if(v <= 0L) {
            return this.schedule(runnable0);
        }
        if(this.e) {
            return EmptyDisposable.INSTANCE;
        }
        SequentialDisposable sequentialDisposable0 = new SequentialDisposable();
        b b0 = new SequentialDisposable(sequentialDisposable0);
        ScheduledRunnable scheduledRunnable0 = new ScheduledRunnable(new g(this, ((SequentialDisposable)b0), F7.a.onSchedule(runnable0)), this.g);
        this.g.add(scheduledRunnable0);
        Executor executor0 = this.c;
        if(executor0 instanceof ScheduledExecutorService) {
            try {
                scheduledRunnable0.setFuture(((ScheduledExecutorService)executor0).schedule(scheduledRunnable0, v, timeUnit0));
            }
            catch(RejectedExecutionException rejectedExecutionException0) {
                this.e = true;
                F7.a.onError(rejectedExecutionException0);
                return EmptyDisposable.INSTANCE;
            }
        }
        else {
            scheduledRunnable0.setFuture(new e(i.f.scheduleDirect(scheduledRunnable0, v, timeUnit0)));
        }
        sequentialDisposable0.replace(scheduledRunnable0);
        return b0;
    }
}

