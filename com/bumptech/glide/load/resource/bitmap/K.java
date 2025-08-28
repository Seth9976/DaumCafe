package com.bumptech.glide.load.resource.bitmap;

import D2.m;
import android.graphics.Bitmap;
import com.bumptech.glide.load.engine.bitmap_recycle.d;
import java.security.MessageDigest;

public final class k extends f {
    public static final byte[] a;

    static {
        k.a = "com.bumptech.glide.load.resource.bitmap.CenterInside".getBytes(m.CHARSET);
    }

    public k() {
        super();
    }

    @Override  // com.bumptech.glide.load.resource.bitmap.f
    public final Bitmap a(d d0, Bitmap bitmap0, int v, int v1) {
        return W.centerInside(d0, bitmap0, v, v1);
    }

    @Override  // D2.m
    public boolean equals(Object object0) {
        return object0 instanceof k;
    }

    @Override  // D2.m
    public int hashCode() {
        return 0xD80CE6FA;
    }

    @Override  // com.bumptech.glide.load.resource.bitmap.f
    public void updateDiskCacheKey(MessageDigest messageDigest0) {
        messageDigest0.update(k.a);
    }
}

