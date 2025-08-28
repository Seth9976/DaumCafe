package com.bumptech.glide.load.engine.bitmap_recycle;

import android.graphics.Bitmap.Config;
import android.graphics.Bitmap;

public class e implements d {
    public e() {
        super();
    }

    @Override  // com.bumptech.glide.load.engine.bitmap_recycle.d
    public void clearMemory() {
    }

    @Override  // com.bumptech.glide.load.engine.bitmap_recycle.d
    public Bitmap get(int v, int v1, Bitmap.Config bitmap$Config0) {
        return Bitmap.createBitmap(v, v1, bitmap$Config0);
    }

    @Override  // com.bumptech.glide.load.engine.bitmap_recycle.d
    public Bitmap getDirty(int v, int v1, Bitmap.Config bitmap$Config0) {
        return this.get(v, v1, bitmap$Config0);
    }

    @Override  // com.bumptech.glide.load.engine.bitmap_recycle.d
    public long getMaxSize() {
        return 0L;
    }

    @Override  // com.bumptech.glide.load.engine.bitmap_recycle.d
    public void put(Bitmap bitmap0) {
        bitmap0.recycle();
    }

    @Override  // com.bumptech.glide.load.engine.bitmap_recycle.d
    public void setSizeMultiplier(float f) {
    }

    @Override  // com.bumptech.glide.load.engine.bitmap_recycle.d
    public void trimMemory(int v) {
    }
}

