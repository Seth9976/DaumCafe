package io.reactivex.processors;

import F7.a;
import io.reactivex.internal.functions.N;
import io.reactivex.internal.queue.b;
import io.reactivex.internal.subscriptions.BasicIntQueueSubscription;
import io.reactivex.internal.subscriptions.EmptySubscription;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import oe.d;
import v7.j;

public final class l extends c {
    public final b c;
    public final AtomicReference d;
    public final boolean e;
    public volatile boolean f;
    public Throwable g;
    public final AtomicReference h;
    public volatile boolean i;
    public final AtomicBoolean j;
    public final BasicIntQueueSubscription k;
    public final AtomicLong l;
    public boolean m;

    public l(int v) {
        this(v, null, true);
    }

    public l(int v, Runnable runnable0, boolean z) {
        super();
        this.c = new b(N.verifyPositive(v, "capacityHint"));
        this.d = new AtomicReference(runnable0);
        this.e = z;
        this.h = new AtomicReference();
        this.j = new AtomicBoolean();
        this.k = new UnicastProcessor.UnicastQueueSubscription(this);
        this.l = new AtomicLong();
    }

    public static l create() {
        return new l(j.bufferSize());
    }

    public static l create(int v) {
        return new l(v);
    }

    public static l create(int v, Runnable runnable0) {
        N.requireNonNull(runnable0, "onTerminate");
        return new l(v, runnable0, true);
    }

    public static l create(int v, Runnable runnable0, boolean z) {
        N.requireNonNull(runnable0, "onTerminate");
        return new l(v, runnable0, z);
    }

    public static l create(boolean z) {
        return new l(j.bufferSize(), null, z);
    }

    public final boolean e(boolean z, boolean z1, boolean z2, oe.c c0, b b0) {
        if(this.i) {
            b0.clear();
            this.h.lazySet(null);
            return true;
        }
        if(z1) {
            if(z && this.g != null) {
                b0.clear();
                this.h.lazySet(null);
                c0.onError(this.g);
                return true;
            }
            if(z2) {
                Throwable throwable0 = this.g;
                this.h.lazySet(null);
                if(throwable0 != null) {
                    c0.onError(throwable0);
                    return true;
                }
                c0.onComplete();
                return true;
            }
        }
        return false;
    }

    public final void f() {
        long v7;
        if(this.k.getAndIncrement() != 0) {
            return;
        }
        int v = 1;
        oe.c c0 = (oe.c)this.h.get();
        int v1 = 1;
        while(true) {
            if(c0 != null) {
                if(this.m) {
                    b b0 = this.c;
                    boolean z = this.e;
                    do {
                        if(this.i) {
                            this.h.lazySet(null);
                            return;
                        }
                        boolean z1 = this.f;
                        if(!z && z1 && this.g != null) {
                            b0.clear();
                            this.h.lazySet(null);
                            c0.onError(this.g);
                            return;
                        }
                        c0.onNext(null);
                        if(z1) {
                            this.h.lazySet(null);
                            Throwable throwable0 = this.g;
                            if(throwable0 != null) {
                                c0.onError(throwable0);
                                return;
                            }
                            c0.onComplete();
                            return;
                        }
                        v = this.k.addAndGet(-v);
                    }
                    while(v != 0);
                    return;
                }
                b b1 = this.c;
                int v2 = !this.e;
                int v3 = 1;
            alab1:
                do {
                    long v4 = this.l.get();
                    long v5 = 0L;
                    int v6;
                    while((v6 = Long.compare(v4, v5)) != 0) {
                        boolean z2 = this.f;
                        Object object0 = b1.poll();
                        v7 = v5;
                        if(this.e(((boolean)v2), z2, object0 == null, c0, b1)) {
                            break alab1;
                        }
                        if(object0 == null) {
                            goto label_46;
                        }
                        c0.onNext(object0);
                        v5 = v7 + 1L;
                    }
                    v7 = v5;
                label_46:
                    if(v6 == 0 && this.e(((boolean)v2), this.f, b1.isEmpty(), c0, b1)) {
                        break;
                    }
                    if(v7 != 0L && v4 != 0x7FFFFFFFFFFFFFFFL) {
                        this.l.addAndGet(-v7);
                    }
                    v3 = this.k.addAndGet(-v3);
                }
                while(v3 != 0);
                return;
            }
            v1 = this.k.addAndGet(-v1);
            if(v1 == 0) {
                return;
            }
            c0 = (oe.c)this.h.get();
        }
    }

    // 去混淆评级： 低(20)
    @Override  // io.reactivex.processors.c
    public Throwable getThrowable() {
        return this.f ? this.g : null;
    }

    @Override  // io.reactivex.processors.c
    public boolean hasComplete() {
        return this.f && this.g == null;
    }

    @Override  // io.reactivex.processors.c
    public boolean hasSubscribers() {
        return this.h.get() != null;
    }

    @Override  // io.reactivex.processors.c
    public boolean hasThrowable() {
        return this.f && this.g != null;
    }

    @Override  // io.reactivex.processors.c
    public void onComplete() {
        if(!this.f && !this.i) {
            this.f = true;
            Runnable runnable0 = (Runnable)this.d.getAndSet(null);
            if(runnable0 != null) {
                runnable0.run();
            }
            this.f();
        }
    }

    @Override  // io.reactivex.processors.c
    public void onError(Throwable throwable0) {
        N.requireNonNull(throwable0, "onError called with null. Null values are generally not allowed in 2.x operators and sources.");
        if(!this.f && !this.i) {
            this.g = throwable0;
            this.f = true;
            Runnable runnable0 = (Runnable)this.d.getAndSet(null);
            if(runnable0 != null) {
                runnable0.run();
            }
            this.f();
            return;
        }
        a.onError(throwable0);
    }

    @Override  // io.reactivex.processors.c
    public void onNext(Object object0) {
        N.requireNonNull(object0, "onNext called with null. Null values are generally not allowed in 2.x operators and sources.");
        if(!this.f && !this.i) {
            this.c.offer(object0);
            this.f();
        }
    }

    @Override  // io.reactivex.processors.c
    public void onSubscribe(d d0) {
        if(!this.f && !this.i) {
            d0.request(0x7FFFFFFFFFFFFFFFL);
            return;
        }
        d0.cancel();
    }

    @Override  // v7.j
    public final void subscribeActual(oe.c c0) {
        if(!this.j.get() && this.j.compareAndSet(false, true)) {
            c0.onSubscribe(this.k);
            this.h.set(c0);
            if(this.i) {
                this.h.lazySet(null);
                return;
            }
            this.f();
            return;
        }
        EmptySubscription.error(new IllegalStateException("This processor allows only a single Subscriber"), c0);
    }
}

