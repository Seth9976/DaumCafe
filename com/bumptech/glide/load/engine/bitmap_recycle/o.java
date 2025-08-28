package com.bumptech.glide.load.engine.bitmap_recycle;

import android.annotation.SuppressLint;
import android.graphics.Bitmap.Config;
import android.graphics.Bitmap;
import android.util.Log;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

public final class o implements d {
    public final u a;
    public final Set b;
    public final long c;
    public final n d;
    public long e;
    public long f;
    public int g;
    public int h;
    public int i;
    public int j;
    public static final Bitmap.Config k;

    static {
        o.k = Bitmap.Config.ARGB_8888;
    }

    public o(long v) {
        u u0 = new u();
        HashSet hashSet0 = new HashSet(Arrays.asList(Bitmap.Config.values()));
        hashSet0.add(null);
        hashSet0.remove(Bitmap.Config.HARDWARE);
        this(v, u0, Collections.unmodifiableSet(hashSet0));
    }

    public o(long v, u u0, Set set0) {
        super();
        this.c = v;
        this.e = v;
        this.a = u0;
        this.b = set0;
        this.d = new n();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public o(long v, Set set0) {
        this(v, new u(), set0);
    }

    public final void a() {
        Log.v("LruBitmapPool", "Hits=" + this.g + ", misses=" + this.h + ", puts=" + this.i + ", evictions=" + this.j + ", currentSize=" + this.f + ", maxSize=" + this.e + "\nStrategy=" + this.a);
    }

    public final Bitmap b(int v, int v1, Bitmap.Config bitmap$Config0) {
        Bitmap bitmap0;
        __monitor_enter(this);
        try {
            if(bitmap$Config0 == Bitmap.Config.HARDWARE) {
                throw new IllegalArgumentException("Cannot create a mutable Bitmap with config: " + bitmap$Config0 + ". Consider setting Downsampler#ALLOW_HARDWARE_CONFIG to false in your RequestOptions and/or in GlideBuilder.setDefaultRequestOptions");
            }
            bitmap0 = this.a.get(v, v1, (bitmap$Config0 == null ? o.k : bitmap$Config0));
            if(bitmap0 == null) {
                if(Log.isLoggable("LruBitmapPool", 3)) {
                    Log.d("LruBitmapPool", "Missing bitmap=" + this.a.logBitmap(v, v1, bitmap$Config0));
                }
                ++this.h;
            }
            else {
                ++this.g;
                this.f -= (long)this.a.getSize(bitmap0);
                this.d.remove(bitmap0);
                bitmap0.setHasAlpha(true);
                bitmap0.setPremultiplied(true);
            }
            if(Log.isLoggable("LruBitmapPool", 2)) {
                Log.v("LruBitmapPool", "Get bitmap=" + this.a.logBitmap(v, v1, bitmap$Config0));
            }
            if(Log.isLoggable("LruBitmapPool", 2)) {
                this.a();
            }
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
        __monitor_exit(this);
        return bitmap0;
    }

    public final void c(long v) {
        __monitor_enter(this);
        while(this.f > v) {
            try {
                Bitmap bitmap0 = this.a.removeLast();
                if(bitmap0 != null) {
                    this.d.remove(bitmap0);
                    this.f -= (long)this.a.getSize(bitmap0);
                    ++this.j;
                    if(Log.isLoggable("LruBitmapPool", 3)) {
                        Log.d("LruBitmapPool", "Evicting bitmap=" + this.a.logBitmap(bitmap0));
                    }
                    if(Log.isLoggable("LruBitmapPool", 2)) {
                        this.a();
                    }
                    bitmap0.recycle();
                    continue;
                }
                if(Log.isLoggable("LruBitmapPool", 5)) {
                    Log.w("LruBitmapPool", "Size mismatch, resetting");
                    this.a();
                }
                this.f = 0L;
            }
            catch(Throwable throwable0) {
                __monitor_exit(this);
                throw throwable0;
            }
            __monitor_exit(this);
            return;
        }
        __monitor_exit(this);
    }

    @Override  // com.bumptech.glide.load.engine.bitmap_recycle.d
    public void clearMemory() {
        if(Log.isLoggable("LruBitmapPool", 3)) {
            Log.d("LruBitmapPool", "clearMemory");
        }
        this.c(0L);
    }

    public long evictionCount() {
        return (long)this.j;
    }

    @Override  // com.bumptech.glide.load.engine.bitmap_recycle.d
    public Bitmap get(int v, int v1, Bitmap.Config bitmap$Config0) {
        Bitmap bitmap0 = this.b(v, v1, bitmap$Config0);
        if(bitmap0 != null) {
            bitmap0.eraseColor(0);
            return bitmap0;
        }
        if(bitmap$Config0 == null) {
            bitmap$Config0 = o.k;
        }
        return Bitmap.createBitmap(v, v1, bitmap$Config0);
    }

    public long getCurrentSize() {
        return this.f;
    }

    @Override  // com.bumptech.glide.load.engine.bitmap_recycle.d
    public Bitmap getDirty(int v, int v1, Bitmap.Config bitmap$Config0) {
        Bitmap bitmap0 = this.b(v, v1, bitmap$Config0);
        if(bitmap0 == null) {
            if(bitmap$Config0 == null) {
                bitmap$Config0 = o.k;
            }
            return Bitmap.createBitmap(v, v1, bitmap$Config0);
        }
        return bitmap0;
    }

    @Override  // com.bumptech.glide.load.engine.bitmap_recycle.d
    public long getMaxSize() {
        return this.e;
    }

    public long hitCount() {
        return (long)this.g;
    }

    public long missCount() {
        return (long)this.h;
    }

    @Override  // com.bumptech.glide.load.engine.bitmap_recycle.d
    public void put(Bitmap bitmap0) {
        __monitor_enter(this);
        try {
            if(bitmap0 == null) {
                throw new NullPointerException("Bitmap must not be null");
            }
            if(bitmap0.isRecycled()) {
                throw new IllegalStateException("Cannot pool recycled bitmap");
            }
            if(bitmap0.isMutable() && ((long)this.a.getSize(bitmap0)) <= this.e) {
                Bitmap.Config bitmap$Config0 = bitmap0.getConfig();
                if(this.b.contains(bitmap$Config0)) {
                    int v = this.a.getSize(bitmap0);
                    this.a.put(bitmap0);
                    this.d.add(bitmap0);
                    ++this.i;
                    this.f += (long)v;
                    if(Log.isLoggable("LruBitmapPool", 2)) {
                        Log.v("LruBitmapPool", "Put bitmap in pool=" + this.a.logBitmap(bitmap0));
                    }
                    if(Log.isLoggable("LruBitmapPool", 2)) {
                        this.a();
                    }
                    this.c(this.e);
                    goto label_18;
                }
            }
            goto label_20;
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
    label_18:
        __monitor_exit(this);
        return;
        try {
        label_20:
            if(Log.isLoggable("LruBitmapPool", 2)) {
                Bitmap.Config bitmap$Config1 = bitmap0.getConfig();
                Log.v("LruBitmapPool", "Reject bitmap from pool, bitmap: " + this.a.logBitmap(bitmap0) + ", is mutable: " + bitmap0.isMutable() + ", is allowed config: " + this.b.contains(bitmap$Config1));
            }
            bitmap0.recycle();
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
        __monitor_exit(this);
    }

    @Override  // com.bumptech.glide.load.engine.bitmap_recycle.d
    public void setSizeMultiplier(float f) {
        __monitor_enter(this);
        try {
            long v = (long)Math.round(((float)this.c) * f);
            this.e = v;
            this.c(v);
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
        __monitor_exit(this);
    }

    @Override  // com.bumptech.glide.load.engine.bitmap_recycle.d
    @SuppressLint({"InlinedApi"})
    public void trimMemory(int v) {
        if(Log.isLoggable("LruBitmapPool", 3)) {
            Log.d("LruBitmapPool", "trimMemory, level=" + v);
        }
        if(v >= 40 || v >= 20) {
            this.clearMemory();
        }
        else if(v == 15) {
            this.c(this.getMaxSize() / 2L);
        }
    }
}

