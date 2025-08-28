package io.reactivex.subjects;

import F7.a;
import io.reactivex.disposables.b;
import io.reactivex.internal.functions.N;
import io.reactivex.internal.util.NotificationLite;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
import v7.H;
import v7.M;

public final class h extends k {
    public final AtomicReference b;
    public final AtomicReference c;
    public boolean d;
    public static final ReplaySubject.ReplayDisposable[] e;
    public static final ReplaySubject.ReplayDisposable[] f;
    public static final Object[] g;

    static {
        h.e = new ReplaySubject.ReplayDisposable[0];
        h.f = new ReplaySubject.ReplayDisposable[0];
        h.g = new Object[0];
    }

    public h(g g0) {
        super();
        this.b = (AtomicReference)g0;
        this.c = new AtomicReference(h.e);
    }

    public void cleanupBuffer() {
        ((g)this.b).trimHead();
    }

    public static h create() {
        return new h(new ReplaySubject.UnboundedReplayBuffer(16));
    }

    public static h create(int v) {
        return new h(new ReplaySubject.UnboundedReplayBuffer(v));
    }

    public static h createWithSize(int v) {
        return new h(new ReplaySubject.SizeBoundReplayBuffer(v));
    }

    public static h createWithTime(long v, TimeUnit timeUnit0, M m0) {
        return new h(new ReplaySubject.SizeAndTimeBoundReplayBuffer(0x7FFFFFFF, v, timeUnit0, m0));
    }

    public static h createWithTimeAndSize(long v, TimeUnit timeUnit0, M m0, int v1) {
        return new h(new ReplaySubject.SizeAndTimeBoundReplayBuffer(v1, v, timeUnit0, m0));
    }

    public final void d(ReplaySubject.ReplayDisposable replaySubject$ReplayDisposable0) {
        while(true) {
            AtomicReference atomicReference0 = this.c;
            ReplaySubject.ReplayDisposable[] arr_replaySubject$ReplayDisposable = (ReplaySubject.ReplayDisposable[])atomicReference0.get();
            if(arr_replaySubject$ReplayDisposable == h.f) {
                break;
            }
            ReplaySubject.ReplayDisposable[] arr_replaySubject$ReplayDisposable1 = h.e;
            if(arr_replaySubject$ReplayDisposable == arr_replaySubject$ReplayDisposable1) {
                break;
            }
            int v = arr_replaySubject$ReplayDisposable.length;
            int v1 = 0;
            while(true) {
                if(v1 < v) {
                    if(arr_replaySubject$ReplayDisposable[v1] == replaySubject$ReplayDisposable0) {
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
                arr_replaySubject$ReplayDisposable1 = new ReplaySubject.ReplayDisposable[v - 1];
                System.arraycopy(arr_replaySubject$ReplayDisposable, 0, arr_replaySubject$ReplayDisposable1, 0, v1);
                System.arraycopy(arr_replaySubject$ReplayDisposable, v1 + 1, arr_replaySubject$ReplayDisposable1, v1, v - v1 - 1);
            }
            do {
                if(atomicReference0.compareAndSet(arr_replaySubject$ReplayDisposable, arr_replaySubject$ReplayDisposable1)) {
                    return;
                }
            }
            while(atomicReference0.get() == arr_replaySubject$ReplayDisposable);
        }
    }

    @Override  // io.reactivex.subjects.k
    public Throwable getThrowable() {
        Object object0 = ((g)this.b).get();
        return NotificationLite.isError(object0) ? NotificationLite.getError(object0) : null;
    }

    public Object getValue() {
        return ((g)this.b).getValue();
    }

    public Object[] getValues() {
        Object[] arr_object = this.getValues(h.g);
        return arr_object == h.g ? new Object[0] : arr_object;
    }

    public Object[] getValues(Object[] arr_object) {
        return ((g)this.b).getValues(arr_object);
    }

    @Override  // io.reactivex.subjects.k
    public boolean hasComplete() {
        return NotificationLite.isComplete(((g)this.b).get());
    }

    @Override  // io.reactivex.subjects.k
    public boolean hasObservers() {
        return ((ReplaySubject.ReplayDisposable[])this.c.get()).length != 0;
    }

    @Override  // io.reactivex.subjects.k
    public boolean hasThrowable() {
        return NotificationLite.isError(((g)this.b).get());
    }

    public boolean hasValue() {
        return ((g)this.b).size() != 0;
    }

    @Override  // io.reactivex.subjects.k
    public void onComplete() {
        if(this.d) {
            return;
        }
        this.d = true;
        Object object0 = NotificationLite.complete();
        AtomicReference atomicReference0 = this.b;
        ((g)atomicReference0).addFinal(object0);
        ReplaySubject.ReplayDisposable[] arr_replaySubject$ReplayDisposable = ((g)atomicReference0).compareAndSet(null, object0) ? ((ReplaySubject.ReplayDisposable[])this.c.getAndSet(h.f)) : h.f;
        for(int v = 0; v < arr_replaySubject$ReplayDisposable.length; ++v) {
            ((g)atomicReference0).replay(arr_replaySubject$ReplayDisposable[v]);
        }
    }

    @Override  // io.reactivex.subjects.k
    public void onError(Throwable throwable0) {
        N.requireNonNull(throwable0, "onError called with null. Null values are generally not allowed in 2.x operators and sources.");
        if(this.d) {
            a.onError(throwable0);
            return;
        }
        this.d = true;
        Object object0 = NotificationLite.error(throwable0);
        AtomicReference atomicReference0 = this.b;
        ((g)atomicReference0).addFinal(object0);
        ReplaySubject.ReplayDisposable[] arr_replaySubject$ReplayDisposable = ((g)atomicReference0).compareAndSet(null, object0) ? ((ReplaySubject.ReplayDisposable[])this.c.getAndSet(h.f)) : h.f;
        for(int v = 0; v < arr_replaySubject$ReplayDisposable.length; ++v) {
            ((g)atomicReference0).replay(arr_replaySubject$ReplayDisposable[v]);
        }
    }

    @Override  // io.reactivex.subjects.k
    public void onNext(Object object0) {
        N.requireNonNull(object0, "onNext called with null. Null values are generally not allowed in 2.x operators and sources.");
        if(this.d) {
            return;
        }
        AtomicReference atomicReference0 = this.b;
        ((g)atomicReference0).add(object0);
        ReplaySubject.ReplayDisposable[] arr_replaySubject$ReplayDisposable = (ReplaySubject.ReplayDisposable[])this.c.get();
        for(int v = 0; v < arr_replaySubject$ReplayDisposable.length; ++v) {
            ((g)atomicReference0).replay(arr_replaySubject$ReplayDisposable[v]);
        }
    }

    @Override  // io.reactivex.subjects.k
    public void onSubscribe(b b0) {
        if(this.d) {
            b0.dispose();
        }
    }

    @Override  // v7.A
    public final void subscribeActual(H h0) {
        ReplaySubject.ReplayDisposable replaySubject$ReplayDisposable0 = new ReplaySubject.ReplayDisposable(h0, this);
        h0.onSubscribe(replaySubject$ReplayDisposable0);
        if(!replaySubject$ReplayDisposable0.cancelled) {
            while(true) {
                AtomicReference atomicReference0 = this.c;
                ReplaySubject.ReplayDisposable[] arr_replaySubject$ReplayDisposable = (ReplaySubject.ReplayDisposable[])atomicReference0.get();
                if(arr_replaySubject$ReplayDisposable == h.f) {
                    break;
                }
                ReplaySubject.ReplayDisposable[] arr_replaySubject$ReplayDisposable1 = new ReplaySubject.ReplayDisposable[arr_replaySubject$ReplayDisposable.length + 1];
                System.arraycopy(arr_replaySubject$ReplayDisposable, 0, arr_replaySubject$ReplayDisposable1, 0, arr_replaySubject$ReplayDisposable.length);
                arr_replaySubject$ReplayDisposable1[arr_replaySubject$ReplayDisposable.length] = replaySubject$ReplayDisposable0;
            label_9:
                if(atomicReference0.compareAndSet(arr_replaySubject$ReplayDisposable, arr_replaySubject$ReplayDisposable1)) {
                    if(!replaySubject$ReplayDisposable0.cancelled) {
                        break;
                    }
                    this.d(replaySubject$ReplayDisposable0);
                    return;
                }
                if(atomicReference0.get() != arr_replaySubject$ReplayDisposable) {
                    continue;
                }
                if(false) {
                    break;
                }
                goto label_9;
            }
            ((g)this.b).replay(replaySubject$ReplayDisposable0);
        }
    }
}

