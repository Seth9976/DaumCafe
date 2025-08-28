package com.kakao.adfit.j;

import java.util.concurrent.CancellationException;
import java.util.concurrent.Future;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.RejectedExecutionHandler;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.internal.A;

public final class g extends ThreadPoolExecutor {
    static final class a implements Future {
        public a() {
            super();
        }

        @Override
        public boolean cancel(boolean z) {
            return true;
        }

        @Override
        public Object get() {
            throw new CancellationException();
        }

        @Override
        public Object get(long v, TimeUnit timeUnit0) {
            A.checkNotNullParameter(timeUnit0, "unit");
            throw new CancellationException();
        }

        @Override
        public boolean isCancelled() {
            return true;
        }

        @Override
        public boolean isDone() {
            return true;
        }
    }

    private final int a;
    private final AtomicInteger b;

    public g(int v, int v1, long v2, TimeUnit timeUnit0, ThreadFactory threadFactory0, RejectedExecutionHandler rejectedExecutionHandler0) {
        A.checkNotNullParameter(timeUnit0, "unit");
        A.checkNotNullParameter(threadFactory0, "threadFactory");
        A.checkNotNullParameter(rejectedExecutionHandler0, "handler");
        super(v, v, v2, timeUnit0, new LinkedBlockingQueue(), threadFactory0, rejectedExecutionHandler0);
        this.a = v1;
        this.b = new AtomicInteger();
    }

    private final boolean a() {
        int v = this.getQueue().size();
        return this.b.get() + v < this.a;
    }

    @Override
    public void afterExecute(Runnable runnable0, Throwable throwable0) {
        A.checkNotNullParameter(runnable0, "r");
        try {
            super.afterExecute(runnable0, throwable0);
        }
        catch(Throwable throwable1) {
            this.b.decrementAndGet();
            throw throwable1;
        }
        this.b.decrementAndGet();
    }

    @Override
    public void beforeExecute(Thread thread0, Runnable runnable0) {
        A.checkNotNullParameter(thread0, "t");
        A.checkNotNullParameter(runnable0, "r");
        try {
            super.beforeExecute(thread0, runnable0);
        }
        catch(Throwable throwable0) {
            this.b.incrementAndGet();
            throw throwable0;
        }
        this.b.incrementAndGet();
    }

    @Override
    public Future submit(Runnable runnable0) {
        A.checkNotNullParameter(runnable0, "task");
        if(this.a()) {
            Future future0 = super.submit(runnable0);
            A.checkNotNullExpressionValue(future0, "super.submit(task)");
            return future0;
        }
        return new a();
    }
}

