package coil.request;

import android.content.Context;
import android.graphics.Bitmap.Config;
import android.graphics.ColorSpace;
import android.graphics.drawable.Drawable;
import androidx.compose.animation.j0;
import androidx.lifecycle.y;
import coil.decode.i;
import coil.memory.MemoryCache.Key;
import coil.size.Precision;
import coil.size.Scale;
import coil.size.k;
import coil.util.o;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import kotlinx.coroutines.L;
import l2.f;
import okhttp3.Z;

public final class l {
    public final y A;
    public final k B;
    public final Scale C;
    public final t D;
    public final MemoryCache.Key E;
    public final Integer F;
    public final Drawable G;
    public final Integer H;
    public final Drawable I;
    public final Integer J;
    public final Drawable K;
    public final c L;
    public final b M;
    public final Context a;
    public final Object b;
    public final j2.c c;
    public final coil.request.k d;
    public final MemoryCache.Key e;
    public final String f;
    public final Bitmap.Config g;
    public final ColorSpace h;
    public final Precision i;
    public final Pair j;
    public final i k;
    public final List l;
    public final f m;
    public final Z n;
    public final coil.request.y o;
    public final boolean p;
    public final boolean q;
    public final boolean r;
    public final boolean s;
    public final CachePolicy t;
    public final CachePolicy u;
    public final CachePolicy v;
    public final L w;
    public final L x;
    public final L y;
    public final L z;

    public l(Context context0, Object object0, j2.c c0, coil.request.k k0, MemoryCache.Key memoryCache$Key0, String s, Bitmap.Config bitmap$Config0, ColorSpace colorSpace0, Precision precision0, Pair pair0, i i0, List list0, f f0, Z z0, coil.request.y y0, boolean z1, boolean z2, boolean z3, boolean z4, CachePolicy cachePolicy0, CachePolicy cachePolicy1, CachePolicy cachePolicy2, L l0, L l1, L l2, L l3, y y1, k k1, Scale scale0, t t0, MemoryCache.Key memoryCache$Key1, Integer integer0, Drawable drawable0, Integer integer1, Drawable drawable1, Integer integer2, Drawable drawable2, c c1, b b0, s s1) {
        super();
        this.a = context0;
        this.b = object0;
        this.c = c0;
        this.d = k0;
        this.e = memoryCache$Key0;
        this.f = s;
        this.g = bitmap$Config0;
        this.h = colorSpace0;
        this.i = precision0;
        this.j = pair0;
        this.k = i0;
        this.l = list0;
        this.m = f0;
        this.n = z0;
        this.o = y0;
        this.p = z1;
        this.q = z2;
        this.r = z3;
        this.s = z4;
        this.t = cachePolicy0;
        this.u = cachePolicy1;
        this.v = cachePolicy2;
        this.w = l0;
        this.x = l1;
        this.y = l2;
        this.z = l3;
        this.A = y1;
        this.B = k1;
        this.C = scale0;
        this.D = t0;
        this.E = memoryCache$Key1;
        this.F = integer0;
        this.G = drawable0;
        this.H = integer1;
        this.I = drawable1;
        this.J = integer2;
        this.K = drawable2;
        this.L = c1;
        this.M = b0;
    }

    public static final Drawable access$getErrorDrawable$p(l l0) {
        return l0.I;
    }

    public static final Integer access$getErrorResId$p(l l0) {
        return l0.H;
    }

    public static final Drawable access$getFallbackDrawable$p(l l0) {
        return l0.K;
    }

    public static final Integer access$getFallbackResId$p(l l0) {
        return l0.J;
    }

    public static final Drawable access$getPlaceholderDrawable$p(l l0) {
        return l0.G;
    }

    public static final Integer access$getPlaceholderResId$p(l l0) {
        return l0.F;
    }

    // 去混淆评级： 中等(50)
    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(object0 instanceof l) {
            l l0 = (l)object0;
            return A.areEqual(this.a, l0.a) && A.areEqual(this.b, l0.b) && A.areEqual(this.c, l0.c) && A.areEqual(this.d, l0.d) && A.areEqual(this.e, l0.e) && A.areEqual(this.f, l0.f) && this.g == l0.g && A.areEqual(this.h, l0.h) && this.i == l0.i && A.areEqual(this.j, l0.j) && A.areEqual(this.k, l0.k) && A.areEqual(this.l, l0.l) && A.areEqual(this.m, l0.m) && A.areEqual(this.n, l0.n) && A.areEqual(this.o, l0.o) && this.p == l0.p && this.q == l0.q && this.r == l0.r && this.s == l0.s && this.t == l0.t && this.u == l0.u && this.v == l0.v && A.areEqual(this.w, l0.w) && A.areEqual(this.x, l0.x) && A.areEqual(this.y, l0.y) && A.areEqual(this.z, l0.z) && A.areEqual(this.E, l0.E) && A.areEqual(this.F, l0.F) && A.areEqual(this.G, l0.G) && A.areEqual(this.H, l0.H) && A.areEqual(this.I, l0.I) && A.areEqual(this.J, l0.J) && A.areEqual(this.K, l0.K) && A.areEqual(this.A, l0.A) && A.areEqual(this.B, l0.B) && this.C == l0.C && A.areEqual(this.D, l0.D) && A.areEqual(this.L, l0.L) && A.areEqual(this.M, l0.M);
        }
        return false;
    }

    public final boolean getAllowConversionToBitmap() {
        return this.p;
    }

    public final boolean getAllowHardware() {
        return this.q;
    }

    public final boolean getAllowRgb565() {
        return this.r;
    }

    public final Bitmap.Config getBitmapConfig() {
        return this.g;
    }

    public final ColorSpace getColorSpace() {
        return this.h;
    }

    public final Context getContext() {
        return this.a;
    }

    public final Object getData() {
        return this.b;
    }

    public final L getDecoderDispatcher() {
        return this.y;
    }

    public final i getDecoderFactory() {
        return this.k;
    }

    public final b getDefaults() {
        return this.M;
    }

    public final c getDefined() {
        return this.L;
    }

    public final String getDiskCacheKey() {
        return this.f;
    }

    public final CachePolicy getDiskCachePolicy() {
        return this.u;
    }

    public final Drawable getError() {
        Drawable drawable0 = this.M.getError();
        return o.getDrawableCompat(this, this.I, this.H, drawable0);
    }

    public final Drawable getFallback() {
        Drawable drawable0 = this.M.getFallback();
        return o.getDrawableCompat(this, this.K, this.J, drawable0);
    }

    public final L getFetcherDispatcher() {
        return this.x;
    }

    public final Pair getFetcherFactory() {
        return this.j;
    }

    public final Z getHeaders() {
        return this.n;
    }

    public final L getInterceptorDispatcher() {
        return this.w;
    }

    public final y getLifecycle() {
        return this.A;
    }

    public final coil.request.k getListener() {
        return this.d;
    }

    public final MemoryCache.Key getMemoryCacheKey() {
        return this.e;
    }

    public final CachePolicy getMemoryCachePolicy() {
        return this.t;
    }

    public final CachePolicy getNetworkCachePolicy() {
        return this.v;
    }

    public final t getParameters() {
        return this.D;
    }

    public final Drawable getPlaceholder() {
        Drawable drawable0 = this.M.getPlaceholder();
        return o.getDrawableCompat(this, this.G, this.F, drawable0);
    }

    public final MemoryCache.Key getPlaceholderMemoryCacheKey() {
        return this.E;
    }

    public final Precision getPrecision() {
        return this.i;
    }

    public final boolean getPremultipliedAlpha() {
        return this.s;
    }

    public final Scale getScale() {
        return this.C;
    }

    public final k getSizeResolver() {
        return this.B;
    }

    public final coil.request.y getTags() {
        return this.o;
    }

    public final j2.c getTarget() {
        return this.c;
    }

    public final L getTransformationDispatcher() {
        return this.z;
    }

    public final List getTransformations() {
        return this.l;
    }

    public final f getTransitionFactory() {
        return this.m;
    }

    @Override
    public int hashCode() {
        int v = 0;
        int v1 = j0.f(j0.f(j0.f(j0.f((this.o.hashCode() + (this.n.hashCode() + (this.m.hashCode() + j0.i(this.l, (((this.i.hashCode() + ((this.g.hashCode() + (((((this.b.hashCode() + this.a.hashCode() * 0x1F) * 0x1F + (this.c == null ? 0 : this.c.hashCode())) * 0x1F + (this.d == null ? 0 : this.d.hashCode())) * 0x1F + (this.e == null ? 0 : this.e.hashCode())) * 0x1F + (this.f == null ? 0 : this.f.hashCode())) * 0x1F) * 0x1F + (this.h == null ? 0 : this.h.hashCode())) * 0x1F) * 0x1F + (this.j == null ? 0 : this.j.hashCode())) * 0x1F + (this.k == null ? 0 : this.k.hashCode())) * 0x1F, 0x1F)) * 0x1F) * 0x1F) * 0x1F, 0x1F, this.p), 0x1F, this.q), 0x1F, this.r), 0x1F, this.s);
        int v2 = this.t.hashCode();
        int v3 = this.u.hashCode();
        int v4 = this.v.hashCode();
        int v5 = this.w.hashCode();
        int v6 = this.x.hashCode();
        int v7 = this.y.hashCode();
        int v8 = this.z.hashCode();
        int v9 = this.A.hashCode();
        int v10 = this.B.hashCode();
        int v11 = this.C.hashCode();
        int v12 = this.D.hashCode();
        int v13 = this.E == null ? 0 : this.E.hashCode();
        int v14 = this.F == null ? 0 : this.F.hashCode();
        int v15 = this.G == null ? 0 : this.G.hashCode();
        int v16 = this.H == null ? 0 : this.H.hashCode();
        int v17 = this.I == null ? 0 : this.I.hashCode();
        int v18 = this.J == null ? 0 : this.J.hashCode();
        Drawable drawable0 = this.K;
        if(drawable0 != null) {
            v = drawable0.hashCode();
        }
        return this.M.hashCode() + (this.L.hashCode() + ((((((((v12 + (v11 + (v10 + (v9 + (v8 + (v7 + (v6 + (v5 + (v4 + (v3 + (v2 + v1) * 0x1F) * 0x1F) * 0x1F) * 0x1F) * 0x1F) * 0x1F) * 0x1F) * 0x1F) * 0x1F) * 0x1F) * 0x1F + v13) * 0x1F + v14) * 0x1F + v15) * 0x1F + v16) * 0x1F + v17) * 0x1F + v18) * 0x1F + v) * 0x1F) * 0x1F;
    }

    public final ImageRequest.Builder newBuilder() {
        return l.newBuilder$default(this, null, 1, null);
    }

    public final ImageRequest.Builder newBuilder(Context context0) {
        return new ImageRequest.Builder(this, context0);
    }

    public static ImageRequest.Builder newBuilder$default(l l0, Context context0, int v, Object object0) {
        if((v & 1) != 0) {
            context0 = l0.a;
        }
        return l0.newBuilder(context0);
    }
}

