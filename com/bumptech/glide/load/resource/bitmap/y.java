package com.bumptech.glide.load.resource.bitmap;

import D2.r;
import D2.s;
import android.graphics.Bitmap;
import com.bumptech.glide.load.engine.X;

public final class Y implements s {
    public Y() {
        super();
    }

    public X decode(Bitmap bitmap0, int v, int v1, r r0) {
        return new com.bumptech.glide.load.resource.bitmap.X(bitmap0);
    }

    @Override  // D2.s
    public X decode(Object object0, int v, int v1, r r0) {
        return this.decode(((Bitmap)object0), v, v1, r0);
    }

    public boolean handles(Bitmap bitmap0, r r0) {
        return true;
    }

    @Override  // D2.s
    public boolean handles(Object object0, r r0) {
        return this.handles(((Bitmap)object0), r0);
    }
}

