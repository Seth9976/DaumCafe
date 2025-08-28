package io.reactivex.observers;

import F7.a;
import io.reactivex.disposables.b;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.exceptions.c;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.EmptyDisposable;
import v7.H;

public final class f implements b, H {
    public final H b;
    public b c;
    public boolean d;

    public f(H h0) {
        super();
        this.b = h0;
    }

    @Override  // io.reactivex.disposables.b
    public void dispose() {
        this.c.dispose();
    }

    @Override  // io.reactivex.disposables.b
    public boolean isDisposed() {
        return this.c.isDisposed();
    }

    @Override  // v7.H
    public void onComplete() {
        if(this.d) {
            return;
        }
        this.d = true;
        H h0 = this.b;
        if(this.c == null) {
            NullPointerException nullPointerException0 = new NullPointerException("Subscription not set!");
            try {
                h0.onSubscribe(EmptyDisposable.INSTANCE);
            }
            catch(Throwable throwable0) {
                c.throwIfFatal(throwable0);
                a.onError(new CompositeException(new Throwable[]{nullPointerException0, throwable0}));
                return;
            }
            try {
                h0.onError(nullPointerException0);
            }
            catch(Throwable throwable1) {
                c.throwIfFatal(throwable1);
                a.onError(new CompositeException(new Throwable[]{nullPointerException0, throwable1}));
            }
            return;
        }
        try {
            h0.onComplete();
        }
        catch(Throwable throwable2) {
            c.throwIfFatal(throwable2);
            a.onError(throwable2);
        }
    }

    @Override  // v7.H
    public void onError(Throwable throwable0) {
        if(this.d) {
            a.onError(throwable0);
            return;
        }
        this.d = true;
        H h0 = this.b;
        if(this.c == null) {
            NullPointerException nullPointerException0 = new NullPointerException("Subscription not set!");
            try {
                h0.onSubscribe(EmptyDisposable.INSTANCE);
            }
            catch(Throwable throwable1) {
                c.throwIfFatal(throwable1);
                a.onError(new CompositeException(new Throwable[]{throwable0, nullPointerException0, throwable1}));
                return;
            }
            try {
                h0.onError(new CompositeException(new Throwable[]{throwable0, nullPointerException0}));
            }
            catch(Throwable throwable2) {
                c.throwIfFatal(throwable2);
                a.onError(new CompositeException(new Throwable[]{throwable0, nullPointerException0, throwable2}));
            }
            return;
        }
        if(throwable0 == null) {
            throwable0 = new NullPointerException("onError called with null. Null values are generally not allowed in 2.x operators and sources.");
        }
        try {
            h0.onError(throwable0);
        }
        catch(Throwable throwable3) {
            c.throwIfFatal(throwable3);
            a.onError(new CompositeException(new Throwable[]{throwable0, throwable3}));
        }
    }

    @Override  // v7.H
    public void onNext(Object object0) {
        if(this.d) {
            return;
        }
        H h0 = this.b;
        if(this.c == null) {
            this.d = true;
            NullPointerException nullPointerException0 = new NullPointerException("Subscription not set!");
            try {
                h0.onSubscribe(EmptyDisposable.INSTANCE);
            }
            catch(Throwable throwable0) {
                c.throwIfFatal(throwable0);
                a.onError(new CompositeException(new Throwable[]{nullPointerException0, throwable0}));
                return;
            }
            try {
                h0.onError(nullPointerException0);
            }
            catch(Throwable throwable1) {
                c.throwIfFatal(throwable1);
                a.onError(new CompositeException(new Throwable[]{nullPointerException0, throwable1}));
            }
            return;
        }
        if(object0 == null) {
            NullPointerException nullPointerException1 = new NullPointerException("onNext called with null. Null values are generally not allowed in 2.x operators and sources.");
            try {
                this.c.dispose();
            }
            catch(Throwable throwable2) {
                c.throwIfFatal(throwable2);
                this.onError(new CompositeException(new Throwable[]{nullPointerException1, throwable2}));
                return;
            }
            this.onError(nullPointerException1);
            return;
        }
        try {
            h0.onNext(object0);
        }
        catch(Throwable throwable3) {
            c.throwIfFatal(throwable3);
            try {
                this.c.dispose();
            }
            catch(Throwable throwable4) {
                c.throwIfFatal(throwable4);
                this.onError(new CompositeException(new Throwable[]{throwable3, throwable4}));
                return;
            }
            this.onError(throwable3);
        }
    }

    @Override  // v7.H
    public void onSubscribe(b b0) {
        if(DisposableHelper.validate(this.c, b0)) {
            try {
                this.c = b0;
                this.b.onSubscribe(this);
            }
            catch(Throwable throwable0) {
                c.throwIfFatal(throwable0);
                this.d = true;
                try {
                    b0.dispose();
                }
                catch(Throwable throwable1) {
                    c.throwIfFatal(throwable1);
                    a.onError(new CompositeException(new Throwable[]{throwable0, throwable1}));
                    return;
                }
                a.onError(throwable0);
            }
        }
    }
}

