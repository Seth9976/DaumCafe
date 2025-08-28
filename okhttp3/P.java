package okhttp3;

import java.util.concurrent.TimeUnit;
import kotlin.f;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

public final class p {
    public static final o Companion;
    public static final p FORCE_CACHE;
    public static final p FORCE_NETWORK;
    public final boolean a;
    public final boolean b;
    public final int c;
    public final int d;
    public final boolean e;
    public final boolean f;
    public final boolean g;
    public final int h;
    public final int i;
    public final boolean j;
    public final boolean k;
    public final boolean l;
    public String m;

    @f
    public final boolean -deprecated_immutable() {
        return this.l;
    }

    @f
    public final int -deprecated_maxAgeSeconds() {
        return this.c;
    }

    @f
    public final int -deprecated_maxStaleSeconds() {
        return this.h;
    }

    @f
    public final int -deprecated_minFreshSeconds() {
        return this.i;
    }

    @f
    public final boolean -deprecated_mustRevalidate() {
        return this.g;
    }

    @f
    public final boolean -deprecated_noCache() {
        return this.a;
    }

    @f
    public final boolean -deprecated_noStore() {
        return this.b;
    }

    @f
    public final boolean -deprecated_noTransform() {
        return this.k;
    }

    @f
    public final boolean -deprecated_onlyIfCached() {
        return this.j;
    }

    @f
    public final int -deprecated_sMaxAgeSeconds() {
        return this.d;
    }

    static {
        p.Companion = new o(null);
        p.FORCE_NETWORK = new n().noCache().build();
        p.FORCE_CACHE = new n().onlyIfCached().maxStale(0x7FFFFFFF, TimeUnit.SECONDS).build();
    }

    public p(boolean z, boolean z1, int v, int v1, boolean z2, boolean z3, boolean z4, int v2, int v3, boolean z5, boolean z6, boolean z7, String s, s s1) {
        super();
        this.a = z;
        this.b = z1;
        this.c = v;
        this.d = v1;
        this.e = z2;
        this.f = z3;
        this.g = z4;
        this.h = v2;
        this.i = v3;
        this.j = z5;
        this.k = z6;
        this.l = z7;
        this.m = s;
    }

    public final boolean immutable() {
        return this.l;
    }

    public final boolean isPrivate() {
        return this.e;
    }

    public final boolean isPublic() {
        return this.f;
    }

    public final int maxAgeSeconds() {
        return this.c;
    }

    public final int maxStaleSeconds() {
        return this.h;
    }

    public final int minFreshSeconds() {
        return this.i;
    }

    public final boolean mustRevalidate() {
        return this.g;
    }

    public final boolean noCache() {
        return this.a;
    }

    public final boolean noStore() {
        return this.b;
    }

    public final boolean noTransform() {
        return this.k;
    }

    public final boolean onlyIfCached() {
        return this.j;
    }

    public static final p parse(Z z0) {
        return p.Companion.parse(z0);
    }

    public final int sMaxAgeSeconds() {
        return this.d;
    }

    @Override
    public String toString() {
        String s = this.m;
        if(s == null) {
            StringBuilder stringBuilder0 = new StringBuilder();
            if(this.a) {
                stringBuilder0.append("no-cache, ");
            }
            if(this.b) {
                stringBuilder0.append("no-store, ");
            }
            int v = this.c;
            if(v != -1) {
                stringBuilder0.append("max-age=");
                stringBuilder0.append(v);
                stringBuilder0.append(", ");
            }
            int v1 = this.d;
            if(v1 != -1) {
                stringBuilder0.append("s-maxage=");
                stringBuilder0.append(v1);
                stringBuilder0.append(", ");
            }
            if(this.e) {
                stringBuilder0.append("private, ");
            }
            if(this.f) {
                stringBuilder0.append("public, ");
            }
            if(this.g) {
                stringBuilder0.append("must-revalidate, ");
            }
            int v2 = this.h;
            if(v2 != -1) {
                stringBuilder0.append("max-stale=");
                stringBuilder0.append(v2);
                stringBuilder0.append(", ");
            }
            int v3 = this.i;
            if(v3 != -1) {
                stringBuilder0.append("min-fresh=");
                stringBuilder0.append(v3);
                stringBuilder0.append(", ");
            }
            if(this.j) {
                stringBuilder0.append("only-if-cached, ");
            }
            if(this.k) {
                stringBuilder0.append("no-transform, ");
            }
            if(this.l) {
                stringBuilder0.append("immutable, ");
            }
            if(stringBuilder0.length() == 0) {
                return "";
            }
            stringBuilder0.delete(stringBuilder0.length() - 2, stringBuilder0.length());
            s = stringBuilder0.toString();
            A.checkNotNullExpressionValue(s, "StringBuilder().apply(builderAction).toString()");
            this.m = s;
        }
        return s;
    }
}

