package io.reactivex.internal.operators.observable;

import A7.c;
import A7.g;
import F7.a;
import io.reactivex.disposables.b;
import v7.H;
import v7.i;

public final class f1 implements b, i {
    public final H b;
    public final c c;
    public final g d;
    public Object e;
    public volatile boolean f;
    public boolean g;
    public boolean h;

    public f1(H h0, c c0, g g0, Object object0) {
        super();
        this.b = h0;
        this.c = c0;
        this.d = g0;
        this.e = object0;
    }

    public final void a(Object object0) {
        try {
            this.d.accept(object0);
        }
        catch(Throwable throwable0) {
            io.reactivex.exceptions.c.throwIfFatal(throwable0);
            a.onError(throwable0);
        }
    }

    @Override  // io.reactivex.disposables.b
    public void dispose() {
        this.f = true;
    }

    @Override  // io.reactivex.disposables.b
    public boolean isDisposed() {
        return this.f;
    }

    @Override  // v7.i
    public void onComplete() {
        if(!this.g) {
            this.g = true;
            this.b.onComplete();
        }
    }

    @Override  // v7.i
    public void onError(Throwable throwable0) {
        if(this.g) {
            a.onError(throwable0);
            return;
        }
        if(throwable0 == null) {
            throwable0 = new NullPointerException("onError called with null. Null values are generally not allowed in 2.x operators and sources.");
        }
        this.g = true;
        this.b.onError(throwable0);
    }

    @Override  // v7.i
    public void onNext(Object object0) {
        if(!this.g) {
            if(this.h) {
                this.onError(new IllegalStateException("onNext already called in this generate turn"));
                return;
            }
            if(object0 == null) {
                this.onError(new NullPointerException("onNext called with null. Null values are generally not allowed in 2.x operators and sources."));
                return;
            }
            this.h = true;
            this.b.onNext(object0);
        }
    }

    public void run() {
        Object object0 = this.e;
        if(this.f) {
            this.e = null;
            this.a(object0);
            return;
        }
        c c0 = this.c;
        while(true) {
            if(this.f) {
                this.e = null;
                this.a(object0);
                return;
            }
            try {
                this.h = false;
                object0 = c0.apply(object0, this);
                if(!this.g) {
                    continue;
                }
                goto label_21;
            }
            catch(Throwable throwable0) {
            }
            break;
        }
        io.reactivex.exceptions.c.throwIfFatal(throwable0);
        this.e = null;
        this.f = true;
        this.onError(throwable0);
        this.a(object0);
        return;
    label_21:
        this.f = true;
        this.e = null;
        this.a(object0);
    }
}

