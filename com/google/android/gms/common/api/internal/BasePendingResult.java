package com.google.android.gms.common.api.internal;

import C4.h;
import android.os.Looper;
import android.os.Message;
import com.google.android.gms.common.annotation.KeepName;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.r;
import com.google.android.gms.common.api.t;
import com.google.android.gms.common.api.u;
import com.google.android.gms.common.api.v;
import com.google.android.gms.common.api.w;
import com.google.android.gms.common.api.y;
import com.google.android.gms.common.api.z;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
import t4.C;
import t4.W0;
import t4.X0;
import t4.g;
import u4.s;

@KeepName
public abstract class BasePendingResult extends u {
    public final Object a;
    public final g b;
    public final WeakReference c;
    public final CountDownLatch d;
    public final ArrayList e;
    public w f;
    public final AtomicReference g;
    public v h;
    public Status i;
    public volatile boolean j;
    public boolean k;
    public boolean l;
    public volatile W0 m;
    public boolean n;
    public static final h o;
    public static final int zad;

    static {
        BasePendingResult.o = new h(1);
    }

    public BasePendingResult(Looper looper0) {
        super();
        this.a = new Object();
        this.d = new CountDownLatch(1);
        this.e = new ArrayList();
        this.g = new AtomicReference();
        this.n = false;
        this.b = new g(looper0);
        this.c = new WeakReference(null);
    }

    public BasePendingResult(r r0) {
        super();
        this.a = new Object();
        this.d = new CountDownLatch(1);
        this.e = new ArrayList();
        this.g = new AtomicReference();
        this.n = false;
        this.b = new g((r0 == null ? Looper.getMainLooper() : r0.getLooper()));
        this.c = new WeakReference(r0);
    }

    public final v a() {
        v v0;
        Object object0 = this.a;
        __monitor_enter(object0);
        try {
            s.checkState(!this.j, "Result has already been consumed.");
            s.checkState(this.isReady(), "Result is not ready.");
            v0 = this.h;
            this.h = null;
            this.f = null;
            this.j = true;
        }
        catch(Throwable throwable0) {
            __monitor_exit(object0);
            throw throwable0;
        }
        __monitor_exit(object0);
        X0 x00 = (X0)this.g.getAndSet(null);
        if(x00 != null) {
            x00.a.a.remove(this);
        }
        return (v)s.checkNotNull(v0);
    }

    @Override  // com.google.android.gms.common.api.u
    public final void addStatusListener(t t0) {
        s.checkArgument(t0 != null, "Callback cannot be null.");
        Object object0 = this.a;
        __monitor_enter(object0);
        try {
            if(this.isReady()) {
                ((C)t0).onComplete(this.i);
            }
            else {
                this.e.add(t0);
            }
        }
        catch(Throwable throwable0) {
            __monitor_exit(object0);
            throw throwable0;
        }
        __monitor_exit(object0);
    }

    @Override  // com.google.android.gms.common.api.u
    public final v await() {
        s.checkNotMainThread("await must not be called on the UI thread");
        boolean z = true;
        s.checkState(!this.j, "Result has already been consumed");
        if(this.m != null) {
            z = false;
        }
        s.checkState(z, "Cannot await if then() has been called.");
        try {
            this.d.await();
        }
        catch(InterruptedException unused_ex) {
            this.forceFailureUnlessReady(Status.RESULT_INTERRUPTED);
        }
        s.checkState(this.isReady(), "Result is not ready.");
        return this.a();
    }

    @Override  // com.google.android.gms.common.api.u
    public final v await(long v, TimeUnit timeUnit0) {
        if(v > 0L) {
            s.checkNotMainThread("await must not be called on the UI thread when time is greater than zero.");
        }
        boolean z = true;
        s.checkState(!this.j, "Result has already been consumed.");
        if(this.m != null) {
            z = false;
        }
        s.checkState(z, "Cannot await if then() has been called.");
        try {
            if(!this.d.await(v, timeUnit0)) {
                this.forceFailureUnlessReady(Status.RESULT_TIMEOUT);
            }
        }
        catch(InterruptedException unused_ex) {
            this.forceFailureUnlessReady(Status.RESULT_INTERRUPTED);
        }
        s.checkState(this.isReady(), "Result is not ready.");
        return this.a();
    }

    public final void b(v v0) {
        this.h = v0;
        this.i = v0.getStatus();
        this.d.countDown();
        if(this.k) {
            this.f = null;
        }
        else {
            w w0 = this.f;
            if(w0 != null) {
                this.b.removeMessages(2);
                v v1 = this.a();
                this.b.zaa(w0, v1);
            }
        }
        ArrayList arrayList0 = this.e;
        int v2 = arrayList0.size();
        for(int v3 = 0; v3 < v2; ++v3) {
            ((C)(((t)arrayList0.get(v3)))).onComplete(this.i);
        }
        arrayList0.clear();
    }

    @Override  // com.google.android.gms.common.api.u
    public void cancel() {
        Object object0 = this.a;
        __monitor_enter(object0);
        try {
            if(!this.k && !this.j) {
                this.k = true;
                this.b(this.createFailedResult(Status.RESULT_CANCELED));
                goto label_9;
            }
            goto label_11;
        }
        catch(Throwable throwable0) {
            __monitor_exit(object0);
            throw throwable0;
        }
    label_9:
        __monitor_exit(object0);
        return;
    label_11:
        __monitor_exit(object0);
    }

    public abstract v createFailedResult(Status arg1);

    @Deprecated
    public final void forceFailureUnlessReady(Status status0) {
        Object object0 = this.a;
        __monitor_enter(object0);
        try {
            if(!this.isReady()) {
                this.setResult(this.createFailedResult(status0));
                this.l = true;
            }
        }
        catch(Throwable throwable0) {
            __monitor_exit(object0);
            throw throwable0;
        }
        __monitor_exit(object0);
    }

    @Override  // com.google.android.gms.common.api.u
    public final boolean isCanceled() {
        __monitor_enter(this.a);
        __monitor_exit(this.a);
        return this.k;
    }

    public final boolean isReady() {
        return this.d.getCount() == 0L;
    }

    public final void setResult(v v0) {
        Object object0 = this.a;
        __monitor_enter(object0);
        try {
            if(!this.l && !this.k) {
                this.isReady();
                s.checkState(!this.isReady(), "Results have already been set");
                s.checkState(!this.j, "Result has already been consumed");
                this.b(v0);
                goto label_11;
            }
            goto label_13;
        }
        catch(Throwable throwable0) {
            __monitor_exit(object0);
            throw throwable0;
        }
    label_11:
        __monitor_exit(object0);
        return;
    label_13:
        __monitor_exit(object0);
    }

    @Override  // com.google.android.gms.common.api.u
    public final void setResultCallback(w w0) {
        Object object0 = this.a;
        __monitor_enter(object0);
        try {
            if(w0 != null) {
                boolean z = true;
                s.checkState(!this.j, "Result has already been consumed.");
                if(this.m != null) {
                    z = false;
                }
                s.checkState(z, "Cannot set callbacks if then() has been called.");
                if(!this.isCanceled()) {
                    if(this.isReady()) {
                        v v0 = this.a();
                        this.b.zaa(w0, v0);
                    }
                    else {
                        this.f = w0;
                    }
                    goto label_14;
                }
                goto label_16;
            }
            goto label_18;
        }
        catch(Throwable throwable0) {
            __monitor_exit(object0);
            throw throwable0;
        }
    label_14:
        __monitor_exit(object0);
        return;
    label_16:
        __monitor_exit(object0);
        return;
        try {
        label_18:
            this.f = null;
        }
        catch(Throwable throwable0) {
            __monitor_exit(object0);
            throw throwable0;
        }
        __monitor_exit(object0);
    }

    @Override  // com.google.android.gms.common.api.u
    public final void setResultCallback(w w0, long v, TimeUnit timeUnit0) {
        Object object0 = this.a;
        __monitor_enter(object0);
        try {
            if(w0 != null) {
                boolean z = true;
                s.checkState(!this.j, "Result has already been consumed.");
                if(this.m != null) {
                    z = false;
                }
                s.checkState(z, "Cannot set callbacks if then() has been called.");
                if(!this.isCanceled()) {
                    if(this.isReady()) {
                        v v1 = this.a();
                        this.b.zaa(w0, v1);
                    }
                    else {
                        this.f = w0;
                        long v2 = timeUnit0.toMillis(v);
                        Message message0 = this.b.obtainMessage(2, this);
                        this.b.sendMessageDelayed(message0, v2);
                    }
                    goto label_17;
                }
                goto label_19;
            }
            goto label_21;
        }
        catch(Throwable throwable0) {
            __monitor_exit(object0);
            throw throwable0;
        }
    label_17:
        __monitor_exit(object0);
        return;
    label_19:
        __monitor_exit(object0);
        return;
        try {
        label_21:
            this.f = null;
        }
        catch(Throwable throwable0) {
            __monitor_exit(object0);
            throw throwable0;
        }
        __monitor_exit(object0);
    }

    @Override  // com.google.android.gms.common.api.u
    public final z then(y y0) {
        z z1;
        boolean z = false;
        s.checkState(!this.j, "Result has already been consumed.");
        Object object0 = this.a;
        __monitor_enter(object0);
        try {
            s.checkState(this.m == null, "Cannot call then() twice.");
            if(this.f == null) {
                z = true;
            }
            s.checkState(z, "Cannot call then() if callbacks are set.");
            s.checkState(!this.k, "Cannot call then() if result was canceled.");
            this.n = true;
            this.m = new W0(this.c);
            z1 = this.m.then(y0);
            if(this.isReady()) {
                W0 w00 = this.m;
                v v0 = this.a();
                this.b.zaa(w00, v0);
            }
            else {
                this.f = this.m;
            }
        }
        catch(Throwable throwable0) {
            __monitor_exit(object0);
            throw throwable0;
        }
        __monitor_exit(object0);
        return z1;
    }

    public final void zak() {
        this.n = this.n || ((Boolean)BasePendingResult.o.get()).booleanValue();
    }

    public static void zal(v v0) {
    }

    public final boolean zam() {
        Object object0 = this.a;
        __monitor_enter(object0);
        try {
            if(((r)this.c.get()) == null || !this.n) {
                this.cancel();
            }
        }
        catch(Throwable throwable0) {
            __monitor_exit(object0);
            throw throwable0;
        }
        __monitor_exit(object0);
        return this.isCanceled();
    }

    public final void zan(X0 x00) {
        this.g.set(x00);
    }
}

