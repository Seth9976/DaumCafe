package com.bumptech.glide.load.resource.bitmap;

import W2.r;
import W2.t;
import android.graphics.Bitmap;
import com.bumptech.glide.load.engine.T;
import com.bumptech.glide.load.engine.X;
import com.bumptech.glide.load.engine.bitmap_recycle.d;

public final class e implements T, X {
    public final Bitmap b;
    public final d c;

    public e(Bitmap bitmap0, d d0) {
        super();
        this.b = (Bitmap)r.checkNotNull(bitmap0, "Bitmap must not be null");
        this.c = (d)r.checkNotNull(d0, "BitmapPool must not be null");
    }

    public Bitmap get() {
        return this.b;
    }

    @Override  // com.bumptech.glide.load.engine.X
    public Object get() {
        return this.get();
    }

    @Override  // com.bumptech.glide.load.engine.X
    public Class getResourceClass() {
        return Bitmap.class;
    }

    @Override  // com.bumptech.glide.load.engine.X
    public int getSize() {
        return t.getBitmapByteSize(this.b);
    }

    @Override  // com.bumptech.glide.load.engine.T
    public void initialize() {
        this.b.prepareToDraw();
    }

    public static e obtain(Bitmap bitmap0, d d0) {
        return bitmap0 == null ? null : new e(bitmap0, d0);
    }

    @Override  // com.bumptech.glide.load.engine.X
    public void recycle() {
        this.c.put(this.b);
    }
}

