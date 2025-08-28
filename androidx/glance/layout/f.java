package androidx.glance.layout;

import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

public final class f {
    public static final int $stable;
    public static final a Companion;
    public final int a;
    public final int b;
    public static final f c;
    public static final f d;
    public static final f e;
    public static final f f;
    public static final f g;
    public static final f h;
    public static final f i;
    public static final f j;
    public static final f k;
    public static final int l;
    public static final int m;
    public static final int n;
    public static final int o;
    public static final int p;
    public static final int q;

    static {
        f.Companion = new a(null);
        f.c = new f(c.Companion.getStart-PGIyAqw(), e.Companion.getTop-mnfRV0w(), null);
        f.d = new f(c.Companion.getCenterHorizontally-PGIyAqw(), e.Companion.getTop-mnfRV0w(), null);
        f.e = new f(c.Companion.getEnd-PGIyAqw(), e.Companion.getTop-mnfRV0w(), null);
        int v = e.Companion.getCenterVertically-mnfRV0w();
        f.f = new f(c.Companion.getStart-PGIyAqw(), v, null);
        f.g = new f(c.Companion.getCenterHorizontally-PGIyAqw(), e.Companion.getCenterVertically-mnfRV0w(), null);
        f.h = new f(c.Companion.getEnd-PGIyAqw(), e.Companion.getCenterVertically-mnfRV0w(), null);
        int v1 = e.Companion.getBottom-mnfRV0w();
        f.i = new f(c.Companion.getStart-PGIyAqw(), v1, null);
        f.j = new f(c.Companion.getCenterHorizontally-PGIyAqw(), e.Companion.getBottom-mnfRV0w(), null);
        f.k = new f(c.Companion.getEnd-PGIyAqw(), e.Companion.getBottom-mnfRV0w(), null);
        f.l = e.Companion.getTop-mnfRV0w();
        f.m = e.Companion.getCenterVertically-mnfRV0w();
        f.n = e.Companion.getBottom-mnfRV0w();
        f.o = c.Companion.getStart-PGIyAqw();
        f.p = c.Companion.getCenterHorizontally-PGIyAqw();
        f.q = c.Companion.getEnd-PGIyAqw();
    }

    public f(int v, int v1, s s0) {
        super();
        this.a = v;
        this.b = v1;
    }

    public static final int access$getBottom$cp() {
        return f.n;
    }

    public static final f access$getBottomCenter$cp() {
        return f.j;
    }

    public static final f access$getBottomEnd$cp() {
        return f.k;
    }

    public static final f access$getBottomStart$cp() {
        return f.i;
    }

    public static final f access$getCenter$cp() {
        return f.g;
    }

    public static final f access$getCenterEnd$cp() {
        return f.h;
    }

    public static final int access$getCenterHorizontally$cp() {
        return f.p;
    }

    public static final f access$getCenterStart$cp() {
        return f.f;
    }

    public static final int access$getCenterVertically$cp() {
        return f.m;
    }

    public static final int access$getEnd$cp() {
        return f.q;
    }

    public static final int access$getStart$cp() {
        return f.o;
    }

    public static final int access$getTop$cp() {
        return f.l;
    }

    public static final f access$getTopCenter$cp() {
        return f.d;
    }

    public static final f access$getTopEnd$cp() {
        return f.e;
    }

    public static final f access$getTopStart$cp() {
        return f.c;
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        Class class0 = object0 == null ? null : object0.getClass();
        if(!A.areEqual(f.class, class0)) {
            return false;
        }
        A.checkNotNull(object0, "null cannot be cast to non-null type androidx.glance.layout.Alignment");
        return c.equals-impl0(this.a, ((f)object0).a) ? e.equals-impl0(this.b, ((f)object0).b) : false;
    }

    public final int getHorizontal-PGIyAqw() {
        return this.a;
    }

    public final int getVertical-mnfRV0w() {
        return this.b;
    }

    @Override
    public int hashCode() {
        return e.hashCode-impl(this.b) + c.hashCode-impl(this.a) * 0x1F;
    }

    @Override
    public String toString() {
        return "Alignment(horizontal=" + c.toString-impl(this.a) + ", vertical=" + e.toString-impl(this.b) + ')';
    }
}

