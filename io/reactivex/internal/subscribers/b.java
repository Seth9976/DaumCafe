package io.reactivex.internal.subscribers;

import C7.l;
import F7.a;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import oe.c;
import oe.d;
import v7.o;

public abstract class b implements l, o {
    public final c b;
    public d c;
    public l d;
    public boolean e;
    public int f;

    public b(c c0) {
        super();
        this.b = c0;
    }

    public final void a(Throwable throwable0) {
        io.reactivex.exceptions.c.throwIfFatal(throwable0);
        this.c.cancel();
        this.onError(throwable0);
    }

    public final int b(int v) {
        l l0 = this.d;
        if(l0 != null && (v & 4) == 0) {
            int v1 = l0.requestFusion(v);
            if(v1 != 0) {
                this.f = v1;
            }
            return v1;
        }
        return 0;
    }

    @Override  // C7.l
    public void cancel() {
        this.c.cancel();
    }

    @Override  // C7.l
    public void clear() {
        this.d.clear();
    }

    @Override  // C7.l
    public boolean isEmpty() {
        return this.d.isEmpty();
    }

    @Override  // C7.l
    public final boolean offer(Object object0) {
        throw new UnsupportedOperationException("Should not be called!");
    }

    @Override  // C7.l
    public final boolean offer(Object object0, Object object1) {
        throw new UnsupportedOperationException("Should not be called!");
    }

    @Override  // v7.o
    public void onComplete() {
        if(this.e) {
            return;
        }
        this.e = true;
        this.b.onComplete();
    }

    @Override  // v7.o
    public void onError(Throwable throwable0) {
        if(this.e) {
            a.onError(throwable0);
            return;
        }
        this.e = true;
        this.b.onError(throwable0);
    }

    @Override  // v7.o
    public abstract void onNext(Object arg1);

    @Override  // v7.o
    public final void onSubscribe(d d0) {
        if(SubscriptionHelper.validate(this.c, d0)) {
            this.c = d0;
            if(d0 instanceof l) {
                this.d = (l)d0;
            }
            this.b.onSubscribe(this);
        }
    }

    @Override  // C7.l
    public abstract Object poll();

    @Override  // C7.l
    public void request(long v) {
        this.c.request(v);
    }

    @Override  // C7.l
    public abstract int requestFusion(int arg1);
}

