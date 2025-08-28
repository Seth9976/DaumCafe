package io.reactivex.internal.operators.flowable;

import B7.c;
import io.reactivex.disposables.b;
import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.TimeUnit;
import v7.M;
import v7.j;
import z7.a;

public final class z2 extends j {
    public final a c;
    public final int d;
    public final long e;
    public final TimeUnit f;
    public final M g;
    public FlowableRefCount.RefConnection h;

    public z2(a a0) {
        this(a0, 1, 0L, TimeUnit.NANOSECONDS, null);
    }

    public z2(a a0, int v, long v1, TimeUnit timeUnit0, M m0) {
        super();
        this.c = a0;
        this.d = v;
        this.e = v1;
        this.f = timeUnit0;
        this.g = m0;
    }

    public final void e(FlowableRefCount.RefConnection flowableRefCount$RefConnection0) {
        __monitor_enter(this);
        try {
            if(this.c instanceof n2) {
                if(this.h != null && this.h == flowableRefCount$RefConnection0) {
                    this.h = null;
                    b b0 = flowableRefCount$RefConnection0.timer;
                    if(b0 != null) {
                        b0.dispose();
                        flowableRefCount$RefConnection0.timer = null;
                    }
                }
                long v = flowableRefCount$RefConnection0.subscriberCount - 1L;
                flowableRefCount$RefConnection0.subscriberCount = v;
                if(v == 0L) {
                    a a0 = this.c;
                    if(a0 instanceof b) {
                        ((b)a0).dispose();
                    }
                    else if(a0 instanceof c) {
                        ((c)a0).resetIf(((b)flowableRefCount$RefConnection0.get()));
                    }
                }
            }
            else if(this.h != null && this.h == flowableRefCount$RefConnection0) {
                b b1 = flowableRefCount$RefConnection0.timer;
                if(b1 != null) {
                    b1.dispose();
                    flowableRefCount$RefConnection0.timer = null;
                }
                long v1 = flowableRefCount$RefConnection0.subscriberCount - 1L;
                flowableRefCount$RefConnection0.subscriberCount = v1;
                if(v1 == 0L) {
                    this.h = null;
                    a a1 = this.c;
                    if(a1 instanceof b) {
                        ((b)a1).dispose();
                    }
                    else if(a1 instanceof c) {
                        ((c)a1).resetIf(((b)flowableRefCount$RefConnection0.get()));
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

    public final void f(FlowableRefCount.RefConnection flowableRefCount$RefConnection0) {
        __monitor_enter(this);
        try {
            if(flowableRefCount$RefConnection0.subscriberCount == 0L && flowableRefCount$RefConnection0 == this.h) {
                this.h = null;
                b b0 = (b)flowableRefCount$RefConnection0.get();
                DisposableHelper.dispose(flowableRefCount$RefConnection0);
                a a0 = this.c;
                if(a0 instanceof b) {
                    ((b)a0).dispose();
                }
                else if(a0 instanceof c) {
                    if(b0 == null) {
                        flowableRefCount$RefConnection0.disconnectedEarly = true;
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

    @Override  // v7.j
    public final void subscribeActual(oe.c c0) {
        boolean z;
        FlowableRefCount.RefConnection flowableRefCount$RefConnection0;
        __monitor_enter(this);
        try {
            flowableRefCount$RefConnection0 = this.h;
            if(flowableRefCount$RefConnection0 == null) {
                flowableRefCount$RefConnection0 = new FlowableRefCount.RefConnection(this);
                this.h = flowableRefCount$RefConnection0;
            }
            long v = flowableRefCount$RefConnection0.subscriberCount;
            if(v == 0L) {
                b b0 = flowableRefCount$RefConnection0.timer;
                if(b0 != null) {
                    b0.dispose();
                }
            }
            flowableRefCount$RefConnection0.subscriberCount = v + 1L;
            if(flowableRefCount$RefConnection0.connected || v + 1L != ((long)this.d)) {
                z = false;
            }
            else {
                z = true;
                flowableRefCount$RefConnection0.connected = true;
            }
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
        __monitor_exit(this);
        FlowableRefCount.RefCountSubscriber flowableRefCount$RefCountSubscriber0 = new FlowableRefCount.RefCountSubscriber(c0, this, flowableRefCount$RefConnection0);
        this.c.subscribe(flowableRefCount$RefCountSubscriber0);
        if(z) {
            this.c.connect(flowableRefCount$RefConnection0);
        }
    }
}

