package io.reactivex.processors;

import F7.a;
import io.reactivex.internal.functions.N;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
import oe.d;
import v7.M;

public final class j extends c {
    public final f c;
    public boolean d;
    public final AtomicReference e;
    public static final Object[] f;
    public static final ReplayProcessor.ReplaySubscription[] g;
    public static final ReplayProcessor.ReplaySubscription[] h;

    static {
        j.f = new Object[0];
        j.g = new ReplayProcessor.ReplaySubscription[0];
        j.h = new ReplayProcessor.ReplaySubscription[0];
    }

    public j(f f0) {
        super();
        this.c = f0;
        this.e = new AtomicReference(j.g);
    }

    public void cleanupBuffer() {
        this.c.trimHead();
    }

    public static j create() {
        return new j(new i(16));
    }

    public static j create(int v) {
        return new j(new i(v));
    }

    public static j createWithSize(int v) {
        return new j(new h(v));
    }

    public static j createWithTime(long v, TimeUnit timeUnit0, M m0) {
        return new j(new g(0x7FFFFFFF, v, timeUnit0, m0));
    }

    public static j createWithTimeAndSize(long v, TimeUnit timeUnit0, M m0, int v1) {
        return new j(new g(v1, v, timeUnit0, m0));
    }

    public final void e(ReplayProcessor.ReplaySubscription replayProcessor$ReplaySubscription0) {
        while(true) {
            AtomicReference atomicReference0 = this.e;
            ReplayProcessor.ReplaySubscription[] arr_replayProcessor$ReplaySubscription = (ReplayProcessor.ReplaySubscription[])atomicReference0.get();
            if(arr_replayProcessor$ReplaySubscription == j.h) {
                break;
            }
            ReplayProcessor.ReplaySubscription[] arr_replayProcessor$ReplaySubscription1 = j.g;
            if(arr_replayProcessor$ReplaySubscription == arr_replayProcessor$ReplaySubscription1) {
                break;
            }
            int v = arr_replayProcessor$ReplaySubscription.length;
            int v1 = 0;
            while(true) {
                if(v1 < v) {
                    if(arr_replayProcessor$ReplaySubscription[v1] == replayProcessor$ReplaySubscription0) {
                        break;
                    }
                    else {
                        ++v1;
                        continue;
                    }
                }
                v1 = -1;
                break;
            }
            if(v1 < 0) {
                return;
            }
            if(v != 1) {
                arr_replayProcessor$ReplaySubscription1 = new ReplayProcessor.ReplaySubscription[v - 1];
                System.arraycopy(arr_replayProcessor$ReplaySubscription, 0, arr_replayProcessor$ReplaySubscription1, 0, v1);
                System.arraycopy(arr_replayProcessor$ReplaySubscription, v1 + 1, arr_replayProcessor$ReplaySubscription1, v1, v - v1 - 1);
            }
            do {
                if(atomicReference0.compareAndSet(arr_replayProcessor$ReplaySubscription, arr_replayProcessor$ReplaySubscription1)) {
                    return;
                }
            }
            while(atomicReference0.get() == arr_replayProcessor$ReplaySubscription);
        }
    }

    // 去混淆评级： 低(20)
    @Override  // io.reactivex.processors.c
    public Throwable getThrowable() {
        return this.c.isDone() ? this.c.getError() : null;
    }

    public Object getValue() {
        return this.c.getValue();
    }

    public Object[] getValues() {
        Object[] arr_object = this.getValues(j.f);
        return arr_object == j.f ? new Object[0] : arr_object;
    }

    public Object[] getValues(Object[] arr_object) {
        return this.c.getValues(arr_object);
    }

    @Override  // io.reactivex.processors.c
    public boolean hasComplete() {
        return this.c.isDone() && this.c.getError() == null;
    }

    @Override  // io.reactivex.processors.c
    public boolean hasSubscribers() {
        return ((ReplayProcessor.ReplaySubscription[])this.e.get()).length != 0;
    }

    @Override  // io.reactivex.processors.c
    public boolean hasThrowable() {
        return this.c.isDone() && this.c.getError() != null;
    }

    public boolean hasValue() {
        return this.c.size() != 0;
    }

    @Override  // io.reactivex.processors.c
    public void onComplete() {
        if(this.d) {
            return;
        }
        this.d = true;
        f f0 = this.c;
        f0.complete();
        ReplayProcessor.ReplaySubscription[] arr_replayProcessor$ReplaySubscription = (ReplayProcessor.ReplaySubscription[])this.e.getAndSet(j.h);
        for(int v = 0; v < arr_replayProcessor$ReplaySubscription.length; ++v) {
            f0.replay(arr_replayProcessor$ReplaySubscription[v]);
        }
    }

    @Override  // io.reactivex.processors.c
    public void onError(Throwable throwable0) {
        N.requireNonNull(throwable0, "onError called with null. Null values are generally not allowed in 2.x operators and sources.");
        if(this.d) {
            a.onError(throwable0);
            return;
        }
        this.d = true;
        f f0 = this.c;
        f0.error(throwable0);
        ReplayProcessor.ReplaySubscription[] arr_replayProcessor$ReplaySubscription = (ReplayProcessor.ReplaySubscription[])this.e.getAndSet(j.h);
        for(int v = 0; v < arr_replayProcessor$ReplaySubscription.length; ++v) {
            f0.replay(arr_replayProcessor$ReplaySubscription[v]);
        }
    }

    @Override  // io.reactivex.processors.c
    public void onNext(Object object0) {
        N.requireNonNull(object0, "onNext called with null. Null values are generally not allowed in 2.x operators and sources.");
        if(this.d) {
            return;
        }
        f f0 = this.c;
        f0.next(object0);
        ReplayProcessor.ReplaySubscription[] arr_replayProcessor$ReplaySubscription = (ReplayProcessor.ReplaySubscription[])this.e.get();
        for(int v = 0; v < arr_replayProcessor$ReplaySubscription.length; ++v) {
            f0.replay(arr_replayProcessor$ReplaySubscription[v]);
        }
    }

    @Override  // io.reactivex.processors.c
    public void onSubscribe(d d0) {
        if(this.d) {
            d0.cancel();
            return;
        }
        d0.request(0x7FFFFFFFFFFFFFFFL);
    }

    @Override  // v7.j
    public final void subscribeActual(oe.c c0) {
        ReplayProcessor.ReplaySubscription replayProcessor$ReplaySubscription0 = new ReplayProcessor.ReplaySubscription(c0, this);
        c0.onSubscribe(replayProcessor$ReplaySubscription0);
        while(true) {
            AtomicReference atomicReference0 = this.e;
            ReplayProcessor.ReplaySubscription[] arr_replayProcessor$ReplaySubscription = (ReplayProcessor.ReplaySubscription[])atomicReference0.get();
            if(arr_replayProcessor$ReplaySubscription == j.h) {
                break;
            }
            ReplayProcessor.ReplaySubscription[] arr_replayProcessor$ReplaySubscription1 = new ReplayProcessor.ReplaySubscription[arr_replayProcessor$ReplaySubscription.length + 1];
            System.arraycopy(arr_replayProcessor$ReplaySubscription, 0, arr_replayProcessor$ReplaySubscription1, 0, arr_replayProcessor$ReplaySubscription.length);
            arr_replayProcessor$ReplaySubscription1[arr_replayProcessor$ReplaySubscription.length] = replayProcessor$ReplaySubscription0;
        label_8:
            if(atomicReference0.compareAndSet(arr_replayProcessor$ReplaySubscription, arr_replayProcessor$ReplaySubscription1)) {
                if(!replayProcessor$ReplaySubscription0.cancelled) {
                    break;
                }
                this.e(replayProcessor$ReplaySubscription0);
                return;
            }
            if(atomicReference0.get() != arr_replayProcessor$ReplaySubscription) {
                continue;
            }
            if(false) {
                break;
            }
            goto label_8;
        }
        this.c.replay(replayProcessor$ReplaySubscription0);
    }
}

