package com.bumptech.glide.load.resource.bitmap;

import D2.s;
import W2.r;
import android.content.Context;
import android.content.res.Resources;
import com.bumptech.glide.load.engine.X;
import com.bumptech.glide.load.engine.bitmap_recycle.d;

public final class a implements s {
    public final s a;
    public final Resources b;

    public a(Context context0, s s0) {
        this(context0.getResources(), s0);
    }

    public a(Resources resources0, s s0) {
        super();
        this.b = (Resources)r.checkNotNull(resources0);
        this.a = (s)r.checkNotNull(s0);
    }

    @Deprecated
    public a(Resources resources0, d d0, s s0) {
        this(resources0, s0);
    }

    @Override  // D2.s
    public X decode(Object object0, int v, int v1, D2.r r0) {
        X x0 = this.a.decode(object0, v, v1, r0);
        return L.obtain(this.b, x0);
    }

    @Override  // D2.s
    public boolean handles(Object object0, D2.r r0) {
        return this.a.handles(object0, r0);
    }
}

