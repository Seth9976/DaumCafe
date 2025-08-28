package io.reactivex.internal.observers;

import C7.j;
import io.reactivex.disposables.b;
import io.reactivex.exceptions.c;
import io.reactivex.internal.disposables.DisposableHelper;
import v7.H;

public abstract class a implements j, H {
    public final H b;
    public b c;
    public j d;
    public boolean e;
    public int f;

    public a(H h0) {
        super();
        this.b = h0;
    }

    public final void a(Throwable throwable0) {
        c.throwIfFatal(throwable0);
        this.c.dispose();
        this.onError(throwable0);
    }

    public final int b(int v) {
        j j0 = this.d;
        if(j0 != null && (v & 4) == 0) {
            int v1 = j0.requestFusion(v);
            if(v1 != 0) {
                this.f = v1;
            }
            return v1;
        }
        return 0;
    }

    @Override  // C7.j
    public void clear() {
        this.d.clear();
    }

    @Override  // C7.j
    public void dispose() {
        this.c.dispose();
    }

    @Override  // C7.j
    public boolean isDisposed() {
        return this.c.isDisposed();
    }

    @Override  // C7.j
    public boolean isEmpty() {
        return this.d.isEmpty();
    }

    @Override  // C7.j
    public final boolean offer(Object object0) {
        throw new UnsupportedOperationException("Should not be called!");
    }

    @Override  // C7.j
    public final boolean offer(Object object0, Object object1) {
        throw new UnsupportedOperationException("Should not be called!");
    }

    @Override  // v7.H
    public void onComplete() {
        if(this.e) {
            return;
        }
        this.e = true;
        this.b.onComplete();
    }

    @Override  // v7.H
    public void onError(Throwable throwable0) {
        if(this.e) {
            F7.a.onError(throwable0);
            return;
        }
        this.e = true;
        this.b.onError(throwable0);
    }

    @Override  // v7.H
    public abstract void onNext(Object arg1);

    @Override  // v7.H
    public final void onSubscribe(b b0) {
        if(DisposableHelper.validate(this.c, b0)) {
            this.c = b0;
            if(b0 instanceof j) {
                this.d = (j)b0;
            }
            this.b.onSubscribe(this);
        }
    }

    @Override  // C7.j
    public abstract Object poll();

    @Override  // C7.j
    public abstract int requestFusion(int arg1);
}

