package com.bumptech.glide.load.engine;

import G2.j;
import X2.f;
import X2.k;
import androidx.core.util.i;
import com.bumptech.glide.load.DataSource;
import java.util.ArrayList;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;

public final class M implements f, m {
    public static final J A;
    public final L b;
    public final k c;
    public final G d;
    public final i e;
    public final J f;
    public final G g;
    public final j h;
    public final j i;
    public final j j;
    public final j k;
    public final AtomicInteger l;
    public O m;
    public boolean n;
    public boolean o;
    public boolean p;
    public boolean q;
    public X r;
    public DataSource s;
    public boolean t;
    public GlideException u;
    public boolean v;
    public Q w;
    public r x;
    public volatile boolean y;
    public boolean z;

    static {
        M.A = new J();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public M(j j0, j j1, j j2, j j3, G g0, G g1, i i0) {
        super();
        this.b = new L(new ArrayList(2));
        this.c = k.newInstance();
        this.l = new AtomicInteger();
        this.h = j0;
        this.i = j1;
        this.j = j2;
        this.k = j3;
        this.g = g0;
        this.d = g1;
        this.e = i0;
        this.f = M.A;
    }

    public final void a(com.bumptech.glide.request.j j0, Executor executor0) {
        __monitor_enter(this);
        try {
            this.c.throwIfRecycled();
            this.b.getClass();
            K k0 = new K(j0, executor0);
            this.b.b.add(k0);
            if(this.t) {
                this.c(1);
                executor0.execute(new I(this, j0));
            }
            else if(this.v) {
                this.c(1);
                executor0.execute(new H(this, j0));
            }
            else {
                W2.r.checkArgument(!this.y, "Cannot add callbacks to a cancelled EngineJob");
            }
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
        __monitor_exit(this);
    }

    public final void b() {
        Q q0;
        __monitor_enter(this);
        try {
            this.c.throwIfRecycled();
            W2.r.checkArgument(this.d(), "Not yet complete!");
            int v = this.l.decrementAndGet();
            W2.r.checkArgument(v >= 0, "Can\'t decrement below 0");
            if(v == 0) {
                q0 = this.w;
                this.e();
            }
            else {
                q0 = null;
            }
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
        __monitor_exit(this);
        if(q0 != null) {
            q0.b();
        }
    }

    public final void c(int v) {
        __monitor_enter(this);
        try {
            W2.r.checkArgument(this.d(), "Not yet complete!");
            if(this.l.getAndAdd(v) == 0) {
                Q q0 = this.w;
                if(q0 != null) {
                    q0.a();
                }
            }
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
        __monitor_exit(this);
    }

    // 去混淆评级： 低(30)
    public final boolean d() {
        return this.v || this.t || this.y;
    }

    public final void e() {
        __monitor_enter(this);
        try {
            if(this.m == null) {
                throw new IllegalArgumentException();
            }
            this.b.b.clear();
            this.m = null;
            this.w = null;
            this.r = null;
            this.v = false;
            this.y = false;
            this.t = false;
            this.z = false;
            r r0 = this.x;
            q q0 = r0.h;
            __monitor_enter(q0);
            try {
                q0.a = true;
                boolean z = q0.a();
            }
            catch(Throwable throwable1) {
                __monitor_exit(q0);
                throw throwable1;
            }
            __monitor_exit(q0);
            if(z) {
                r0.g();
            }
            this.x = null;
            this.u = null;
            this.s = null;
            this.e.release(this);
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
        __monitor_exit(this);
    }

    public final void f(com.bumptech.glide.request.j j0) {
        __monitor_enter(this);
        try {
            this.c.throwIfRecycled();
            this.b.getClass();
            K k0 = new K(j0, W2.i.directExecutor());
            this.b.b.remove(k0);
            if(this.b.b.isEmpty()) {
                if(!this.d()) {
                    this.y = true;
                    this.x.cancel();
                    this.g.onEngineJobCancelled(this, this.m);
                }
                if((this.t || this.v) && this.l.get() == 0) {
                    this.e();
                }
            }
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
        __monitor_exit(this);
    }

    @Override  // X2.f
    public k getVerifier() {
        return this.c;
    }

    @Override  // com.bumptech.glide.load.engine.m
    public void onLoadFailed(GlideException glideException0) {
        O o0;
        __monitor_enter(this);
        this.u = glideException0;
        __monitor_exit(this);
        __monitor_enter(this);
        try {
            this.c.throwIfRecycled();
            if(!this.y) {
                if(this.b.b.isEmpty()) {
                    throw new IllegalStateException("Received an exception without any callbacks to notify");
                }
                if(this.v) {
                    throw new IllegalStateException("Already failed once");
                }
                this.v = true;
                o0 = this.m;
                this.b.getClass();
                ArrayList arrayList0 = new ArrayList(this.b.b);
                L l0 = new L(arrayList0);
                this.c(arrayList0.size() + 1);
                goto label_16;
            }
            goto label_26;
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
    label_16:
        __monitor_exit(this);
        this.g.onEngineJobComplete(this, o0, null);
        for(Object object0: l0) {
            H h0 = new H(this, ((K)object0).a);
            ((K)object0).b.execute(h0);
        }
        this.b();
        return;
        try {
        label_26:
            this.e();
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
        __monitor_exit(this);
    }

    @Override  // com.bumptech.glide.load.engine.m
    public void onResourceReady(X x0, DataSource dataSource0, boolean z) {
        __monitor_enter(this);
        this.r = x0;
        this.s = dataSource0;
        this.z = z;
        __monitor_exit(this);
        __monitor_enter(this);
        try {
            this.c.throwIfRecycled();
            if(!this.y) {
                if(this.b.b.isEmpty()) {
                    throw new IllegalStateException("Received a resource without any callbacks to notify");
                }
                if(this.t) {
                    throw new IllegalStateException("Already have resource");
                }
                this.w = this.f.build(this.r, this.n, this.m, this.d);
                this.t = true;
                this.b.getClass();
                ArrayList arrayList0 = new ArrayList(this.b.b);
                L l0 = new L(arrayList0);
                this.c(arrayList0.size() + 1);
                goto label_18;
            }
            goto label_28;
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
    label_18:
        __monitor_exit(this);
        this.g.onEngineJobComplete(this, this.m, this.w);
        for(Object object0: l0) {
            I i0 = new I(this, ((K)object0).a);
            ((K)object0).b.execute(i0);
        }
        this.b();
        return;
        try {
        label_28:
            this.r.recycle();
            this.e();
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
        __monitor_exit(this);
    }

    @Override  // com.bumptech.glide.load.engine.m
    public void reschedule(r r0) {
        j j0;
        if(this.o) {
            j0 = this.j;
        }
        else {
            j0 = this.p ? this.k : this.i;
        }
        j0.execute(r0);
    }

    public void start(r r0) {
        j j0;
        __monitor_enter(this);
        try {
            this.x = r0;
            r0.getClass();
            DecodeJob.Stage decodeJob$Stage0 = r0.d(DecodeJob.Stage.INITIALIZE);
            if(decodeJob$Stage0 == DecodeJob.Stage.RESOURCE_CACHE || decodeJob$Stage0 == DecodeJob.Stage.DATA_CACHE) {
                j0 = this.h;
            }
            else if(this.o) {
                j0 = this.j;
            }
            else if(this.p) {
                j0 = this.k;
            }
            else {
                j0 = this.i;
            }
            j0.execute(r0);
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
        __monitor_exit(this);
    }
}

