package io.reactivex.internal.operators.observable;

import F7.a;
import io.reactivex.disposables.b;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.observers.g;
import java.util.concurrent.TimeUnit;
import v7.H;
import v7.L;

public final class g0 implements b, H {
    public final g b;
    public final long c;
    public final TimeUnit d;
    public final L e;
    public b f;
    public b g;
    public volatile long h;
    public boolean i;

    public g0(g g0, long v, TimeUnit timeUnit0, L l0) {
        super();
        this.b = g0;
        this.c = v;
        this.d = timeUnit0;
        this.e = l0;
    }

    @Override  // io.reactivex.disposables.b
    public void dispose() {
        this.f.dispose();
        this.e.dispose();
    }

    @Override  // io.reactivex.disposables.b
    public boolean isDisposed() {
        return this.e.isDisposed();
    }

    @Override  // v7.H
    public void onComplete() {
        if(this.i) {
            return;
        }
        this.i = true;
        b b0 = this.g;
        if(b0 != null) {
            b0.dispose();
        }
        if(((ObservableDebounceTimed.DebounceEmitter)b0) != null) {
            ((ObservableDebounceTimed.DebounceEmitter)b0).run();
        }
        this.b.onComplete();
        this.e.dispose();
    }

    @Override  // v7.H
    public void onError(Throwable throwable0) {
        if(this.i) {
            a.onError(throwable0);
            return;
        }
        b b0 = this.g;
        if(b0 != null) {
            b0.dispose();
        }
        this.i = true;
        this.b.onError(throwable0);
        this.e.dispose();
    }

    @Override  // v7.H
    public void onNext(Object object0) {
        if(this.i) {
            return;
        }
        long v = this.h + 1L;
        this.h = v;
        b b0 = this.g;
        if(b0 != null) {
            b0.dispose();
        }
        ObservableDebounceTimed.DebounceEmitter observableDebounceTimed$DebounceEmitter0 = new ObservableDebounceTimed.DebounceEmitter(object0, v, this);
        this.g = observableDebounceTimed$DebounceEmitter0;
        observableDebounceTimed$DebounceEmitter0.setResource(this.e.schedule(observableDebounceTimed$DebounceEmitter0, this.c, this.d));
    }

    @Override  // v7.H
    public void onSubscribe(b b0) {
        if(DisposableHelper.validate(this.f, b0)) {
            this.f = b0;
            this.b.onSubscribe(this);
        }
    }
}

