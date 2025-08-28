package com.bumptech.glide;

import T2.r;
import W2.k;
import W2.l;
import android.content.Context;
import android.content.ContextWrapper;
import android.widget.ImageView;
import com.bumptech.glide.load.engine.G;
import com.bumptech.glide.load.engine.bitmap_recycle.b;
import com.bumptech.glide.request.i;
import java.util.List;
import java.util.Map.Entry;
import java.util.Map;

public final class j extends ContextWrapper {
    public final b a;
    public final k b;
    public final T2.j c;
    public final com.bumptech.glide.b d;
    public final List e;
    public final Map f;
    public final G g;
    public final com.bumptech.glide.k h;
    public final int i;
    public i j;
    public static final a k;

    static {
        j.k = new a();
    }

    public j(Context context0, b b0, k k0, T2.j j0, com.bumptech.glide.b b1, Map map0, List list0, G g0, com.bumptech.glide.k k1, int v) {
        super(context0.getApplicationContext());
        this.a = b0;
        this.c = j0;
        this.d = b1;
        this.e = list0;
        this.f = map0;
        this.g = g0;
        this.h = k1;
        this.i = v;
        this.b = l.memorize(k0);
    }

    public r buildImageViewTarget(ImageView imageView0, Class class0) {
        return this.c.buildTarget(imageView0, class0);
    }

    public b getArrayPool() {
        return this.a;
    }

    public List getDefaultRequestListeners() {
        return this.e;
    }

    public i getDefaultRequestOptions() {
        __monitor_enter(this);
        try {
            if(this.j == null) {
                this.j = (i)this.d.build().lock();
            }
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
        __monitor_exit(this);
        return this.j;
    }

    public v getDefaultTransitionOptions(Class class0) {
        Map map0 = this.f;
        v v0 = (v)map0.get(class0);
        if(v0 == null) {
            for(Object object0: map0.entrySet()) {
                Map.Entry map$Entry0 = (Map.Entry)object0;
                if(((Class)map$Entry0.getKey()).isAssignableFrom(class0)) {
                    v0 = (v)map$Entry0.getValue();
                }
            }
        }
        return v0 == null ? j.k : v0;
    }

    public G getEngine() {
        return this.g;
    }

    public com.bumptech.glide.k getExperiments() {
        return this.h;
    }

    public int getLogLevel() {
        return this.i;
    }

    public n getRegistry() {
        return (n)this.b.get();
    }
}

