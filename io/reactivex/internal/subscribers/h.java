package io.reactivex.internal.subscribers;

import io.reactivex.disposables.b;
import io.reactivex.exceptions.MissingBackpressureException;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.n;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.jvm.internal.z;
import oe.c;
import oe.d;
import v7.o;

public abstract class h extends z implements n, o {
    public final AtomicInteger b;
    public final AtomicLong c;
    public final c d;
    public final C7.n e;
    public volatile boolean f;
    public volatile boolean g;
    public Throwable h;

    public h(c c0, C7.n n0) {
        super();
        this.b = new AtomicInteger();
        this.c = new AtomicLong();
        this.d = c0;
        this.e = n0;
    }

    public final void E(Object object0, b b0) {
        boolean z = this.fastEnter();
        c c0 = this.d;
        C7.n n0 = this.e;
        if(z) {
            long v = this.c.get();
            if(v == 0L) {
                b0.dispose();
                c0.onError(new MissingBackpressureException("Could not emit buffer due to lack of requests"));
                return;
            }
            if(this.accept(c0, object0) && v != 0x7FFFFFFFFFFFFFFFL) {
                this.produced(1L);
            }
            if(this.leave(-1) == 0) {
                return;
            }
        }
        else {
            n0.offer(object0);
            if(!this.enter()) {
                return;
            }
        }
        io.reactivex.internal.util.o.drainMaxLoop(n0, c0, false, b0, this);
    }

    public final void F(Object object0, b b0) {
        c c0 = this.d;
        C7.n n0 = this.e;
        if(this.fastEnter()) {
            long v = this.c.get();
            if(v == 0L) {
                this.f = true;
                b0.dispose();
                c0.onError(new MissingBackpressureException("Could not emit buffer due to lack of requests"));
                return;
            }
            if(n0.isEmpty()) {
                if(this.accept(c0, object0) && v != 0x7FFFFFFFFFFFFFFFL) {
                    this.produced(1L);
                }
                if(this.leave(-1) == 0) {
                    return;
                }
            }
            else {
                n0.offer(object0);
                io.reactivex.internal.util.o.drainMaxLoop(n0, c0, false, b0, this);
                return;
            }
        }
        else {
            n0.offer(object0);
            if(!this.enter()) {
                return;
            }
        }
        io.reactivex.internal.util.o.drainMaxLoop(n0, c0, false, b0, this);
    }

    @Override  // io.reactivex.internal.util.n
    public boolean accept(c c0, Object object0) {
        return false;
    }

    @Override  // io.reactivex.internal.util.n
    public final boolean cancelled() {
        return this.f;
    }

    @Override  // io.reactivex.internal.util.n
    public final boolean done() {
        return this.g;
    }

    @Override  // io.reactivex.internal.util.n
    public final boolean enter() {
        return this.b.getAndIncrement() == 0;
    }

    @Override  // io.reactivex.internal.util.n
    public final Throwable error() {
        return this.h;
    }

    public final boolean fastEnter() {
        return this.b.get() == 0 && this.b.compareAndSet(0, 1);
    }

    @Override  // io.reactivex.internal.util.n
    public final int leave(int v) {
        return this.b.addAndGet(v);
    }

    @Override  // v7.o
    public abstract void onComplete();

    @Override  // v7.o
    public abstract void onError(Throwable arg1);

    @Override  // v7.o
    public abstract void onNext(Object arg1);

    @Override  // v7.o
    public abstract void onSubscribe(d arg1);

    @Override  // io.reactivex.internal.util.n
    public final long produced(long v) {
        return this.c.addAndGet(-v);
    }

    @Override  // io.reactivex.internal.util.n
    public final long requested() {
        return this.c.get();
    }

    public final void requested(long v) {
        if(SubscriptionHelper.validate(v)) {
            io.reactivex.internal.util.c.add(this.c, v);
        }
    }
}

