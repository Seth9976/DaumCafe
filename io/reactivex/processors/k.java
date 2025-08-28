package io.reactivex.processors;

import F7.a;
import io.reactivex.internal.util.NotificationLite;
import io.reactivex.internal.util.b;
import oe.d;

public final class k extends c {
    public final c c;
    public boolean d;
    public b e;
    public volatile boolean f;

    public k(c c0) {
        super();
        this.c = c0;
    }

    public final void e() {
        while(true) {
            __monitor_enter(this);
            b b0 = this.e;
            if(b0 == null) {
                break;
            }
            this.e = null;
            __monitor_exit(this);
            b0.accept(this.c);
        }
        this.d = false;
        __monitor_exit(this);
    }

    @Override  // io.reactivex.processors.c
    public Throwable getThrowable() {
        return this.c.getThrowable();
    }

    @Override  // io.reactivex.processors.c
    public boolean hasComplete() {
        return this.c.hasComplete();
    }

    @Override  // io.reactivex.processors.c
    public boolean hasSubscribers() {
        return this.c.hasSubscribers();
    }

    @Override  // io.reactivex.processors.c
    public boolean hasThrowable() {
        return this.c.hasThrowable();
    }

    @Override  // io.reactivex.processors.c
    public void onComplete() {
        if(this.f) {
            return;
        }
        __monitor_enter(this);
        try {
            if(!this.f) {
                this.f = true;
                if(this.d) {
                    b b0 = this.e;
                    if(b0 == null) {
                        b0 = new b(4);
                        this.e = b0;
                    }
                    b0.add(NotificationLite.complete());
                    goto label_11;
                }
                goto label_13;
            }
            goto label_21;
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
    label_11:
        __monitor_exit(this);
        return;
        try {
        label_13:
            this.d = true;
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
        __monitor_exit(this);
        this.c.onComplete();
        return;
    label_21:
        __monitor_exit(this);
    }

    @Override  // io.reactivex.processors.c
    public void onError(Throwable throwable0) {
        if(this.f) {
            a.onError(throwable0);
            return;
        }
        boolean z = true;
        __monitor_enter(this);
        try {
            if(!this.f) {
                this.f = true;
                if(this.d) {
                    b b0 = this.e;
                    if(b0 == null) {
                        b0 = new b(4);
                        this.e = b0;
                    }
                    b0.setFirst(NotificationLite.error(throwable0));
                    goto label_13;
                }
                goto label_15;
            }
            goto label_21;
        }
        catch(Throwable throwable1) {
            __monitor_exit(this);
            throw throwable1;
        }
    label_13:
        __monitor_exit(this);
        return;
        try {
        label_15:
            this.d = true;
            z = false;
        }
        catch(Throwable throwable1) {
            __monitor_exit(this);
            throw throwable1;
        }
    label_21:
        __monitor_exit(this);
        if(z) {
            a.onError(throwable0);
            return;
        }
        this.c.onError(throwable0);
    }

    @Override  // io.reactivex.processors.c
    public void onNext(Object object0) {
        if(this.f) {
            return;
        }
        __monitor_enter(this);
        try {
            if(!this.f) {
                if(this.d) {
                    b b0 = this.e;
                    if(b0 == null) {
                        b0 = new b(4);
                        this.e = b0;
                    }
                    b0.add(object0);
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
            this.d = true;
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
        __monitor_exit(this);
        this.c.onNext(object0);
        this.e();
        return;
    label_21:
        __monitor_exit(this);
    }

    @Override  // io.reactivex.processors.c
    public void onSubscribe(d d0) {
        boolean z = true;
        if(!this.f) {
            __monitor_enter(this);
            try {
                if(!this.f) {
                    if(this.d) {
                        b b0 = this.e;
                        if(b0 == null) {
                            b0 = new b(4);
                            this.e = b0;
                        }
                        b0.add(NotificationLite.subscription(d0));
                        goto label_10;
                    }
                    goto label_12;
                }
                goto label_18;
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
                this.d = true;
                z = false;
            }
            catch(Throwable throwable0) {
                __monitor_exit(this);
                throw throwable0;
            }
        label_18:
            __monitor_exit(this);
        }
        if(z) {
            d0.cancel();
            return;
        }
        this.c.onSubscribe(d0);
        this.e();
    }

    @Override  // v7.j
    public final void subscribeActual(oe.c c0) {
        this.c.subscribe(c0);
    }
}

