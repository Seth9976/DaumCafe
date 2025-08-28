package io.reactivex.internal.observers;

import C7.n;
import io.reactivex.disposables.b;
import io.reactivex.internal.util.o;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.internal.z;
import v7.H;

public abstract class k extends z implements io.reactivex.internal.util.k, H {
    public final AtomicInteger b;
    public final H c;
    public final n d;
    public volatile boolean e;
    public volatile boolean f;
    public Throwable g;

    public k(H h0, n n0) {
        super();
        this.b = new AtomicInteger();
        this.c = h0;
        this.d = n0;
    }

    public final void E(Object object0, b b0) {
        int v = this.b.get();
        H h0 = this.c;
        n n0 = this.d;
        if(v != 0 || !this.b.compareAndSet(0, 1)) {
            n0.offer(object0);
            if(!this.enter()) {
                return;
            }
        }
        else {
            this.accept(h0, object0);
            if(this.leave(-1) == 0) {
                return;
            }
        }
        o.drainLoop(n0, h0, false, b0, this);
    }

    public final void F(Object object0, b b0) {
        int v = this.b.get();
        H h0 = this.c;
        n n0 = this.d;
        if(v != 0 || !this.b.compareAndSet(0, 1)) {
            n0.offer(object0);
            if(!this.enter()) {
                return;
            }
        }
        else if(n0.isEmpty()) {
            this.accept(h0, object0);
            if(this.leave(-1) == 0) {
                return;
            }
        }
        else {
            n0.offer(object0);
        }
        o.drainLoop(n0, h0, false, b0, this);
    }

    @Override  // io.reactivex.internal.util.k
    public void accept(H h0, Object object0) {
    }

    @Override  // io.reactivex.internal.util.k
    public final boolean cancelled() {
        return this.e;
    }

    @Override  // io.reactivex.internal.util.k
    public final boolean done() {
        return this.f;
    }

    @Override  // io.reactivex.internal.util.k
    public final boolean enter() {
        return this.b.getAndIncrement() == 0;
    }

    @Override  // io.reactivex.internal.util.k
    public final Throwable error() {
        return this.g;
    }

    public final boolean fastEnter() {
        return this.b.get() == 0 && this.b.compareAndSet(0, 1);
    }

    @Override  // io.reactivex.internal.util.k
    public final int leave(int v) {
        return this.b.addAndGet(v);
    }

    @Override  // v7.H
    public abstract void onComplete();

    @Override  // v7.H
    public abstract void onError(Throwable arg1);

    @Override  // v7.H
    public abstract void onNext(Object arg1);

    @Override  // v7.H
    public abstract void onSubscribe(b arg1);
}

