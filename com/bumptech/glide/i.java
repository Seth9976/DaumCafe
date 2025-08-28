package com.bumptech.glide;

import F2.r;
import F2.s;
import F2.v;
import G2.j;
import O2.a;
import Q2.e;
import android.os.Build.VERSION;
import androidx.collection.f;
import com.bumptech.glide.load.engine.G;
import com.bumptech.glide.load.engine.bitmap_recycle.b;
import com.bumptech.glide.load.engine.bitmap_recycle.d;
import com.bumptech.glide.request.h;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class i {
    public final f a;
    public final a b;
    public G c;
    public d d;
    public b e;
    public r f;
    public j g;
    public j h;
    public F2.a i;
    public v j;
    public e k;
    public int l;
    public com.bumptech.glide.b m;
    public j n;
    public boolean o;
    public List p;

    public i() {
        super();
        this.a = new f();
        this.b = new a(3);
        this.l = 4;
        this.m = new com.bumptech.glide.d();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public i addGlobalRequestListener(h h0) {
        if(this.p == null) {
            this.p = new ArrayList();
        }
        this.p.add(h0);
        return this;
    }

    public i setAnimationExecutor(j j0) {
        this.n = j0;
        return this;
    }

    public i setArrayPool(b b0) {
        this.e = b0;
        return this;
    }

    public i setBitmapPool(d d0) {
        this.d = d0;
        return this;
    }

    public i setConnectivityMonitorFactory(e e0) {
        this.k = e0;
        return this;
    }

    public i setDefaultRequestOptions(com.bumptech.glide.b b0) {
        this.m = (com.bumptech.glide.b)W2.r.checkNotNull(b0);
        return this;
    }

    public i setDefaultRequestOptions(com.bumptech.glide.request.i i0) {
        return this.setDefaultRequestOptions(new com.bumptech.glide.e(i0));
    }

    public i setDefaultTransitionOptions(Class class0, com.bumptech.glide.v v0) {
        this.a.put(class0, v0);
        return this;
    }

    public i setDiskCache(F2.a a0) {
        this.i = a0;
        return this;
    }

    public i setDiskCacheExecutor(j j0) {
        this.h = j0;
        return this;
    }

    public i setImageDecoderEnabledForBitmaps(boolean z) {
        com.bumptech.glide.f f0 = new com.bumptech.glide.f();  // 初始化器: Ljava/lang/Object;-><init>()V
        boolean z1 = z && Build.VERSION.SDK_INT >= 29;
        HashMap hashMap0 = (HashMap)this.b.a;
        Class class0 = com.bumptech.glide.f.class;
        if(z1) {
            hashMap0.put(class0, f0);
            return this;
        }
        hashMap0.remove(class0);
        return this;
    }

    public i setIsActiveResourceRetentionAllowed(boolean z) {
        this.o = z;
        return this;
    }

    public i setLogLevel(int v) {
        if(v < 2 || v > 6) {
            throw new IllegalArgumentException("Log level must be one of Log.VERBOSE, Log.DEBUG, Log.INFO, Log.WARN, or Log.ERROR");
        }
        this.l = v;
        return this;
    }

    public i setLogRequestOrigins(boolean z) {
        g g0 = new g();
        HashMap hashMap0 = (HashMap)this.b.a;
        Class class0 = g.class;
        if(z) {
            hashMap0.put(class0, g0);
            return this;
        }
        hashMap0.remove(class0);
        return this;
    }

    public i setMemoryCache(r r0) {
        this.f = r0;
        return this;
    }

    public i setMemorySizeCalculator(s s0) {
        return this.setMemorySizeCalculator(s0.build());
    }

    public i setMemorySizeCalculator(v v0) {
        this.j = v0;
        return this;
    }

    @Deprecated
    public i setResizeExecutor(j j0) {
        return this.setSourceExecutor(j0);
    }

    public i setSourceExecutor(j j0) {
        this.g = j0;
        return this;
    }
}

