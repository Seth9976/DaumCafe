package io.reactivex.subjects;

import F7.a;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.internal.functions.N;
import io.reactivex.internal.observers.BasicIntQueueDisposable;
import io.reactivex.internal.queue.b;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import v7.A;
import v7.H;

public final class l extends k {
    public final b b;
    public final AtomicReference c;
    public final AtomicReference d;
    public final boolean e;
    public volatile boolean f;
    public volatile boolean g;
    public Throwable h;
    public final AtomicBoolean i;
    public final BasicIntQueueDisposable j;
    public boolean k;

    public l(int v, Runnable runnable0, boolean z) {
        super();
        this.b = new b(N.verifyPositive(v, "capacityHint"));
        this.d = new AtomicReference(N.requireNonNull(runnable0, "onTerminate"));
        this.e = z;
        this.c = new AtomicReference();
        this.i = new AtomicBoolean();
        this.j = new UnicastSubject.UnicastQueueDisposable(this);
    }

    public l(int v, boolean z) {
        super();
        this.b = new b(N.verifyPositive(v, "capacityHint"));
        this.d = new AtomicReference();
        this.e = z;
        this.c = new AtomicReference();
        this.i = new AtomicBoolean();
        this.j = new UnicastSubject.UnicastQueueDisposable(this);
    }

    public static l create() {
        return new l(A.bufferSize(), true);
    }

    public static l create(int v) {
        return new l(v, true);
    }

    public static l create(int v, Runnable runnable0) {
        return new l(v, runnable0, true);
    }

    public static l create(int v, Runnable runnable0, boolean z) {
        return new l(v, runnable0, z);
    }

    public static l create(boolean z) {
        return new l(A.bufferSize(), z);
    }

    public final void d() {
        AtomicReference atomicReference0 = this.d;
        Runnable runnable0 = (Runnable)atomicReference0.get();
        if(runnable0 != null) {
            while(true) {
                if(atomicReference0.compareAndSet(runnable0, null)) {
                    runnable0.run();
                    return;
                }
                if(atomicReference0.get() != runnable0) {
                    break;
                }
            }
        }
    }

    public final void e() {
        if(this.j.getAndIncrement() != 0) {
            return;
        }
        H h0 = (H)this.c.get();
        int v = 1;
        int v1 = 1;
        while(true) {
            if(h0 != null) {
                if(this.k) {
                    b b0 = this.b;
                    boolean z = this.e;
                    do {
                        if(this.f) {
                            this.c.lazySet(null);
                            return;
                        }
                        boolean z1 = this.g;
                        if(!z && z1) {
                            Throwable throwable0 = this.h;
                            if(throwable0 != null) {
                                this.c.lazySet(null);
                                b0.clear();
                                h0.onError(throwable0);
                                return;
                            }
                        }
                        h0.onNext(null);
                        if(z1) {
                            this.c.lazySet(null);
                            Throwable throwable1 = this.h;
                            if(throwable1 != null) {
                                h0.onError(throwable1);
                                return;
                            }
                            h0.onComplete();
                            return;
                        }
                        v = this.j.addAndGet(-v);
                    }
                    while(v != 0);
                    return;
                }
                b b1 = this.b;
                boolean z2 = this.e;
                boolean z3 = true;
                int v2 = 1;
                while(true) {
                    if(this.f) {
                        this.c.lazySet(null);
                        b1.clear();
                        return;
                    }
                    boolean z4 = this.g;
                    Object object0 = this.b.poll();
                    boolean z5 = object0 == null;
                    if(z4) {
                        if(!z2 && z3) {
                            Throwable throwable2 = this.h;
                            if(throwable2 != null) {
                                this.c.lazySet(null);
                                b1.clear();
                                h0.onError(throwable2);
                                return;
                            }
                            z3 = false;
                        }
                        if(z5) {
                            this.c.lazySet(null);
                            Throwable throwable3 = this.h;
                            if(throwable3 != null) {
                                h0.onError(throwable3);
                                return;
                            }
                            h0.onComplete();
                            return;
                        }
                    }
                    if(z5) {
                        v2 = this.j.addAndGet(-v2);
                        if(v2 != 0) {
                            continue;
                        }
                        return;
                    }
                    h0.onNext(object0);
                }
            }
            v1 = this.j.addAndGet(-v1);
            if(v1 == 0) {
                return;
            }
            h0 = (H)this.c.get();
        }
    }

    // 去混淆评级： 低(20)
    @Override  // io.reactivex.subjects.k
    public Throwable getThrowable() {
        return this.g ? this.h : null;
    }

    @Override  // io.reactivex.subjects.k
    public boolean hasComplete() {
        return this.g && this.h == null;
    }

    @Override  // io.reactivex.subjects.k
    public boolean hasObservers() {
        return this.c.get() != null;
    }

    @Override  // io.reactivex.subjects.k
    public boolean hasThrowable() {
        return this.g && this.h != null;
    }

    @Override  // io.reactivex.subjects.k
    public void onComplete() {
        if(!this.g && !this.f) {
            this.g = true;
            this.d();
            this.e();
        }
    }

    @Override  // io.reactivex.subjects.k
    public void onError(Throwable throwable0) {
        N.requireNonNull(throwable0, "onError called with null. Null values are generally not allowed in 2.x operators and sources.");
        if(!this.g && !this.f) {
            this.h = throwable0;
            this.g = true;
            this.d();
            this.e();
            return;
        }
        a.onError(throwable0);
    }

    @Override  // io.reactivex.subjects.k
    public void onNext(Object object0) {
        N.requireNonNull(object0, "onNext called with null. Null values are generally not allowed in 2.x operators and sources.");
        if(!this.g && !this.f) {
            this.b.offer(object0);
            this.e();
        }
    }

    @Override  // io.reactivex.subjects.k
    public void onSubscribe(io.reactivex.disposables.b b0) {
        if(this.g || this.f) {
            b0.dispose();
        }
    }

    @Override  // v7.A
    public final void subscribeActual(H h0) {
        if(!this.i.get() && this.i.compareAndSet(false, true)) {
            h0.onSubscribe(this.j);
            this.c.lazySet(h0);
            if(this.f) {
                this.c.lazySet(null);
                return;
            }
            this.e();
            return;
        }
        EmptyDisposable.error(new IllegalStateException("Only a single observer allowed."), h0);
    }
}

