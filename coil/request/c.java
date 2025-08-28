package coil.request;

import android.graphics.Bitmap.Config;
import androidx.lifecycle.y;
import coil.size.Precision;
import coil.size.Scale;
import coil.size.k;
import kotlin.jvm.internal.A;
import kotlinx.coroutines.L;
import l2.f;

public final class c {
    public final y a;
    public final k b;
    public final Scale c;
    public final L d;
    public final L e;
    public final L f;
    public final L g;
    public final f h;
    public final Precision i;
    public final Bitmap.Config j;
    public final Boolean k;
    public final Boolean l;
    public final CachePolicy m;
    public final CachePolicy n;
    public final CachePolicy o;

    public c(y y0, k k0, Scale scale0, L l0, L l1, L l2, L l3, f f0, Precision precision0, Bitmap.Config bitmap$Config0, Boolean boolean0, Boolean boolean1, CachePolicy cachePolicy0, CachePolicy cachePolicy1, CachePolicy cachePolicy2) {
        super();
        this.a = y0;
        this.b = k0;
        this.c = scale0;
        this.d = l0;
        this.e = l1;
        this.f = l2;
        this.g = l3;
        this.h = f0;
        this.i = precision0;
        this.j = bitmap$Config0;
        this.k = boolean0;
        this.l = boolean1;
        this.m = cachePolicy0;
        this.n = cachePolicy1;
        this.o = cachePolicy2;
    }

    public final c copy(y y0, k k0, Scale scale0, L l0, L l1, L l2, L l3, f f0, Precision precision0, Bitmap.Config bitmap$Config0, Boolean boolean0, Boolean boolean1, CachePolicy cachePolicy0, CachePolicy cachePolicy1, CachePolicy cachePolicy2) {
        return new c(y0, k0, scale0, l0, l1, l2, l3, f0, precision0, bitmap$Config0, boolean0, boolean1, cachePolicy0, cachePolicy1, cachePolicy2);
    }

    public static c copy$default(c c0, y y0, k k0, Scale scale0, L l0, L l1, L l2, L l3, f f0, Precision precision0, Bitmap.Config bitmap$Config0, Boolean boolean0, Boolean boolean1, CachePolicy cachePolicy0, CachePolicy cachePolicy1, CachePolicy cachePolicy2, int v, Object object0) {
        y y1 = (v & 1) == 0 ? y0 : c0.a;
        k k1 = (v & 2) == 0 ? k0 : c0.b;
        Scale scale1 = (v & 4) == 0 ? scale0 : c0.c;
        L l4 = (v & 8) == 0 ? l0 : c0.d;
        L l5 = (v & 16) == 0 ? l1 : c0.e;
        L l6 = (v & 0x20) == 0 ? l2 : c0.f;
        L l7 = (v & 0x40) == 0 ? l3 : c0.g;
        f f1 = (v & 0x80) == 0 ? f0 : c0.h;
        Precision precision1 = (v & 0x100) == 0 ? precision0 : c0.i;
        Bitmap.Config bitmap$Config1 = (v & 0x200) == 0 ? bitmap$Config0 : c0.j;
        Boolean boolean2 = (v & 0x400) == 0 ? boolean0 : c0.k;
        Boolean boolean3 = (v & 0x800) == 0 ? boolean1 : c0.l;
        CachePolicy cachePolicy3 = (v & 0x1000) == 0 ? cachePolicy0 : c0.m;
        CachePolicy cachePolicy4 = (v & 0x2000) == 0 ? cachePolicy1 : c0.n;
        return (v & 0x4000) == 0 ? c0.copy(y1, k1, scale1, l4, l5, l6, l7, f1, precision1, bitmap$Config1, boolean2, boolean3, cachePolicy3, cachePolicy4, cachePolicy2) : c0.copy(y1, k1, scale1, l4, l5, l6, l7, f1, precision1, bitmap$Config1, boolean2, boolean3, cachePolicy3, cachePolicy4, c0.o);
    }

    // 去混淆评级： 中等(110)
    @Override
    public boolean equals(Object object0) {
        return this == object0 ? true : object0 instanceof c && A.areEqual(this.a, ((c)object0).a) && A.areEqual(this.b, ((c)object0).b) && this.c == ((c)object0).c && A.areEqual(this.d, ((c)object0).d) && A.areEqual(this.e, ((c)object0).e) && A.areEqual(this.f, ((c)object0).f) && A.areEqual(this.g, ((c)object0).g) && A.areEqual(this.h, ((c)object0).h) && this.i == ((c)object0).i && this.j == ((c)object0).j && A.areEqual(this.k, ((c)object0).k) && A.areEqual(this.l, ((c)object0).l) && this.m == ((c)object0).m && this.n == ((c)object0).n && this.o == ((c)object0).o;
    }

    public final Boolean getAllowHardware() {
        return this.k;
    }

    public final Boolean getAllowRgb565() {
        return this.l;
    }

    public final Bitmap.Config getBitmapConfig() {
        return this.j;
    }

    public final L getDecoderDispatcher() {
        return this.f;
    }

    public final CachePolicy getDiskCachePolicy() {
        return this.n;
    }

    public final L getFetcherDispatcher() {
        return this.e;
    }

    public final L getInterceptorDispatcher() {
        return this.d;
    }

    public final y getLifecycle() {
        return this.a;
    }

    public final CachePolicy getMemoryCachePolicy() {
        return this.m;
    }

    public final CachePolicy getNetworkCachePolicy() {
        return this.o;
    }

    public final Precision getPrecision() {
        return this.i;
    }

    public final Scale getScale() {
        return this.c;
    }

    public final k getSizeResolver() {
        return this.b;
    }

    public final L getTransformationDispatcher() {
        return this.g;
    }

    public final f getTransitionFactory() {
        return this.h;
    }

    @Override
    public int hashCode() {
        int v = 0;
        int v1 = this.a == null ? 0 : this.a.hashCode();
        int v2 = this.b == null ? 0 : this.b.hashCode();
        int v3 = this.c == null ? 0 : this.c.hashCode();
        int v4 = this.d == null ? 0 : this.d.hashCode();
        int v5 = this.e == null ? 0 : this.e.hashCode();
        int v6 = this.f == null ? 0 : this.f.hashCode();
        int v7 = this.g == null ? 0 : this.g.hashCode();
        int v8 = this.h == null ? 0 : this.h.hashCode();
        int v9 = this.i == null ? 0 : this.i.hashCode();
        int v10 = this.j == null ? 0 : this.j.hashCode();
        int v11 = this.k == null ? 0 : this.k.hashCode();
        int v12 = this.l == null ? 0 : this.l.hashCode();
        int v13 = this.m == null ? 0 : this.m.hashCode();
        int v14 = this.n == null ? 0 : this.n.hashCode();
        CachePolicy cachePolicy0 = this.o;
        if(cachePolicy0 != null) {
            v = cachePolicy0.hashCode();
        }
        return (((((((((((((v1 * 0x1F + v2) * 0x1F + v3) * 0x1F + v4) * 0x1F + v5) * 0x1F + v6) * 0x1F + v7) * 0x1F + v8) * 0x1F + v9) * 0x1F + v10) * 0x1F + v11) * 0x1F + v12) * 0x1F + v13) * 0x1F + v14) * 0x1F + v;
    }
}

