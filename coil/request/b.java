package coil.request;

import android.graphics.Bitmap.Config;
import android.graphics.drawable.Drawable;
import coil.size.Precision;
import coil.util.q;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import kotlinx.coroutines.L;
import kotlinx.coroutines.j0;
import l2.f;

public final class b {
    public final L a;
    public final L b;
    public final L c;
    public final L d;
    public final f e;
    public final Precision f;
    public final Bitmap.Config g;
    public final boolean h;
    public final boolean i;
    public final Drawable j;
    public final Drawable k;
    public final Drawable l;
    public final CachePolicy m;
    public final CachePolicy n;
    public final CachePolicy o;

    public b() {
        this(null, null, null, null, null, null, null, false, false, null, null, null, null, null, null, 0x7FFF, null);
    }

    public b(L l0, L l1, L l2, L l3, f f0, Precision precision0, Bitmap.Config bitmap$Config0, boolean z, boolean z1, Drawable drawable0, Drawable drawable1, Drawable drawable2, CachePolicy cachePolicy0, CachePolicy cachePolicy1, CachePolicy cachePolicy2) {
        super();
        this.a = l0;
        this.b = l1;
        this.c = l2;
        this.d = l3;
        this.e = f0;
        this.f = precision0;
        this.g = bitmap$Config0;
        this.h = z;
        this.i = z1;
        this.j = drawable0;
        this.k = drawable1;
        this.l = drawable2;
        this.m = cachePolicy0;
        this.n = cachePolicy1;
        this.o = cachePolicy2;
    }

    public b(L l0, L l1, L l2, L l3, f f0, Precision precision0, Bitmap.Config bitmap$Config0, boolean z, boolean z1, Drawable drawable0, Drawable drawable1, Drawable drawable2, CachePolicy cachePolicy0, CachePolicy cachePolicy1, CachePolicy cachePolicy2, int v, s s0) {
        L l4 = (v & 1) == 0 ? l0 : j0.getMain().getImmediate();
        this(l4, ((v & 2) == 0 ? l1 : j0.getIO()), ((v & 4) == 0 ? l2 : j0.getIO()), ((v & 8) == 0 ? l3 : j0.getIO()), ((v & 16) == 0 ? f0 : f.NONE), ((v & 0x20) == 0 ? precision0 : Precision.AUTOMATIC), ((v & 0x40) == 0 ? bitmap$Config0 : q.getDEFAULT_BITMAP_CONFIG()), ((v & 0x80) == 0 ? z : true), ((v & 0x100) == 0 ? z1 : false), ((v & 0x200) == 0 ? drawable0 : null), ((v & 0x400) == 0 ? drawable1 : null), ((v & 0x800) == 0 ? drawable2 : null), ((v & 0x1000) == 0 ? cachePolicy0 : CachePolicy.ENABLED), ((v & 0x2000) == 0 ? cachePolicy1 : CachePolicy.ENABLED), ((v & 0x4000) == 0 ? cachePolicy2 : CachePolicy.ENABLED));
    }

    public final b copy(L l0, L l1, L l2, L l3, f f0, Precision precision0, Bitmap.Config bitmap$Config0, boolean z, boolean z1, Drawable drawable0, Drawable drawable1, Drawable drawable2, CachePolicy cachePolicy0, CachePolicy cachePolicy1, CachePolicy cachePolicy2) {
        return new b(l0, l1, l2, l3, f0, precision0, bitmap$Config0, z, z1, drawable0, drawable1, drawable2, cachePolicy0, cachePolicy1, cachePolicy2);
    }

    public static b copy$default(b b0, L l0, L l1, L l2, L l3, f f0, Precision precision0, Bitmap.Config bitmap$Config0, boolean z, boolean z1, Drawable drawable0, Drawable drawable1, Drawable drawable2, CachePolicy cachePolicy0, CachePolicy cachePolicy1, CachePolicy cachePolicy2, int v, Object object0) {
        L l4 = (v & 1) == 0 ? l0 : b0.a;
        L l5 = (v & 2) == 0 ? l1 : b0.b;
        L l6 = (v & 4) == 0 ? l2 : b0.c;
        L l7 = (v & 8) == 0 ? l3 : b0.d;
        f f1 = (v & 16) == 0 ? f0 : b0.e;
        Precision precision1 = (v & 0x20) == 0 ? precision0 : b0.f;
        Bitmap.Config bitmap$Config1 = (v & 0x40) == 0 ? bitmap$Config0 : b0.g;
        boolean z2 = (v & 0x80) == 0 ? z : b0.h;
        boolean z3 = (v & 0x100) == 0 ? z1 : b0.i;
        Drawable drawable3 = (v & 0x200) == 0 ? drawable0 : b0.j;
        Drawable drawable4 = (v & 0x400) == 0 ? drawable1 : b0.k;
        Drawable drawable5 = (v & 0x800) == 0 ? drawable2 : b0.l;
        CachePolicy cachePolicy3 = (v & 0x1000) == 0 ? cachePolicy0 : b0.m;
        CachePolicy cachePolicy4 = (v & 0x2000) == 0 ? cachePolicy1 : b0.n;
        return (v & 0x4000) == 0 ? b0.copy(l4, l5, l6, l7, f1, precision1, bitmap$Config1, z2, z3, drawable3, drawable4, drawable5, cachePolicy3, cachePolicy4, cachePolicy2) : b0.copy(l4, l5, l6, l7, f1, precision1, bitmap$Config1, z2, z3, drawable3, drawable4, drawable5, cachePolicy3, cachePolicy4, b0.o);
    }

    // 去混淆评级： 中等(100)
    @Override
    public boolean equals(Object object0) {
        return this == object0 ? true : object0 instanceof b && A.areEqual(this.a, ((b)object0).a) && A.areEqual(this.b, ((b)object0).b) && A.areEqual(this.c, ((b)object0).c) && A.areEqual(this.d, ((b)object0).d) && A.areEqual(this.e, ((b)object0).e) && this.f == ((b)object0).f && this.g == ((b)object0).g && this.h == ((b)object0).h && this.i == ((b)object0).i && A.areEqual(this.j, ((b)object0).j) && A.areEqual(this.k, ((b)object0).k) && A.areEqual(this.l, ((b)object0).l) && this.m == ((b)object0).m && this.n == ((b)object0).n && this.o == ((b)object0).o;
    }

    public final boolean getAllowHardware() {
        return this.h;
    }

    public final boolean getAllowRgb565() {
        return this.i;
    }

    public final Bitmap.Config getBitmapConfig() {
        return this.g;
    }

    public final L getDecoderDispatcher() {
        return this.c;
    }

    public final CachePolicy getDiskCachePolicy() {
        return this.n;
    }

    public final Drawable getError() {
        return this.k;
    }

    public final Drawable getFallback() {
        return this.l;
    }

    public final L getFetcherDispatcher() {
        return this.b;
    }

    public final L getInterceptorDispatcher() {
        return this.a;
    }

    public final CachePolicy getMemoryCachePolicy() {
        return this.m;
    }

    public final CachePolicy getNetworkCachePolicy() {
        return this.o;
    }

    public final Drawable getPlaceholder() {
        return this.j;
    }

    public final Precision getPrecision() {
        return this.f;
    }

    public final L getTransformationDispatcher() {
        return this.d;
    }

    public final f getTransitionFactory() {
        return this.e;
    }

    @Override
    public int hashCode() {
        int v = androidx.compose.animation.j0.f(androidx.compose.animation.j0.f((this.g.hashCode() + (this.f.hashCode() + (this.e.hashCode() + (this.d.hashCode() + (this.c.hashCode() + (this.b.hashCode() + this.a.hashCode() * 0x1F) * 0x1F) * 0x1F) * 0x1F) * 0x1F) * 0x1F) * 0x1F, 0x1F, this.h), 0x1F, this.i);
        int v1 = 0;
        int v2 = this.j == null ? 0 : this.j.hashCode();
        int v3 = this.k == null ? 0 : this.k.hashCode();
        Drawable drawable0 = this.l;
        if(drawable0 != null) {
            v1 = drawable0.hashCode();
        }
        return this.o.hashCode() + (this.n.hashCode() + (this.m.hashCode() + (((v + v2) * 0x1F + v3) * 0x1F + v1) * 0x1F) * 0x1F) * 0x1F;
    }
}

