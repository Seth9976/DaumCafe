package io.reactivex.subscribers;

import F7.a;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.NotificationLite;
import io.reactivex.internal.util.b;
import oe.c;
import v7.o;

public final class d implements oe.d, o {
    public final c b;
    public final boolean c;
    public oe.d d;
    public boolean e;
    public b f;
    public volatile boolean g;

    public d(c c0) {
        this(c0, false);
    }

    public d(c c0, boolean z) {
        super();
        this.b = c0;
        this.c = z;
    }

    @Override  // oe.d
    public void cancel() {
        this.d.cancel();
    }

    @Override  // v7.o
    public void onComplete() {
        if(this.g) {
            return;
        }
        __monitor_enter(this);
        try {
            if(!this.g) {
                if(this.e) {
                    b b0 = this.f;
                    if(b0 == null) {
                        b0 = new b(4);
                        this.f = b0;
                    }
                    b0.add(NotificationLite.complete());
                    goto label_10;
                }
                goto label_12;
            }
            goto label_21;
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
    label_10:
        __monitor_exit(this);
        return;
        try {
        label_12:
            this.g = true;
            this.e = true;
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
        __monitor_exit(this);
        this.b.onComplete();
        return;
    label_21:
        __monitor_exit(this);
    }

    @Override  // v7.o
    public void onError(Throwable throwable0) {
        if(this.g) {
            a.onError(throwable0);
            return;
        }
        boolean z = true;
        __monitor_enter(this);
        try {
            if(!this.g) {
                if(this.e) {
                    this.g = true;
                    b b0 = this.f;
                    if(b0 == null) {
                        b0 = new b(4);
                        this.f = b0;
                    }
                    Object object0 = NotificationLite.error(throwable0);
                    if(this.c) {
                        b0.add(object0);
                    }
                    else {
                        b0.setFirst(object0);
                    }
                    goto label_17;
                }
                goto label_19;
            }
            goto label_26;
        }
        catch(Throwable throwable1) {
            __monitor_exit(this);
            throw throwable1;
        }
    label_17:
        __monitor_exit(this);
        return;
        try {
        label_19:
            this.g = true;
            this.e = true;
            z = false;
        }
        catch(Throwable throwable1) {
            __monitor_exit(this);
            throw throwable1;
        }
    label_26:
        __monitor_exit(this);
        if(z) {
            a.onError(throwable0);
            return;
        }
        this.b.onError(throwable0);
    }

    @Override  // v7.o
    public void onNext(Object object0) {
        if(this.g) {
            return;
        }
        if(object0 == null) {
            this.d.cancel();
            this.onError(new NullPointerException("onNext called with null. Null values are generally not allowed in 2.x operators and sources."));
            return;
        }
        __monitor_enter(this);
        try {
            if(!this.g) {
                if(this.e) {
                    b b0 = this.f;
                    if(b0 == null) {
                        b0 = new b(4);
                        this.f = b0;
                    }
                    b0.add(object0);
                    goto label_14;
                }
                goto label_16;
            }
            goto label_33;
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
    label_14:
        __monitor_exit(this);
        return;
        try {
        label_16:
            this.e = true;
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
        __monitor_exit(this);
        this.b.onNext(object0);
        do {
            __monitor_enter(this);
            b b1 = this.f;
            if(b1 == null) {
                this.e = false;
                __monitor_exit(this);
                return;
            }
            this.f = null;
            __monitor_exit(this);
        }
        while(!b1.accept(this.b));
        return;
    label_33:
        __monitor_exit(this);
    }

    @Override  // v7.o
    public void onSubscribe(oe.d d0) {
        if(SubscriptionHelper.validate(this.d, d0)) {
            this.d = d0;
            this.b.onSubscribe(this);
        }
    }

    @Override  // oe.d
    public void request(long v) {
        this.d.request(v);
    }
}

