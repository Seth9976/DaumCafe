package com.bumptech.glide.request;

import D2.m;
import D2.q;
import D2.r;
import D2.u;
import J2.b;
import M2.i;
import O2.e;
import O2.h;
import O2.n;
import V2.c;
import W2.d;
import W2.t;
import android.content.res.Resources.Theme;
import android.graphics.Bitmap.CompressFormat;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DecodeFormat;
import com.bumptech.glide.load.engine.z;
import com.bumptech.glide.load.resource.bitmap.C;
import com.bumptech.glide.load.resource.bitmap.E;
import com.bumptech.glide.load.resource.bitmap.f;
import com.bumptech.glide.load.resource.bitmap.h0;
import com.bumptech.glide.load.resource.bitmap.j;
import com.bumptech.glide.load.resource.bitmap.k;
import com.bumptech.glide.load.resource.bitmap.l;
import com.bumptech.glide.load.resource.bitmap.w;
import java.util.Map;

public abstract class a implements Cloneable {
    public boolean A;
    public int b;
    public float c;
    public z d;
    public Priority e;
    public Drawable f;
    public int g;
    public Drawable h;
    public int i;
    public boolean j;
    public int k;
    public int l;
    public m m;
    public boolean n;
    public boolean o;
    public Drawable p;
    public int q;
    public r r;
    public d s;
    public Class t;
    public boolean u;
    public Resources.Theme v;
    public boolean w;
    public boolean x;
    public boolean y;
    public boolean z;

    public a() {
        super();
        this.c = 1.0f;
        this.d = z.AUTOMATIC;
        this.e = Priority.NORMAL;
        this.j = true;
        this.k = -1;
        this.l = -1;
        this.m = c.obtain();
        this.o = true;
        this.r = new r();
        this.s = new d();
        this.t = Object.class;
        this.z = true;
    }

    public static boolean a(int v, int v1) {
        return (v & v1) != 0;
    }

    public a apply(a a0) {
        if(this.w) {
            return this.clone().apply(a0);
        }
        if(a.a(a0.b, 2)) {
            this.c = a0.c;
        }
        if(a.a(a0.b, 0x40000)) {
            this.x = a0.x;
        }
        if(a.a(a0.b, 0x100000)) {
            this.A = a0.A;
        }
        if(a.a(a0.b, 4)) {
            this.d = a0.d;
        }
        if(a.a(a0.b, 8)) {
            this.e = a0.e;
        }
        if(a.a(a0.b, 16)) {
            this.f = a0.f;
            this.g = 0;
            this.b &= -33;
        }
        if(a.a(a0.b, 0x20)) {
            this.g = a0.g;
            this.f = null;
            this.b &= -17;
        }
        if(a.a(a0.b, 0x40)) {
            this.h = a0.h;
            this.i = 0;
            this.b &= 0xFFFFFF7F;
        }
        if(a.a(a0.b, 0x80)) {
            this.i = a0.i;
            this.h = null;
            this.b &= -65;
        }
        if(a.a(a0.b, 0x100)) {
            this.j = a0.j;
        }
        if(a.a(a0.b, 0x200)) {
            this.l = a0.l;
            this.k = a0.k;
        }
        if(a.a(a0.b, 0x400)) {
            this.m = a0.m;
        }
        if(a.a(a0.b, 0x1000)) {
            this.t = a0.t;
        }
        if(a.a(a0.b, 0x2000)) {
            this.p = a0.p;
            this.q = 0;
            this.b &= 0xFFFFBFFF;
        }
        if(a.a(a0.b, 0x4000)) {
            this.q = a0.q;
            this.p = null;
            this.b &= 0xFFFFDFFF;
        }
        if(a.a(a0.b, 0x8000)) {
            this.v = a0.v;
        }
        if(a.a(a0.b, 0x10000)) {
            this.o = a0.o;
        }
        if(a.a(a0.b, 0x20000)) {
            this.n = a0.n;
        }
        if(a.a(a0.b, 0x800)) {
            this.s.putAll(a0.s);
            this.z = a0.z;
        }
        if(a.a(a0.b, 0x80000)) {
            this.y = a0.y;
        }
        if(!this.o) {
            this.s.clear();
            this.n = false;
            this.b &= 0xFFFDF7FF;
            this.z = true;
        }
        this.b |= a0.b;
        this.r.putAll(a0.r);
        this.e();
        return this;
    }

    public a autoClone() {
        if(this.u && !this.w) {
            throw new IllegalStateException("You cannot auto lock an already locked options object, try clone() first");
        }
        this.w = true;
        return this.lock();
    }

    public final a b(w w0, f f0) {
        if(this.w) {
            return this.clone().b(w0, f0);
        }
        this.downsample(w0);
        return this.f(f0, false);
    }

    public final a c(q q0) {
        if(this.w) {
            return this.clone().c(q0);
        }
        this.r.remove(q0);
        this.e();
        return this;
    }

    public a centerCrop() {
        j j0 = new j();
        return this.g(w.CENTER_OUTSIDE, j0);
    }

    public a centerInside() {
        k k0 = new k();
        return this.d(w.CENTER_INSIDE, k0, true);
    }

    public a circleCrop() {
        l l0 = new l();
        return this.g(w.CENTER_INSIDE, l0);
    }

    public a clone() {
        try {
            a a0 = (a)super.clone();
            r r0 = new r();
            a0.r = r0;
            r0.putAll(this.r);
            d d0 = new d();
            a0.s = d0;
            d0.putAll(this.s);
            a0.u = false;
            a0.w = false;
            return a0;
        }
        catch(CloneNotSupportedException cloneNotSupportedException0) {
            throw new RuntimeException(cloneNotSupportedException0);
        }
    }

    @Override
    public Object clone() {
        return this.clone();
    }

    public final a d(w w0, f f0, boolean z) {
        a a0 = z ? this.g(w0, f0) : this.b(w0, f0);
        a0.z = true;
        return a0;
    }

    public a decode(Class class0) {
        if(this.w) {
            return this.clone().decode(class0);
        }
        this.t = (Class)W2.r.checkNotNull(class0);
        this.b |= 0x1000;
        this.e();
        return this;
    }

    public a disallowHardwareConfig() {
        return this.set(com.bumptech.glide.load.resource.bitmap.z.ALLOW_HARDWARE_CONFIG, Boolean.FALSE);
    }

    public a diskCacheStrategy(z z0) {
        if(this.w) {
            return this.clone().diskCacheStrategy(z0);
        }
        this.d = (z)W2.r.checkNotNull(z0);
        this.b |= 4;
        this.e();
        return this;
    }

    public a dontAnimate() {
        return this.set(n.DISABLE_ANIMATION, Boolean.TRUE);
    }

    public a dontTransform() {
        if(this.w) {
            return this.clone().dontTransform();
        }
        this.s.clear();
        this.n = false;
        this.o = false;
        this.b = this.b & 0xFFFDF7FF | 0x10000;
        this.z = true;
        this.e();
        return this;
    }

    public a downsample(w w0) {
        Object object0 = W2.r.checkNotNull(w0);
        return this.set(w.OPTION, object0);
    }

    public final void e() {
        if(this.u) {
            throw new IllegalStateException("You cannot modify locked T, consider clone()");
        }
    }

    public a encodeFormat(Bitmap.CompressFormat bitmap$CompressFormat0) {
        Object object0 = W2.r.checkNotNull(bitmap$CompressFormat0);
        return this.set(com.bumptech.glide.load.resource.bitmap.c.COMPRESSION_FORMAT, object0);
    }

    public a encodeQuality(int v) {
        return this.set(com.bumptech.glide.load.resource.bitmap.c.COMPRESSION_QUALITY, v);
    }

    // 去混淆评级： 低(25)
    @Override
    public boolean equals(Object object0) {
        if(object0 instanceof a) {
            a a0 = (a)object0;
            return Float.compare(a0.c, this.c) == 0 && this.g == a0.g && t.bothNullOrEqual(this.f, a0.f) && this.i == a0.i && t.bothNullOrEqual(this.h, a0.h) && this.q == a0.q && t.bothNullOrEqual(this.p, a0.p) && this.j == a0.j && this.k == a0.k && this.l == a0.l && this.n == a0.n && this.o == a0.o && this.x == a0.x && this.y == a0.y && this.d.equals(a0.d) && this.e == a0.e && this.r.equals(a0.r) && this.s.equals(a0.s) && this.t.equals(a0.t) && t.bothNullOrEqual(this.m, a0.m) && t.bothNullOrEqual(this.v, a0.v);
        }
        return false;
    }

    public a error(int v) {
        if(this.w) {
            return this.clone().error(v);
        }
        this.g = v;
        this.f = null;
        this.b = (this.b | 0x20) & -17;
        this.e();
        return this;
    }

    public a error(Drawable drawable0) {
        if(this.w) {
            return this.clone().error(drawable0);
        }
        this.f = drawable0;
        this.g = 0;
        this.b = (this.b | 16) & -33;
        this.e();
        return this;
    }

    public final a f(u u0, boolean z) {
        if(this.w) {
            return this.clone().f(u0, z);
        }
        C c0 = new C(u0, z);
        this.h(Bitmap.class, u0, z);
        this.h(Drawable.class, c0, z);
        this.h(BitmapDrawable.class, c0, z);
        h h0 = new h(u0);
        this.h(e.class, h0, z);
        this.e();
        return this;
    }

    public a fallback(int v) {
        if(this.w) {
            return this.clone().fallback(v);
        }
        this.q = v;
        this.p = null;
        this.b = (this.b | 0x4000) & 0xFFFFDFFF;
        this.e();
        return this;
    }

    public a fallback(Drawable drawable0) {
        if(this.w) {
            return this.clone().fallback(drawable0);
        }
        this.p = drawable0;
        this.q = 0;
        this.b = (this.b | 0x2000) & 0xFFFFBFFF;
        this.e();
        return this;
    }

    public a fitCenter() {
        E e0 = new E();
        return this.d(w.FIT_CENTER, e0, true);
    }

    public a format(DecodeFormat decodeFormat0) {
        W2.r.checkNotNull(decodeFormat0);
        return this.set(com.bumptech.glide.load.resource.bitmap.z.DECODE_FORMAT, decodeFormat0).set(n.DECODE_FORMAT, decodeFormat0);
    }

    public a frame(long v) {
        return this.set(h0.TARGET_FRAME, v);
    }

    public final a g(w w0, f f0) {
        if(this.w) {
            return this.clone().g(w0, f0);
        }
        this.downsample(w0);
        return this.transform(f0);
    }

    public final z getDiskCacheStrategy() {
        return this.d;
    }

    public final int getErrorId() {
        return this.g;
    }

    public final Drawable getErrorPlaceholder() {
        return this.f;
    }

    public final Drawable getFallbackDrawable() {
        return this.p;
    }

    public final int getFallbackId() {
        return this.q;
    }

    public final boolean getOnlyRetrieveFromCache() {
        return this.y;
    }

    public final r getOptions() {
        return this.r;
    }

    public final int getOverrideHeight() {
        return this.k;
    }

    public final int getOverrideWidth() {
        return this.l;
    }

    public final Drawable getPlaceholderDrawable() {
        return this.h;
    }

    public final int getPlaceholderId() {
        return this.i;
    }

    public final Priority getPriority() {
        return this.e;
    }

    public final Class getResourceClass() {
        return this.t;
    }

    public final m getSignature() {
        return this.m;
    }

    public final float getSizeMultiplier() {
        return this.c;
    }

    public final Resources.Theme getTheme() {
        return this.v;
    }

    public final Map getTransformations() {
        return this.s;
    }

    public final boolean getUseAnimationPool() {
        return this.A;
    }

    public final boolean getUseUnlimitedSourceGeneratorsPool() {
        return this.x;
    }

    public final a h(Class class0, u u0, boolean z) {
        if(this.w) {
            return this.clone().h(class0, u0, z);
        }
        W2.r.checkNotNull(class0);
        W2.r.checkNotNull(u0);
        this.s.put(class0, u0);
        int v = this.b;
        this.o = true;
        this.b = 0x10800 | v;
        this.z = false;
        if(z) {
            this.b = v | 0x30800;
            this.n = true;
        }
        this.e();
        return this;
    }

    @Override
    public int hashCode() {
        return t.hashCode(this.v, t.hashCode(this.m, t.hashCode(this.t, t.hashCode(this.s, t.hashCode(this.r, t.hashCode(this.e, t.hashCode(this.d, t.hashCode(this.y, t.hashCode(this.x, t.hashCode(this.o, t.hashCode(this.n, (t.hashCode(this.j, t.hashCode(this.p, t.hashCode(this.h, t.hashCode(this.f, t.hashCode(this.c) * 0x1F + this.g) * 0x1F + this.i) * 0x1F + this.q)) * 0x1F + this.k) * 0x1F + this.l)))))))))));
    }

    public final boolean isDiskCacheStrategySet() {
        return a.a(this.b, 4);
    }

    public final boolean isLocked() {
        return this.u;
    }

    public final boolean isMemoryCacheable() {
        return this.j;
    }

    public final boolean isPrioritySet() {
        return a.a(this.b, 8);
    }

    public final boolean isSkipMemoryCacheSet() {
        return a.a(this.b, 0x100);
    }

    public final boolean isTransformationAllowed() {
        return this.o;
    }

    public final boolean isTransformationRequired() {
        return this.n;
    }

    public final boolean isTransformationSet() {
        return a.a(this.b, 0x800);
    }

    public final boolean isValidOverride() {
        return t.isValidDimensions(this.l, this.k);
    }

    public a lock() {
        this.u = true;
        return this;
    }

    public a onlyRetrieveFromCache(boolean z) {
        if(this.w) {
            return this.clone().onlyRetrieveFromCache(z);
        }
        this.y = z;
        this.b |= 0x80000;
        this.e();
        return this;
    }

    public a optionalCenterCrop() {
        j j0 = new j();
        return this.b(w.CENTER_OUTSIDE, j0);
    }

    public a optionalCenterInside() {
        k k0 = new k();
        return this.d(w.CENTER_INSIDE, k0, false);
    }

    public a optionalCircleCrop() {
        l l0 = new l();
        return this.b(w.CENTER_OUTSIDE, l0);
    }

    public a optionalFitCenter() {
        E e0 = new E();
        return this.d(w.FIT_CENTER, e0, false);
    }

    public a optionalTransform(u u0) {
        return this.f(u0, false);
    }

    public a optionalTransform(Class class0, u u0) {
        return this.h(class0, u0, false);
    }

    public a override(int v) {
        return this.override(v, v);
    }

    public a override(int v, int v1) {
        if(this.w) {
            return this.clone().override(v, v1);
        }
        this.l = v;
        this.k = v1;
        this.b |= 0x200;
        this.e();
        return this;
    }

    public a placeholder(int v) {
        if(this.w) {
            return this.clone().placeholder(v);
        }
        this.i = v;
        this.h = null;
        this.b = (this.b | 0x80) & -65;
        this.e();
        return this;
    }

    public a placeholder(Drawable drawable0) {
        if(this.w) {
            return this.clone().placeholder(drawable0);
        }
        this.h = drawable0;
        this.i = 0;
        this.b = (this.b | 0x40) & 0xFFFFFF7F;
        this.e();
        return this;
    }

    public a priority(Priority priority0) {
        if(this.w) {
            return this.clone().priority(priority0);
        }
        this.e = (Priority)W2.r.checkNotNull(priority0);
        this.b |= 8;
        this.e();
        return this;
    }

    public a set(q q0, Object object0) {
        if(this.w) {
            return this.clone().set(q0, object0);
        }
        W2.r.checkNotNull(q0);
        W2.r.checkNotNull(object0);
        this.r.set(q0, object0);
        this.e();
        return this;
    }

    public a signature(m m0) {
        if(this.w) {
            return this.clone().signature(m0);
        }
        this.m = (m)W2.r.checkNotNull(m0);
        this.b |= 0x400;
        this.e();
        return this;
    }

    public a sizeMultiplier(float f) {
        if(this.w) {
            return this.clone().sizeMultiplier(f);
        }
        if(f < 0.0f || f > 1.0f) {
            throw new IllegalArgumentException("sizeMultiplier must be between 0 and 1");
        }
        this.c = f;
        this.b |= 2;
        this.e();
        return this;
    }

    public a skipMemoryCache(boolean z) {
        if(this.w) {
            return this.clone().skipMemoryCache(true);
        }
        this.j = !z;
        this.b |= 0x100;
        this.e();
        return this;
    }

    public a theme(Resources.Theme resources$Theme0) {
        if(this.w) {
            return this.clone().theme(resources$Theme0);
        }
        this.v = resources$Theme0;
        if(resources$Theme0 != null) {
            this.b |= 0x8000;
            return this.set(i.THEME, resources$Theme0);
        }
        this.b &= 0xFFFF7FFF;
        return this.c(i.THEME);
    }

    public a timeout(int v) {
        return this.set(b.TIMEOUT, v);
    }

    public a transform(u u0) {
        return this.f(u0, true);
    }

    public a transform(Class class0, u u0) {
        return this.h(class0, u0, true);
    }

    public a transform(u[] arr_u) {
        if(arr_u.length > 1) {
            return this.f(new D2.n(arr_u), true);
        }
        if(arr_u.length == 1) {
            return this.transform(arr_u[0]);
        }
        this.e();
        return this;
    }

    @Deprecated
    public a transforms(u[] arr_u) {
        return this.f(new D2.n(arr_u), true);
    }

    public a useAnimationPool(boolean z) {
        if(this.w) {
            return this.clone().useAnimationPool(z);
        }
        this.A = z;
        this.b |= 0x100000;
        this.e();
        return this;
    }

    public a useUnlimitedSourceGeneratorsPool(boolean z) {
        if(this.w) {
            return this.clone().useUnlimitedSourceGeneratorsPool(z);
        }
        this.x = z;
        this.b |= 0x40000;
        this.e();
        return this;
    }
}

