package coil.request;

import android.content.Context;
import android.graphics.Bitmap.Config;
import android.graphics.ColorSpace;
import androidx.compose.animation.j0;
import coil.size.Scale;
import coil.size.j;
import coil.util.q;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import okhttp3.Z;

public final class p {
    public final Context a;
    public final Bitmap.Config b;
    public final ColorSpace c;
    public final j d;
    public final Scale e;
    public final boolean f;
    public final boolean g;
    public final boolean h;
    public final String i;
    public final Z j;
    public final y k;
    public final t l;
    public final CachePolicy m;
    public final CachePolicy n;
    public final CachePolicy o;

    public p(Context context0, Bitmap.Config bitmap$Config0, ColorSpace colorSpace0, j j0, Scale scale0, boolean z, boolean z1, boolean z2, String s, Z z3, y y0, t t0, CachePolicy cachePolicy0, CachePolicy cachePolicy1, CachePolicy cachePolicy2) {
        super();
        this.a = context0;
        this.b = bitmap$Config0;
        this.c = colorSpace0;
        this.d = j0;
        this.e = scale0;
        this.f = z;
        this.g = z1;
        this.h = z2;
        this.i = s;
        this.j = z3;
        this.k = y0;
        this.l = t0;
        this.m = cachePolicy0;
        this.n = cachePolicy1;
        this.o = cachePolicy2;
    }

    public p(Context context0, Bitmap.Config bitmap$Config0, ColorSpace colorSpace0, j j0, Scale scale0, boolean z, boolean z1, boolean z2, String s, Z z3, y y0, t t0, CachePolicy cachePolicy0, CachePolicy cachePolicy1, CachePolicy cachePolicy2, int v, s s1) {
        this(context0, ((v & 2) == 0 ? bitmap$Config0 : Bitmap.Config.ARGB_8888), ((v & 4) == 0 ? colorSpace0 : null), ((v & 8) == 0 ? j0 : j.ORIGINAL), ((v & 16) == 0 ? scale0 : Scale.FIT), ((v & 0x20) == 0 ? z : false), ((v & 0x40) == 0 ? z1 : false), ((v & 0x80) == 0 ? z2 : true), ((v & 0x100) == 0 ? s : null), ((v & 0x200) == 0 ? z3 : q.getEMPTY_HEADERS()), ((v & 0x400) == 0 ? y0 : y.EMPTY), ((v & 0x800) == 0 ? t0 : t.EMPTY), ((v & 0x1000) == 0 ? cachePolicy0 : CachePolicy.ENABLED), ((v & 0x2000) == 0 ? cachePolicy1 : CachePolicy.ENABLED), ((v & 0x4000) == 0 ? cachePolicy2 : CachePolicy.ENABLED));
    }

    public final p copy(Context context0, Bitmap.Config bitmap$Config0, ColorSpace colorSpace0, j j0, Scale scale0, boolean z, boolean z1, boolean z2, String s, Z z3, y y0, t t0, CachePolicy cachePolicy0, CachePolicy cachePolicy1, CachePolicy cachePolicy2) {
        return new p(context0, bitmap$Config0, colorSpace0, j0, scale0, z, z1, z2, s, z3, y0, t0, cachePolicy0, cachePolicy1, cachePolicy2);
    }

    public static p copy$default(p p0, Context context0, Bitmap.Config bitmap$Config0, ColorSpace colorSpace0, j j0, Scale scale0, boolean z, boolean z1, boolean z2, String s, Z z3, y y0, t t0, CachePolicy cachePolicy0, CachePolicy cachePolicy1, CachePolicy cachePolicy2, int v, Object object0) {
        Context context1 = (v & 1) == 0 ? context0 : p0.a;
        Bitmap.Config bitmap$Config1 = (v & 2) == 0 ? bitmap$Config0 : p0.b;
        ColorSpace colorSpace1 = (v & 4) == 0 ? colorSpace0 : p0.c;
        j j1 = (v & 8) == 0 ? j0 : p0.d;
        Scale scale1 = (v & 16) == 0 ? scale0 : p0.e;
        boolean z4 = (v & 0x20) == 0 ? z : p0.f;
        boolean z5 = (v & 0x40) == 0 ? z1 : p0.g;
        boolean z6 = (v & 0x80) == 0 ? z2 : p0.h;
        String s1 = (v & 0x100) == 0 ? s : p0.i;
        Z z7 = (v & 0x200) == 0 ? z3 : p0.j;
        y y1 = (v & 0x400) == 0 ? y0 : p0.k;
        t t1 = (v & 0x800) == 0 ? t0 : p0.l;
        CachePolicy cachePolicy3 = (v & 0x1000) == 0 ? cachePolicy0 : p0.m;
        CachePolicy cachePolicy4 = (v & 0x2000) == 0 ? cachePolicy1 : p0.n;
        return (v & 0x4000) == 0 ? p0.copy(context1, bitmap$Config1, colorSpace1, j1, scale1, z4, z5, z6, s1, z7, y1, t1, cachePolicy3, cachePolicy4, cachePolicy2) : p0.copy(context1, bitmap$Config1, colorSpace1, j1, scale1, z4, z5, z6, s1, z7, y1, t1, cachePolicy3, cachePolicy4, p0.o);
    }

    // 去混淆评级： 中等(90)
    @Override
    public boolean equals(Object object0) {
        return this == object0 ? true : object0 instanceof p && A.areEqual(this.a, ((p)object0).a) && this.b == ((p)object0).b && A.areEqual(this.c, ((p)object0).c) && A.areEqual(this.d, ((p)object0).d) && this.e == ((p)object0).e && this.f == ((p)object0).f && this.g == ((p)object0).g && this.h == ((p)object0).h && A.areEqual(this.i, ((p)object0).i) && A.areEqual(this.j, ((p)object0).j) && A.areEqual(this.k, ((p)object0).k) && A.areEqual(this.l, ((p)object0).l) && this.m == ((p)object0).m && this.n == ((p)object0).n && this.o == ((p)object0).o;
    }

    public final boolean getAllowInexactSize() {
        return this.f;
    }

    public final boolean getAllowRgb565() {
        return this.g;
    }

    public final ColorSpace getColorSpace() {
        return this.c;
    }

    public final Bitmap.Config getConfig() {
        return this.b;
    }

    public final Context getContext() {
        return this.a;
    }

    public final String getDiskCacheKey() {
        return this.i;
    }

    public final CachePolicy getDiskCachePolicy() {
        return this.n;
    }

    public final Z getHeaders() {
        return this.j;
    }

    public final CachePolicy getMemoryCachePolicy() {
        return this.m;
    }

    public final CachePolicy getNetworkCachePolicy() {
        return this.o;
    }

    public final t getParameters() {
        return this.l;
    }

    public final boolean getPremultipliedAlpha() {
        return this.h;
    }

    public final Scale getScale() {
        return this.e;
    }

    public final j getSize() {
        return this.d;
    }

    public final y getTags() {
        return this.k;
    }

    @Override
    public int hashCode() {
        int v = 0;
        int v1 = j0.f(j0.f(j0.f((this.e.hashCode() + (this.d.hashCode() + ((this.b.hashCode() + this.a.hashCode() * 0x1F) * 0x1F + (this.c == null ? 0 : this.c.hashCode())) * 0x1F) * 0x1F) * 0x1F, 0x1F, this.f), 0x1F, this.g), 0x1F, this.h);
        String s = this.i;
        if(s != null) {
            v = s.hashCode();
        }
        return this.o.hashCode() + (this.n.hashCode() + (this.m.hashCode() + (this.l.hashCode() + (this.k.hashCode() + (this.j.hashCode() + (v1 + v) * 0x1F) * 0x1F) * 0x1F) * 0x1F) * 0x1F) * 0x1F;
    }
}

