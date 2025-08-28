package com.bumptech.glide.load.resource.bitmap;

import D2.m;
import android.graphics.Bitmap;
import com.bumptech.glide.load.engine.bitmap_recycle.d;
import java.security.MessageDigest;

public final class l extends f {
    public static final byte[] a;

    static {
        l.a = "com.bumptech.glide.load.resource.bitmap.CircleCrop.1".getBytes(m.CHARSET);
    }

    public l() {
        super();
    }

    @Override  // com.bumptech.glide.load.resource.bitmap.f
    public final Bitmap a(d d0, Bitmap bitmap0, int v, int v1) {
        return W.circleCrop(d0, bitmap0, v, v1);
    }

    @Override  // D2.m
    public boolean equals(Object object0) {
        return object0 instanceof l;
    }

    @Override  // D2.m
    public int hashCode() {
        return 1101716364;
    }

    @Override  // com.bumptech.glide.load.resource.bitmap.f
    public void updateDiskCacheKey(MessageDigest messageDigest0) {
        messageDigest0.update(l.a);
    }
}

