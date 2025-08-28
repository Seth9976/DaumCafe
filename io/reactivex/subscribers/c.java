package io.reactivex.subscribers;

import F7.a;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.internal.subscriptions.EmptySubscription;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import oe.d;
import v7.o;

public final class c implements d, o {
    public final oe.c b;
    public d c;
    public boolean d;

    public c(oe.c c0) {
        super();
        this.b = c0;
    }

    @Override  // oe.d
    public void cancel() {
        try {
            this.c.cancel();
        }
        catch(Throwable throwable0) {
            io.reactivex.exceptions.c.throwIfFatal(throwable0);
            a.onError(throwable0);
        }
    }

    @Override  // v7.o
    public void onComplete() {
        if(this.d) {
            return;
        }
        this.d = true;
        oe.c c0 = this.b;
        if(this.c == null) {
            NullPointerException nullPointerException0 = new NullPointerException("Subscription not set!");
            try {
                c0.onSubscribe(EmptySubscription.INSTANCE);
            }
            catch(Throwable throwable0) {
                io.reactivex.exceptions.c.throwIfFatal(throwable0);
                a.onError(new CompositeException(new Throwable[]{nullPointerException0, throwable0}));
                return;
            }
            try {
                c0.onError(nullPointerException0);
            }
            catch(Throwable throwable1) {
                io.reactivex.exceptions.c.throwIfFatal(throwable1);
                a.onError(new CompositeException(new Throwable[]{nullPointerException0, throwable1}));
            }
            return;
        }
        try {
            c0.onComplete();
        }
        catch(Throwable throwable2) {
            io.reactivex.exceptions.c.throwIfFatal(throwable2);
            a.onError(throwable2);
        }
    }

    @Override  // v7.o
    public void onError(Throwable throwable0) {
        if(this.d) {
            a.onError(throwable0);
            return;
        }
        this.d = true;
        oe.c c0 = this.b;
        if(this.c == null) {
            NullPointerException nullPointerException0 = new NullPointerException("Subscription not set!");
            try {
                c0.onSubscribe(EmptySubscription.INSTANCE);
            }
            catch(Throwable throwable1) {
                io.reactivex.exceptions.c.throwIfFatal(throwable1);
                a.onError(new CompositeException(new Throwable[]{throwable0, nullPointerException0, throwable1}));
                return;
            }
            try {
                c0.onError(new CompositeException(new Throwable[]{throwable0, nullPointerException0}));
            }
            catch(Throwable throwable2) {
                io.reactivex.exceptions.c.throwIfFatal(throwable2);
                a.onError(new CompositeException(new Throwable[]{throwable0, nullPointerException0, throwable2}));
            }
            return;
        }
        if(throwable0 == null) {
            throwable0 = new NullPointerException("onError called with null. Null values are generally not allowed in 2.x operators and sources.");
        }
        try {
            c0.onError(throwable0);
        }
        catch(Throwable throwable3) {
            io.reactivex.exceptions.c.throwIfFatal(throwable3);
            a.onError(new CompositeException(new Throwable[]{throwable0, throwable3}));
        }
    }

    @Override  // v7.o
    public void onNext(Object object0) {
        if(this.d) {
            return;
        }
        oe.c c0 = this.b;
        if(this.c == null) {
            this.d = true;
            NullPointerException nullPointerException0 = new NullPointerException("Subscription not set!");
            try {
                c0.onSubscribe(EmptySubscription.INSTANCE);
            }
            catch(Throwable throwable0) {
                io.reactivex.exceptions.c.throwIfFatal(throwable0);
                a.onError(new CompositeException(new Throwable[]{nullPointerException0, throwable0}));
                return;
            }
            try {
                c0.onError(nullPointerException0);
            }
            catch(Throwable throwable1) {
                io.reactivex.exceptions.c.throwIfFatal(throwable1);
                a.onError(new CompositeException(new Throwable[]{nullPointerException0, throwable1}));
            }
            return;
        }
        if(object0 == null) {
            NullPointerException nullPointerException1 = new NullPointerException("onNext called with null. Null values are generally not allowed in 2.x operators and sources.");
            try {
                this.c.cancel();
            }
            catch(Throwable throwable2) {
                io.reactivex.exceptions.c.throwIfFatal(throwable2);
                this.onError(new CompositeException(new Throwable[]{nullPointerException1, throwable2}));
                return;
            }
            this.onError(nullPointerException1);
            return;
        }
        try {
            c0.onNext(object0);
        }
        catch(Throwable throwable3) {
            io.reactivex.exceptions.c.throwIfFatal(throwable3);
            try {
                this.c.cancel();
            }
            catch(Throwable throwable4) {
                io.reactivex.exceptions.c.throwIfFatal(throwable4);
                this.onError(new CompositeException(new Throwable[]{throwable3, throwable4}));
                return;
            }
            this.onError(throwable3);
        }
    }

    @Override  // v7.o
    public void onSubscribe(d d0) {
        if(SubscriptionHelper.validate(this.c, d0)) {
            try {
                this.c = d0;
                this.b.onSubscribe(this);
            }
            catch(Throwable throwable0) {
                io.reactivex.exceptions.c.throwIfFatal(throwable0);
                this.d = true;
                try {
                    d0.cancel();
                }
                catch(Throwable throwable1) {
                    io.reactivex.exceptions.c.throwIfFatal(throwable1);
                    a.onError(new CompositeException(new Throwable[]{throwable0, throwable1}));
                    return;
                }
                a.onError(throwable0);
            }
        }
    }

    @Override  // oe.d
    public void request(long v) {
        try {
            this.c.request(v);
        }
        catch(Throwable throwable0) {
            io.reactivex.exceptions.c.throwIfFatal(throwable0);
            try {
                this.c.cancel();
            }
            catch(Throwable throwable1) {
                io.reactivex.exceptions.c.throwIfFatal(throwable1);
                a.onError(new CompositeException(new Throwable[]{throwable0, throwable1}));
                return;
            }
            a.onError(throwable0);
        }
    }
}

