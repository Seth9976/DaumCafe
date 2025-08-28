package io.reactivex.subjects;

import io.reactivex.internal.util.NotificationLite;
import io.reactivex.internal.util.a;
import io.reactivex.internal.util.b;
import v7.H;

public final class i extends k implements a {
    public final k b;
    public boolean c;
    public b d;
    public volatile boolean e;

    public i(k k0) {
        super();
        this.b = k0;
    }

    public final void d() {
        while(true) {
            __monitor_enter(this);
            b b0 = this.d;
            if(b0 == null) {
                break;
            }
            this.d = null;
            __monitor_exit(this);
            b0.forEachWhile(this);
        }
        this.c = false;
        __monitor_exit(this);
    }

    @Override  // io.reactivex.subjects.k
    public Throwable getThrowable() {
        return this.b.getThrowable();
    }

    @Override  // io.reactivex.subjects.k
    public boolean hasComplete() {
        return this.b.hasComplete();
    }

    @Override  // io.reactivex.subjects.k
    public boolean hasObservers() {
        return this.b.hasObservers();
    }

    @Override  // io.reactivex.subjects.k
    public boolean hasThrowable() {
        return this.b.hasThrowable();
    }

    @Override  // io.reactivex.subjects.k
    public void onComplete() {
        if(this.e) {
            return;
        }
        __monitor_enter(this);
        try {
            if(!this.e) {
                this.e = true;
                if(this.c) {
                    b b0 = this.d;
                    if(b0 == null) {
                        b0 = new b(4);
                        this.d = b0;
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
            this.c = true;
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

    @Override  // io.reactivex.subjects.k
    public void onError(Throwable throwable0) {
        if(this.e) {
            F7.a.onError(throwable0);
            return;
        }
        boolean z = true;
        __monitor_enter(this);
        try {
            if(!this.e) {
                this.e = true;
                if(this.c) {
                    b b0 = this.d;
                    if(b0 == null) {
                        b0 = new b(4);
                        this.d = b0;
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
            this.c = true;
            z = false;
        }
        catch(Throwable throwable1) {
            __monitor_exit(this);
            throw throwable1;
        }
    label_21:
        __monitor_exit(this);
        if(z) {
            F7.a.onError(throwable0);
            return;
        }
        this.b.onError(throwable0);
    }

    @Override  // io.reactivex.subjects.k
    public void onNext(Object object0) {
        if(this.e) {
            return;
        }
        __monitor_enter(this);
        try {
            if(!this.e) {
                if(this.c) {
                    b b0 = this.d;
                    if(b0 == null) {
                        b0 = new b(4);
                        this.d = b0;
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
            this.c = true;
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
        __monitor_exit(this);
        this.b.onNext(object0);
        this.d();
        return;
    label_21:
        __monitor_exit(this);
    }

    @Override  // io.reactivex.subjects.k
    public void onSubscribe(io.reactivex.disposables.b b0) {
        boolean z = true;
        if(!this.e) {
            __monitor_enter(this);
            try {
                if(!this.e) {
                    if(this.c) {
                        b b1 = this.d;
                        if(b1 == null) {
                            b1 = new b(4);
                            this.d = b1;
                        }
                        b1.add(NotificationLite.disposable(b0));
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
                this.c = true;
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
            b0.dispose();
            return;
        }
        this.b.onSubscribe(b0);
        this.d();
    }

    @Override  // v7.A
    public final void subscribeActual(H h0) {
        this.b.subscribe(h0);
    }

    @Override  // io.reactivex.internal.util.a
    public boolean test(Object object0) {
        return NotificationLite.acceptFull(object0, this.b);
    }
}

