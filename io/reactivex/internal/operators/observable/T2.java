package io.reactivex.internal.operators.observable;

import B7.c;
import D7.a;
import io.reactivex.disposables.b;
import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.TimeUnit;
import v7.A;
import v7.H;
import v7.M;

public final class t2 extends A {
    public final a b;
    public final int c;
    public final long d;
    public final TimeUnit e;
    public final M f;
    public ObservableRefCount.RefConnection g;

    public t2(a a0) {
        this(a0, 1, 0L, TimeUnit.NANOSECONDS, null);
    }

    public t2(a a0, int v, long v1, TimeUnit timeUnit0, M m0) {
        super();
        this.b = a0;
        this.c = v;
        this.d = v1;
        this.e = timeUnit0;
        this.f = m0;
    }

    public final void d(ObservableRefCount.RefConnection observableRefCount$RefConnection0) {
        __monitor_enter(this);
        try {
            if(this.b instanceof j2) {
                if(this.g != null && this.g == observableRefCount$RefConnection0) {
                    this.g = null;
                    b b0 = observableRefCount$RefConnection0.timer;
                    if(b0 != null) {
                        b0.dispose();
                        observableRefCount$RefConnection0.timer = null;
                    }
                }
                long v = observableRefCount$RefConnection0.subscriberCount - 1L;
                observableRefCount$RefConnection0.subscriberCount = v;
                if(v == 0L) {
                    a a0 = this.b;
                    if(a0 instanceof b) {
                        ((b)a0).dispose();
                    }
                    else if(a0 instanceof c) {
                        ((c)a0).resetIf(((b)observableRefCount$RefConnection0.get()));
                    }
                }
            }
            else if(this.g != null && this.g == observableRefCount$RefConnection0) {
                b b1 = observableRefCount$RefConnection0.timer;
                if(b1 != null) {
                    b1.dispose();
                    observableRefCount$RefConnection0.timer = null;
                }
                long v1 = observableRefCount$RefConnection0.subscriberCount - 1L;
                observableRefCount$RefConnection0.subscriberCount = v1;
                if(v1 == 0L) {
                    this.g = null;
                    a a1 = this.b;
                    if(a1 instanceof b) {
                        ((b)a1).dispose();
                    }
                    else if(a1 instanceof c) {
                        ((c)a1).resetIf(((b)observableRefCount$RefConnection0.get()));
                    }
                }
            }
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
        __monitor_exit(this);
    }

    public final void e(ObservableRefCount.RefConnection observableRefCount$RefConnection0) {
        __monitor_enter(this);
        try {
            if(observableRefCount$RefConnection0.subscriberCount == 0L && observableRefCount$RefConnection0 == this.g) {
                this.g = null;
                b b0 = (b)observableRefCount$RefConnection0.get();
                DisposableHelper.dispose(observableRefCount$RefConnection0);
                a a0 = this.b;
                if(a0 instanceof b) {
                    ((b)a0).dispose();
                }
                else if(a0 instanceof c) {
                    if(b0 == null) {
                        observableRefCount$RefConnection0.disconnectedEarly = true;
                    }
                    else {
                        ((c)a0).resetIf(b0);
                    }
                }
            }
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
        __monitor_exit(this);
    }

    @Override  // v7.A
    public final void subscribeActual(H h0) {
        boolean z;
        ObservableRefCount.RefConnection observableRefCount$RefConnection0;
        __monitor_enter(this);
        try {
            observableRefCount$RefConnection0 = this.g;
            if(observableRefCount$RefConnection0 == null) {
                observableRefCount$RefConnection0 = new ObservableRefCount.RefConnection(this);
                this.g = observableRefCount$RefConnection0;
            }
            long v = observableRefCount$RefConnection0.subscriberCount;
            if(v == 0L) {
                b b0 = observableRefCount$RefConnection0.timer;
                if(b0 != null) {
                    b0.dispose();
                }
            }
            observableRefCount$RefConnection0.subscriberCount = v + 1L;
            if(observableRefCount$RefConnection0.connected || v + 1L != ((long)this.c)) {
                z = false;
            }
            else {
                z = true;
                observableRefCount$RefConnection0.connected = true;
            }
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
        __monitor_exit(this);
        ObservableRefCount.RefCountObserver observableRefCount$RefCountObserver0 = new ObservableRefCount.RefCountObserver(h0, this, observableRefCount$RefConnection0);
        this.b.subscribe(observableRefCount$RefCountObserver0);
        if(z) {
            this.b.connect(observableRefCount$RefConnection0);
        }
    }
}

