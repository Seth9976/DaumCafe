package com.bumptech.glide;

import T2.n;
import W2.r;
import W2.t;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.widget.ImageView;
import com.bumptech.glide.load.engine.G;
import com.bumptech.glide.load.engine.z;
import com.bumptech.glide.request.a;
import com.bumptech.glide.request.b;
import com.bumptech.glide.request.d;
import com.bumptech.glide.request.e;
import com.bumptech.glide.request.f;
import com.bumptech.glide.request.g;
import com.bumptech.glide.request.h;
import com.bumptech.glide.request.i;
import com.bumptech.glide.request.k;
import java.io.File;
import java.net.URL;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.Executor;

public final class q extends a implements l {
    public final Context B;
    public final u C;
    public final Class D;
    public final c E;
    public final j F;
    public v G;
    public Object H;
    public ArrayList I;
    public q J;
    public q K;
    public Float L;
    public boolean M;
    public boolean N;
    public boolean O;
    public static final i P;

    static {
        q.P = (i)((i)((i)new i().diskCacheStrategy(z.DATA)).priority(Priority.LOW)).skipMemoryCache(true);
    }

    public q(c c0, u u0, Class class0, Context context0) {
        super();
        this.M = true;
        this.E = c0;
        this.C = u0;
        this.D = class0;
        this.B = context0;
        this.G = u0.b.e.getDefaultTransitionOptions(class0);
        this.F = c0.e;
        for(Object object0: u0.j) {
            this.addListener(((h)object0));
        }
        this.apply(u0.k);
    }

    public q addListener(h h0) {
        if(this.w) {
            return this.clone().addListener(h0);
        }
        if(h0 != null) {
            if(this.I == null) {
                this.I = new ArrayList();
            }
            this.I.add(h0);
        }
        this.e();
        return this;
    }

    public q apply(a a0) {
        r.checkNotNull(a0);
        return (q)super.apply(a0);
    }

    @Override  // com.bumptech.glide.request.a
    public a apply(a a0) {
        return this.apply(a0);
    }

    public q clone() {
        q q0 = (q)super.clone();
        q0.G = q0.G.clone();
        if(q0.I != null) {
            q0.I = new ArrayList(q0.I);
        }
        q q1 = q0.J;
        if(q1 != null) {
            q0.J = q1.clone();
        }
        q q2 = q0.K;
        if(q2 != null) {
            q0.K = q2.clone();
        }
        return q0;
    }

    @Override  // com.bumptech.glide.request.a
    public a clone() {
        return this.clone();
    }

    @Override  // com.bumptech.glide.request.a
    public Object clone() {
        return this.clone();
    }

    @Deprecated
    public n downloadOnly(n n0) {
        return this.j().into(n0);
    }

    @Deprecated
    public d downloadOnly(int v, int v1) {
        return this.j().submit(v, v1);
    }

    // 去混淆评级： 中等(90)
    @Override  // com.bumptech.glide.request.a
    public boolean equals(Object object0) {
        return object0 instanceof q && super.equals(((q)object0)) && Objects.equals(this.D, ((q)object0).D) && this.G.equals(((q)object0).G) && Objects.equals(this.H, ((q)object0).H) && Objects.equals(this.I, ((q)object0).I) && Objects.equals(this.J, ((q)object0).J) && Objects.equals(this.K, ((q)object0).K) && Objects.equals(this.L, ((q)object0).L) && this.M == ((q)object0).M && this.N == ((q)object0).N;
    }

    public q error(q q0) {
        if(this.w) {
            return this.clone().error(q0);
        }
        this.K = q0;
        this.e();
        return this;
    }

    public q error(Object object0) {
        return object0 == null ? this.error(null) : this.error(this.clone().error(null).thumbnail(null).load(object0));
    }

    @Override  // com.bumptech.glide.request.a
    public int hashCode() {
        return t.hashCode(this.N, t.hashCode(this.M, t.hashCode(this.L, t.hashCode(this.K, t.hashCode(this.J, t.hashCode(this.I, t.hashCode(this.H, t.hashCode(this.G, t.hashCode(this.D, super.hashCode())))))))));
    }

    public final e i(int v, int v1, n n0, Priority priority0, v v2, a a0, f f0, g g0, Object object0, Executor executor0) {
        e e1;
        e e0;
        f f1;
        if(this.K == null) {
            e0 = null;
            f1 = f0;
        }
        else {
            f1 = new b(object0, f0);
            e0 = f1;
        }
        q q0 = this.J;
        if(q0 != null) {
            if(this.O) {
                throw new IllegalStateException("You cannot use a request as both the main request and a thumbnail, consider using clone() on the request(s) passed to thumbnail()");
            }
            v v3 = q0.M ? v2 : q0.G;
            Priority priority1 = q0.isPrioritySet() ? this.J.getPriority() : this.k(priority0);
            int v4 = this.J.getOverrideWidth();
            int v5 = this.J.getOverrideHeight();
            if(t.isValidDimensions(v, v1) && !this.J.isValidOverride()) {
                v4 = a0.getOverrideWidth();
                v5 = a0.getOverrideHeight();
            }
            com.bumptech.glide.request.l l0 = new com.bumptech.glide.request.l(object0, f1);
            e1 = l0;
            k k0 = this.n(v, v1, n0, priority0, v2, a0, l0, g0, object0, executor0);
            this.O = true;
            e e2 = this.J.i(v4, v5, n0, priority1, v3, this.J, ((f)e1), g0, object0, executor0);
            this.O = false;
            ((com.bumptech.glide.request.l)e1).setRequests(k0, e2);
        }
        else if(this.L != null) {
            com.bumptech.glide.request.l l1 = new com.bumptech.glide.request.l(object0, f1);
            k k1 = this.n(v, v1, n0, priority0, v2, a0, l1, g0, object0, executor0);
            a a1 = a0.clone().sizeMultiplier(((float)this.L));
            l1.setRequests(k1, this.n(v, v1, n0, this.k(priority0), v2, a1, l1, g0, object0, executor0));
            e1 = l1;
        }
        else {
            e1 = this.n(v, v1, n0, priority0, v2, a0, f1, g0, object0, executor0);
        }
        if(e0 == null) {
            return e1;
        }
        int v6 = this.K.getOverrideWidth();
        int v7 = this.K.getOverrideHeight();
        if(t.isValidDimensions(v, v1) && !this.K.isValidOverride()) {
            v6 = a0.getOverrideWidth();
            v7 = a0.getOverrideHeight();
        }
        ((b)e0).setRequests(e1, this.K.i(v6, v7, n0, this.K.getPriority(), this.K.G, this.K, ((f)e0), g0, object0, executor0));
        return e0;
    }

    public n into(n n0) {
        this.l(n0, null, this, W2.i.mainThreadExecutor());
        return n0;
    }

    public T2.r into(ImageView imageView0) {
        a a0;
        t.assertMainThread();
        r.checkNotNull(imageView0);
        if(this.isTransformationSet() || !this.isTransformationAllowed() || imageView0.getScaleType() == null) {
            a0 = this;
        }
        else {
            switch(p.a[imageView0.getScaleType().ordinal()]) {
                case 1: {
                    a0 = this.clone().optionalCenterCrop();
                    break;
                }
                case 2: {
                    a0 = this.clone().optionalCenterInside();
                    break;
                }
                case 3: 
                case 4: 
                case 5: {
                    a0 = this.clone().optionalFitCenter();
                    break;
                }
                case 6: {
                    a0 = this.clone().optionalCenterInside();
                    break;
                }
                default: {
                    a0 = this;
                }
            }
        }
        T2.r r0 = this.F.buildImageViewTarget(imageView0, this.D);
        this.l(r0, null, a0, W2.i.mainThreadExecutor());
        return r0;
    }

    @Deprecated
    public d into(int v, int v1) {
        return this.submit(v, v1);
    }

    public final q j() {
        q q0 = new q(this.E, this.C, File.class, this.B);
        q0.H = this.H;
        q0.N = this.N;
        q0.apply(this);
        return q0.apply(q.P);
    }

    public final Priority k(Priority priority0) {
        switch(p.b[priority0.ordinal()]) {
            case 1: {
                return Priority.NORMAL;
            }
            case 2: {
                return Priority.HIGH;
            }
            case 3: 
            case 4: {
                return Priority.IMMEDIATE;
            }
            default: {
                throw new IllegalArgumentException("unknown priority: " + this.getPriority());
            }
        }
    }

    public final void l(n n0, g g0, a a0, Executor executor0) {
        r.checkNotNull(n0);
        if(!this.N) {
            throw new IllegalArgumentException("You must call #load() before calling #into()");
        }
        Object object0 = new Object();
        e e0 = this.i(a0.getOverrideWidth(), a0.getOverrideHeight(), n0, a0.getPriority(), this.G, a0, null, g0, object0, executor0);
        e e1 = n0.getRequest();
        if(e0.isEquivalentTo(e1) && (a0.isMemoryCacheable() || !e1.isComplete())) {
            if(!((e)r.checkNotNull(e1)).isRunning()) {
                e1.begin();
            }
            return;
        }
        this.C.clear(n0);
        n0.setRequest(e0);
        u u0 = this.C;
        __monitor_enter(u0);
        try {
            u0.g.track(n0);
            u0.e.runRequest(e0);
        }
        catch(Throwable throwable0) {
            __monitor_exit(u0);
            throw throwable0;
        }
        __monitor_exit(u0);
    }

    public q listener(h h0) {
        if(this.w) {
            return this.clone().listener(h0);
        }
        this.I = null;
        return this.addListener(h0);
    }

    public q load(Bitmap bitmap0) {
        return this.m(bitmap0).apply(i.diskCacheStrategyOf(z.NONE));
    }

    public q load(Drawable drawable0) {
        return this.m(drawable0).apply(i.diskCacheStrategyOf(z.NONE));
    }

    public q load(Uri uri0) {
        q q0 = this.m(uri0);
        return uri0 == null || !"android.resource".equals(uri0.getScheme()) ? q0 : ((q)((q)q0.theme(this.B.getTheme())).signature(V2.a.obtain(this.B)));
    }

    public q load(File file0) {
        return this.m(file0);
    }

    public q load(Integer integer0) {
        return (q)((q)this.m(integer0).theme(this.B.getTheme())).signature(V2.a.obtain(this.B));
    }

    public q load(Object object0) {
        return this.m(object0);
    }

    public q load(String s) {
        return this.m(s);
    }

    @Deprecated
    public q load(URL uRL0) {
        return this.m(uRL0);
    }

    public q load(byte[] arr_b) {
        q q0 = this.m(arr_b);
        if(!q0.isDiskCacheStrategySet()) {
            q0 = q0.apply(i.diskCacheStrategyOf(z.NONE));
        }
        return q0.isSkipMemoryCacheSet() ? q0 : q0.apply(i.skipMemoryCacheOf(true));
    }

    @Override  // com.bumptech.glide.l
    public Object load(Bitmap bitmap0) {
        return this.load(bitmap0);
    }

    @Override  // com.bumptech.glide.l
    public Object load(Drawable drawable0) {
        return this.load(drawable0);
    }

    @Override  // com.bumptech.glide.l
    public Object load(Uri uri0) {
        return this.load(uri0);
    }

    @Override  // com.bumptech.glide.l
    public Object load(File file0) {
        return this.load(file0);
    }

    @Override  // com.bumptech.glide.l
    public Object load(Integer integer0) {
        return this.load(integer0);
    }

    @Override  // com.bumptech.glide.l
    public Object load(Object object0) {
        return this.load(object0);
    }

    @Override  // com.bumptech.glide.l
    public Object load(String s) {
        return this.load(s);
    }

    @Override  // com.bumptech.glide.l
    @Deprecated
    public Object load(URL uRL0) {
        return this.load(uRL0);
    }

    @Override  // com.bumptech.glide.l
    public Object load(byte[] arr_b) {
        return this.load(arr_b);
    }

    public final q m(Object object0) {
        if(this.w) {
            return this.clone().m(object0);
        }
        this.H = object0;
        this.N = true;
        this.e();
        return this;
    }

    public final k n(int v, int v1, n n0, Priority priority0, v v2, a a0, f f0, g g0, Object object0, Executor executor0) {
        Object object1 = this.H;
        ArrayList arrayList0 = this.I;
        G g1 = this.F.getEngine();
        return k.obtain(this.B, this.F, object0, object1, this.D, a0, v, v1, priority0, n0, g0, arrayList0, f0, g1, v2.b, executor0);
    }

    public n preload() {
        return this.preload(0x80000000, 0x80000000);
    }

    public n preload(int v, int v1) {
        return this.into(T2.l.obtain(this.C, v, v1));
    }

    public d submit() {
        return this.submit(0x80000000, 0x80000000);
    }

    public d submit(int v, int v1) {
        d d0 = new g(v, v1);
        this.l(d0, ((g)d0), this, W2.i.directExecutor());
        return d0;
    }

    @Deprecated
    public q thumbnail(float f) {
        if(this.w) {
            return this.clone().thumbnail(f);
        }
        if(f < 0.0f || f > 1.0f) {
            throw new IllegalArgumentException("sizeMultiplier must be between 0 and 1");
        }
        this.L = f;
        this.e();
        return this;
    }

    public q thumbnail(q q0) {
        if(this.w) {
            return this.clone().thumbnail(q0);
        }
        this.J = q0;
        this.e();
        return this;
    }

    public q thumbnail(List list0) {
        q q0 = null;
        if(list0 != null && !list0.isEmpty()) {
            for(int v = list0.size() - 1; v >= 0; --v) {
                q q1 = (q)list0.get(v);
                if(q1 != null) {
                    q0 = q0 == null ? q1 : q1.thumbnail(q0);
                }
            }
            return this.thumbnail(q0);
        }
        return this.thumbnail(null);
    }

    public q thumbnail(q[] arr_q) {
        return arr_q == null || arr_q.length == 0 ? this.thumbnail(null) : this.thumbnail(Arrays.asList(arr_q));
    }

    public q transition(v v0) {
        if(this.w) {
            return this.clone().transition(v0);
        }
        this.G = (v)r.checkNotNull(v0);
        this.M = false;
        this.e();
        return this;
    }
}

