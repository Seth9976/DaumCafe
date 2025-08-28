package com.bumptech.glide.request;

import D2.m;
import D2.q;
import D2.u;
import android.graphics.Bitmap.CompressFormat;
import android.graphics.drawable.Drawable;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DecodeFormat;
import com.bumptech.glide.load.engine.z;
import com.bumptech.glide.load.resource.bitmap.w;

public final class i extends a {
    public static i B;
    public static i C;
    public static i D;
    public static i E;
    public static i F;
    public static i G;
    public static i H;
    public static i I;

    public i() {
        super();
    }

    public static i bitmapTransform(u u0) {
        return (i)new i().transform(u0);
    }

    public static i centerCropTransform() {
        if(i.F == null) {
            i.F = (i)((i)new i().centerCrop()).autoClone();
        }
        return i.F;
    }

    public static i centerInsideTransform() {
        if(i.E == null) {
            i.E = (i)((i)new i().centerInside()).autoClone();
        }
        return i.E;
    }

    public static i circleCropTransform() {
        if(i.G == null) {
            i.G = (i)((i)new i().circleCrop()).autoClone();
        }
        return i.G;
    }

    public static i decodeTypeOf(Class class0) {
        return (i)new i().decode(class0);
    }

    public static i diskCacheStrategyOf(z z0) {
        return (i)new i().diskCacheStrategy(z0);
    }

    public static i downsampleOf(w w0) {
        return (i)new i().downsample(w0);
    }

    public static i encodeFormatOf(Bitmap.CompressFormat bitmap$CompressFormat0) {
        return (i)new i().encodeFormat(bitmap$CompressFormat0);
    }

    public static i encodeQualityOf(int v) {
        return (i)new i().encodeQuality(v);
    }

    // 去混淆评级： 低(20)
    @Override  // com.bumptech.glide.request.a
    public boolean equals(Object object0) {
        return object0 instanceof i && super.equals(object0);
    }

    public static i errorOf(int v) {
        return (i)new i().error(v);
    }

    public static i errorOf(Drawable drawable0) {
        return (i)new i().error(drawable0);
    }

    public static i fitCenterTransform() {
        if(i.D == null) {
            i.D = (i)((i)new i().fitCenter()).autoClone();
        }
        return i.D;
    }

    public static i formatOf(DecodeFormat decodeFormat0) {
        return (i)new i().format(decodeFormat0);
    }

    public static i frameOf(long v) {
        return (i)new i().frame(v);
    }

    @Override  // com.bumptech.glide.request.a
    public int hashCode() {
        return super.hashCode();
    }

    public static i noAnimation() {
        if(i.I == null) {
            i.I = (i)((i)new i().dontAnimate()).autoClone();
        }
        return i.I;
    }

    public static i noTransformation() {
        if(i.H == null) {
            i.H = (i)((i)new i().dontTransform()).autoClone();
        }
        return i.H;
    }

    public static i option(q q0, Object object0) {
        return (i)new i().set(q0, object0);
    }

    public static i overrideOf(int v) {
        return i.overrideOf(v, v);
    }

    public static i overrideOf(int v, int v1) {
        return (i)new i().override(v, v1);
    }

    public static i placeholderOf(int v) {
        return (i)new i().placeholder(v);
    }

    public static i placeholderOf(Drawable drawable0) {
        return (i)new i().placeholder(drawable0);
    }

    public static i priorityOf(Priority priority0) {
        return (i)new i().priority(priority0);
    }

    public static i signatureOf(m m0) {
        return (i)new i().signature(m0);
    }

    public static i sizeMultiplierOf(float f) {
        return (i)new i().sizeMultiplier(f);
    }

    public static i skipMemoryCacheOf(boolean z) {
        if(z) {
            if(i.B == null) {
                i.B = (i)((i)new i().skipMemoryCache(true)).autoClone();
            }
            return i.B;
        }
        if(i.C == null) {
            i.C = (i)((i)new i().skipMemoryCache(false)).autoClone();
        }
        return i.C;
    }

    public static i timeoutOf(int v) {
        return (i)new i().timeout(v);
    }
}

