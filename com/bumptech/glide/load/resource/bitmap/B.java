package com.bumptech.glide.load.resource.bitmap;

import D2.r;
import D2.t;
import android.graphics.drawable.BitmapDrawable;
import com.bumptech.glide.load.EncodeStrategy;
import com.bumptech.glide.load.engine.X;
import com.bumptech.glide.load.engine.bitmap_recycle.d;
import java.io.File;

public final class b implements t {
    public final d a;
    public final t b;

    public b(d d0, t t0) {
        super();
        this.a = d0;
        this.b = t0;
    }

    public boolean encode(X x0, File file0, r r0) {
        e e0 = new e(((BitmapDrawable)x0.get()).getBitmap(), this.a);
        return this.b.encode(e0, file0, r0);
    }

    @Override  // D2.t
    public boolean encode(Object object0, File file0, r r0) {
        return this.encode(((X)object0), file0, r0);
    }

    @Override  // D2.t
    public EncodeStrategy getEncodeStrategy(r r0) {
        return this.b.getEncodeStrategy(r0);
    }
}

