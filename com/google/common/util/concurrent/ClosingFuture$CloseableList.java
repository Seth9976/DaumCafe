package com.google.common.util.concurrent;

import com.google.common.base.j0;
import java.io.Closeable;
import java.util.IdentityHashMap;
import java.util.Map.Entry;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Executor;

final class ClosingFuture.CloseableList extends IdentityHashMap implements Closeable {
    private volatile boolean closed;
    private final u0 closer;
    private volatile CountDownLatch whenClosed;

    private ClosingFuture.CloseableList() {
        super();
        this.closer = new u0(this);
    }

    public ClosingFuture.CloseableList(G g0) {
        this();
    }

    public void add(Closeable closeable0, Executor executor0) {
        j0.checkNotNull(executor0);
        if(closeable0 == null) {
            return;
        }
        __monitor_enter(this);
        try {
            if(!this.closed) {
                this.put(closeable0, executor0);
                goto label_10;
            }
            goto label_12;
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
    label_10:
        __monitor_exit(this);
        return;
    label_12:
        __monitor_exit(this);
        x0.c(closeable0, executor0);
    }

    public N0 applyAsyncClosingFunction(Q q0, Object object0) {
        x0 x00;
        ClosingFuture.CloseableList closingFuture$CloseableList0 = new ClosingFuture.CloseableList();
        try {
            x00 = ((L)q0).apply(closingFuture$CloseableList0.closer, object0);
            x00.a(closingFuture$CloseableList0);
        }
        catch(Throwable throwable0) {
            this.add(closingFuture$CloseableList0, x1.directExecutor());
            throw throwable0;
        }
        this.add(closingFuture$CloseableList0, x1.directExecutor());
        return x00.c;
    }

    public l1 applyClosingFunction(T t0, Object object0) {
        l1 l10;
        ClosingFuture.CloseableList closingFuture$CloseableList0 = new ClosingFuture.CloseableList();
        try {
            l10 = b1.immediateFuture(t0.apply());
        }
        catch(Throwable throwable0) {
            this.add(closingFuture$CloseableList0, x1.directExecutor());
            throw throwable0;
        }
        this.add(closingFuture$CloseableList0, x1.directExecutor());
        return l10;
    }

    @Override
    public void close() {
        if(this.closed) {
            return;
        }
        __monitor_enter(this);
        if(this.closed) {
            __monitor_exit(this);
            return;
        }
        this.closed = true;
        __monitor_exit(this);
        for(Object object0: this.entrySet()) {
            x0.c(((Closeable)((Map.Entry)object0).getKey()), ((Executor)((Map.Entry)object0).getValue()));
        }
        this.clear();
        if(this.whenClosed != null) {
            this.whenClosed.countDown();
        }
    }

    public CountDownLatch whenClosedCountDown() {
        CountDownLatch countDownLatch0;
        boolean z = false;
        if(this.closed) {
            return new CountDownLatch(0);
        }
        __monitor_enter(this);
        try {
            if(!this.closed) {
                if(this.whenClosed == null) {
                    z = true;
                }
                j0.checkState(z);
                countDownLatch0 = new CountDownLatch(1);
                this.whenClosed = countDownLatch0;
                goto label_14;
            }
            goto label_16;
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
    label_14:
        __monitor_exit(this);
        return countDownLatch0;
    label_16:
        __monitor_exit(this);
        return new CountDownLatch(0);
    }
}

