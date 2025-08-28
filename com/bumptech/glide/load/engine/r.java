package com.bumptech.glide.load.engine;

import D2.m;
import X2.f;
import android.util.Log;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.data.e;
import com.bumptech.glide.load.data.g;
import java.util.ArrayList;
import net.daum.android.cafe.widget.errorlayout.d;

public final class r implements f, i, Comparable, Runnable {
    public Object A;
    public DataSource B;
    public e C;
    public volatile j D;
    public volatile boolean E;
    public volatile boolean F;
    public boolean G;
    public final k b;
    public final ArrayList c;
    public final X2.k d;
    public final E e;
    public final androidx.core.util.i f;
    public final o g;
    public final q h;
    public com.bumptech.glide.j i;
    public m j;
    public Priority k;
    public O l;
    public int m;
    public int n;
    public z o;
    public D2.r p;
    public M q;
    public int r;
    public DecodeJob.Stage s;
    public DecodeJob.RunReason t;
    public long u;
    public boolean v;
    public Object w;
    public Thread x;
    public m y;
    public m z;

    public r(E e0, androidx.core.util.i i0) {
        super();
        this.b = new k();
        this.c = new ArrayList();
        this.d = X2.k.newInstance();
        this.g = new o();  // 初始化器: Ljava/lang/Object;-><init>()V
        this.h = new q();  // 初始化器: Ljava/lang/Object;-><init>()V
        this.e = e0;
        this.f = i0;
    }

    public final X a(Object object0, DataSource dataSource0) {
        X x0;
        Class class0 = object0.getClass();
        U u0 = this.b.c.getRegistry().getLoadPath(class0, this.b.g, this.b.k);
        D2.r r0 = this.p;
        boolean z = dataSource0 == DataSource.RESOURCE_DISK_CACHE || this.b.r;
        D2.q q0 = com.bumptech.glide.load.resource.bitmap.z.ALLOW_HARDWARE_CONFIG;
        Boolean boolean0 = (Boolean)r0.get(q0);
        if(boolean0 == null || boolean0.booleanValue() && !z) {
            r0 = new D2.r();
            r0.putAll(this.p);
            r0.set(q0, Boolean.valueOf(z));
        }
        g g0 = this.i.getRegistry().getRewinder(object0);
        try {
            x0 = u0.load(g0, r0, this.m, this.n, new n(this, dataSource0));
        }
        catch(Throwable throwable0) {
            g0.cleanup();
            throw throwable0;
        }
        g0.cleanup();
        return x0;
    }

    public final void b() {
        q q0;
        X x0;
        DataSource dataSource0;
        Object object0;
        e e0;
        W w0;
        if(Log.isLoggable("DecodeJob", 2)) {
            this.e(this.u, "Retrieved data", "data: " + this.A + ", cache key: " + this.y + ", fetcher: " + this.C);
        }
        try {
            w0 = null;
            e0 = this.C;
            object0 = this.A;
            dataSource0 = this.B;
            if(object0 == null) {
                e0.cleanup();
                goto label_22;
            }
        }
        catch(GlideException glideException0) {
            goto label_20;
        }
        try {
            long v = W2.m.getLogTime();
            x0 = this.a(object0, dataSource0);
            if(Log.isLoggable("DecodeJob", 2)) {
                this.e(v, "Decoded result " + x0, null);
            }
            goto label_17;
        }
        catch(Throwable throwable0) {
            try {
                e0.cleanup();
                throw throwable0;
            label_17:
                e0.cleanup();
                goto label_23;
            }
            catch(GlideException glideException0) {
            }
        }
    label_20:
        glideException0.setLoggingDetails(this.z, this.B);
        this.c.add(glideException0);
    label_22:
        x0 = null;
    label_23:
        if(x0 == null) {
            this.h();
        }
        else {
            DataSource dataSource1 = this.B;
            boolean z = this.G;
            if(x0 instanceof T) {
                ((T)x0).initialize();
            }
            if(((W)this.g.c) != null) {
                w0 = (W)W2.r.checkNotNull(((W)W.f.acquire()));
                w0.e = false;
                w0.d = true;
                w0.c = x0;
                x0 = w0;
            }
            this.j();
            this.q.onResourceReady(x0, dataSource1, z);
            this.s = DecodeJob.Stage.ENCODE;
            try {
                o o0 = this.g;
                if(((W)o0.c) != null) {
                    o0.a(this.e, this.p);
                }
                goto label_45;
            }
            catch(Throwable throwable2) {
                if(w0 != null) {
                    w0.a();
                }
                throw throwable2;
            label_45:
                if(w0 != null) {
                    w0.a();
                }
                q0 = this.h;
                __monitor_enter(q0);
            }
            try {
                q0.b = true;
                boolean z1 = q0.a();
                goto label_55;
            }
            catch(Throwable throwable3) {
                __monitor_exit(q0);
                throw throwable3;
            label_55:
                __monitor_exit(q0);
                if(z1) {
                    this.g();
                    return;
                }
            }
        }
        try {
            return;
        }
        catch(Throwable throwable1) {
        }
        throw throwable1;
    }

    public final j c() {
        k k0 = this.b;
        switch(l.b[this.s.ordinal()]) {
            case 1: {
                return new Y(k0, this);
            }
            case 2: {
                return new com.bumptech.glide.load.engine.f(k0.a(), k0, this);
            }
            case 3: {
                return new d0(k0, this);
            }
            case 4: {
                return null;
            }
            default: {
                throw new IllegalStateException("Unrecognized stage: " + this.s);
            }
        }
    }

    public void cancel() {
        this.F = true;
        j j0 = this.D;
        if(j0 != null) {
            j0.cancel();
        }
    }

    public int compareTo(r r0) {
        int v = this.k.ordinal() - r0.k.ordinal();
        return v == 0 ? this.r - r0.r : v;
    }

    @Override
    public int compareTo(Object object0) {
        return this.compareTo(((r)object0));
    }

    public final DecodeJob.Stage d(DecodeJob.Stage decodeJob$Stage0) {
        switch(l.b[decodeJob$Stage0.ordinal()]) {
            case 1: {
                return this.o.decodeCachedData() ? DecodeJob.Stage.DATA_CACHE : this.d(DecodeJob.Stage.DATA_CACHE);
            }
            case 2: {
                return this.v ? DecodeJob.Stage.FINISHED : DecodeJob.Stage.SOURCE;
            }
            case 3: 
            case 4: {
                return DecodeJob.Stage.FINISHED;
            }
            case 5: {
                return this.o.decodeCachedResource() ? DecodeJob.Stage.RESOURCE_CACHE : this.d(DecodeJob.Stage.RESOURCE_CACHE);
            }
            default: {
                throw new IllegalArgumentException("Unrecognized stage: " + decodeJob$Stage0);
            }
        }
    }

    public final void e(long v, String s, String s1) {
        StringBuilder stringBuilder0 = B.e.x(s, " in ");
        stringBuilder0.append(W2.m.getElapsedMillis(v));
        stringBuilder0.append(", load key: ");
        stringBuilder0.append(this.l);
        stringBuilder0.append((s1 == null ? "" : ", " + s1));
        stringBuilder0.append(", thread: ");
        stringBuilder0.append(Thread.currentThread().getName());
        Log.v("DecodeJob", stringBuilder0.toString());
    }

    public final void f() {
        this.j();
        GlideException glideException0 = new GlideException("Failed to load resource", new ArrayList(this.c));
        this.q.onLoadFailed(glideException0);
        q q0 = this.h;
        __monitor_enter(q0);
        try {
            q0.c = true;
            boolean z = q0.a();
        }
        catch(Throwable throwable0) {
            __monitor_exit(q0);
            throw throwable0;
        }
        __monitor_exit(q0);
        if(z) {
            this.g();
        }
    }

    public final void g() {
        __monitor_enter(this.h);
        this.h.b = false;
        this.h.a = false;
        this.h.c = false;
        __monitor_exit(this.h);
        this.g.a = null;
        this.g.b = null;
        this.g.c = null;
        this.b.c = null;
        this.b.d = null;
        this.b.n = null;
        this.b.g = null;
        this.b.k = null;
        this.b.i = null;
        this.b.o = null;
        this.b.j = null;
        this.b.p = null;
        this.b.a.clear();
        this.b.l = false;
        this.b.b.clear();
        this.b.m = false;
        this.E = false;
        this.i = null;
        this.j = null;
        this.p = null;
        this.k = null;
        this.l = null;
        this.q = null;
        this.s = null;
        this.D = null;
        this.x = null;
        this.y = null;
        this.A = null;
        this.B = null;
        this.C = null;
        this.u = 0L;
        this.F = false;
        this.w = null;
        this.c.clear();
        this.f.release(this);
    }

    @Override  // X2.f
    public X2.k getVerifier() {
        return this.d;
    }

    public final void h() {
        this.x = Thread.currentThread();
        this.u = W2.m.getLogTime();
        boolean z = false;
        while(!this.F && this.D != null) {
            z = this.D.startNext();
            if(z) {
                break;
            }
            this.s = this.d(this.s);
            this.D = this.c();
            if(this.s == DecodeJob.Stage.SOURCE) {
                this.t = DecodeJob.RunReason.SWITCH_TO_SOURCE_SERVICE;
                this.q.reschedule(this);
                return;
            }
            if(false) {
                break;
            }
        }
        if((this.s == DecodeJob.Stage.FINISHED || this.F) && !z) {
            this.f();
        }
    }

    public final void i() {
        switch(l.a[this.t.ordinal()]) {
            case 1: {
                this.s = this.d(DecodeJob.Stage.INITIALIZE);
                this.D = this.c();
                this.h();
                return;
            }
            case 2: {
                this.h();
                return;
            }
            case 3: {
                this.b();
                return;
            }
            default: {
                throw new IllegalStateException("Unrecognized run reason: " + this.t);
            }
        }
    }

    public final void j() {
        this.d.throwIfRecycled();
        if(this.E) {
            throw new IllegalStateException("Already notified", (this.c.isEmpty() ? null : ((Throwable)d.b(this.c, 1))));
        }
        this.E = true;
    }

    @Override  // com.bumptech.glide.load.engine.i
    public void onDataFetcherFailed(m m0, Exception exception0, e e0, DataSource dataSource0) {
        e0.cleanup();
        GlideException glideException0 = new GlideException("Fetching data failed", exception0);
        glideException0.setLoggingDetails(m0, dataSource0, e0.getDataClass());
        this.c.add(glideException0);
        if(Thread.currentThread() != this.x) {
            this.t = DecodeJob.RunReason.SWITCH_TO_SOURCE_SERVICE;
            this.q.reschedule(this);
            return;
        }
        this.h();
    }

    @Override  // com.bumptech.glide.load.engine.i
    public void onDataFetcherReady(m m0, Object object0, e e0, DataSource dataSource0, m m1) {
        this.y = m0;
        this.A = object0;
        this.C = e0;
        this.B = dataSource0;
        this.z = m1;
        this.G = m0 != this.b.a().get(0);
        if(Thread.currentThread() != this.x) {
            this.t = DecodeJob.RunReason.DECODE_DATA;
            this.q.reschedule(this);
            return;
        }
        this.b();
    }

    @Override  // com.bumptech.glide.load.engine.i
    public void reschedule() {
        this.t = DecodeJob.RunReason.SWITCH_TO_SOURCE_SERVICE;
        this.q.reschedule(this);
    }

    @Override
    public void run() {
        e e0;
        try {
            e0 = this.C;
            if(this.F) {
                this.f();
                if(e0 != null) {
                    goto label_4;
                }
                return;
            }
            goto label_6;
        }
        catch(CallbackException callbackException0) {
            throw callbackException0;
        }
        catch(Throwable throwable0) {
            goto label_11;
        }
    label_4:
        e0.cleanup();
        return;
        try {
        label_6:
            this.i();
            goto label_21;
        }
        catch(CallbackException callbackException0) {
        }
        catch(Throwable throwable0) {
            goto label_11;
        }
        try {
            throw callbackException0;
        label_11:
            if(Log.isLoggable("DecodeJob", 3)) {
                Log.d("DecodeJob", "DecodeJob threw unexpectedly, isCancelled: " + this.F + ", stage: " + this.s, throwable0);
            }
            if(this.s != DecodeJob.Stage.ENCODE) {
                this.c.add(throwable0);
                this.f();
            }
            throw throwable0;
        label_18:
            if(e0 == null) {
                throw throwable1;
            }
        }
        catch(Throwable throwable1) {
            goto label_18;
        }
        e0.cleanup();
        throw throwable1;
    label_21:
        if(e0 != null) {
            e0.cleanup();
        }
    }
}

