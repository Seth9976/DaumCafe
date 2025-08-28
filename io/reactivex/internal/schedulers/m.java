package io.reactivex.internal.schedulers;

import io.reactivex.disposables.a;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;

public final class m implements Runnable {
    public final long b;
    public final ConcurrentLinkedQueue c;
    public final a d;
    public final ScheduledExecutorService e;
    public final ScheduledFuture f;
    public final ThreadFactory g;

    public m(long v, TimeUnit timeUnit0, ThreadFactory threadFactory0) {
        super();
        ScheduledFuture scheduledFuture0;
        ScheduledExecutorService scheduledExecutorService0;
        long v1 = timeUnit0 == null ? 0L : timeUnit0.toNanos(v);
        this.b = v1;
        this.c = new ConcurrentLinkedQueue();
        this.d = new a();
        this.g = threadFactory0;
        if(timeUnit0 == null) {
            scheduledExecutorService0 = null;
            scheduledFuture0 = null;
        }
        else {
            scheduledExecutorService0 = Executors.newScheduledThreadPool(1, p.g);
            scheduledFuture0 = scheduledExecutorService0.scheduleWithFixedDelay(this, v1, v1, TimeUnit.NANOSECONDS);
        }
        this.e = scheduledExecutorService0;
        this.f = scheduledFuture0;
    }

    public final void a() {
        this.d.dispose();
        ScheduledFuture scheduledFuture0 = this.f;
        if(scheduledFuture0 != null) {
            scheduledFuture0.cancel(true);
        }
        ScheduledExecutorService scheduledExecutorService0 = this.e;
        if(scheduledExecutorService0 != null) {
            scheduledExecutorService0.shutdownNow();
        }
    }

    @Override
    public void run() {
        ConcurrentLinkedQueue concurrentLinkedQueue0 = this.c;
        if(!concurrentLinkedQueue0.isEmpty()) {
            long v = System.nanoTime();
            for(Object object0: concurrentLinkedQueue0) {
                o o0 = (o)object0;
                if(o0.getExpirationTime() > v) {
                    break;
                }
                if(concurrentLinkedQueue0.remove(o0)) {
                    this.d.remove(o0);
                }
            }
        }
    }
}

