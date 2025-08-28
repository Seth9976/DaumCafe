package io.reactivex.internal.schedulers;

import io.reactivex.internal.functions.N;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
import v7.L;
import v7.M;

public final class d extends M implements v {
    public final ThreadFactory d;
    public final AtomicReference e;
    public static final b f;
    public static final RxThreadFactory g;
    public static final int h;
    public static final c i;

    static {
        d.h = Runtime.getRuntime().availableProcessors();
        c c0 = new c(new RxThreadFactory("RxComputationShutdown"));  // 初始化器: Lio/reactivex/internal/schedulers/r;-><init>(Ljava/util/concurrent/ThreadFactory;)V
        d.i = c0;
        c0.dispose();
        RxThreadFactory rxThreadFactory0 = new RxThreadFactory("RxComputationThreadPool", 5, true);
        d.g = rxThreadFactory0;
        b b0 = new b(rxThreadFactory0, 0);
        d.f = b0;
        b0.shutdown();
    }

    public d() {
        this(d.g);
    }

    public d(ThreadFactory threadFactory0) {
        super();
        this.d = threadFactory0;
        this.e = new AtomicReference(d.f);
        this.start();
    }

    @Override  // v7.M
    public L createWorker() {
        return new a(((b)this.e.get()).getEventLoop());
    }

    @Override  // io.reactivex.internal.schedulers.v
    public void createWorkers(int v, u u0) {
        N.verifyPositive(v, "number > 0 required");
        ((b)this.e.get()).createWorkers(v, u0);
    }

    @Override  // v7.M
    public io.reactivex.disposables.b scheduleDirect(Runnable runnable0, long v, TimeUnit timeUnit0) {
        return ((b)this.e.get()).getEventLoop().scheduleDirect(runnable0, v, timeUnit0);
    }

    @Override  // v7.M
    public io.reactivex.disposables.b schedulePeriodicallyDirect(Runnable runnable0, long v, long v1, TimeUnit timeUnit0) {
        return ((b)this.e.get()).getEventLoop().schedulePeriodicallyDirect(runnable0, v, v1, timeUnit0);
    }

    @Override  // v7.M
    public void shutdown() {
        while(true) {
            AtomicReference atomicReference0 = this.e;
            b b0 = (b)atomicReference0.get();
            b b1 = d.f;
            if(b0 == b1) {
                return;
            }
            do {
                if(atomicReference0.compareAndSet(b0, b1)) {
                    b0.shutdown();
                    return;
                }
            }
            while(atomicReference0.get() == b0);
        }
    }

    @Override  // v7.M
    public void start() {
        b b0 = new b(this.d, d.h);
        AtomicReference atomicReference0 = this.e;
        while(true) {
            b b1 = d.f;
            if(atomicReference0.compareAndSet(b1, b0)) {
                break;
            }
            if(atomicReference0.get() != b1) {
                b0.shutdown();
                return;
            }
        }
    }
}

