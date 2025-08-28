package me.saket.telephoto.subsamplingimage.internal;

import g0.x;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

public final class h {
    public final int a;
    public final x b;

    public h(int v, x x0, s s0) {
        A.checkNotNullParameter(x0, "bounds");
        super();
        this.a = v;
        this.b = x0;
    }

    public final int component1-670NHiU() {
        return this.a;
    }

    public final x component2() {
        return this.b;
    }

    public final h copy-XeUE6YM(int v, x x0) {
        A.checkNotNullParameter(x0, "bounds");
        return new h(v, x0, null);
    }

    public static h copy-XeUE6YM$default(h h0, int v, x x0, int v1, Object object0) {
        if((v1 & 1) != 0) {
            v = h0.a;
        }
        if((v1 & 2) != 0) {
            x0 = h0.b;
        }
        return h0.copy-XeUE6YM(v, x0);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof h)) {
            return false;
        }
        return l.equals-impl0(this.a, ((h)object0).a) ? A.areEqual(this.b, ((h)object0).b) : false;
    }

    public final x getBounds() {
        return this.b;
    }

    public final int getSampleSize-670NHiU() {
        return this.a;
    }

    @Override
    public int hashCode() {
        return this.b.hashCode() + l.hashCode-impl(this.a) * 0x1F;
    }

    @Override
    public String toString() {
        return "BitmapRegionTile(sampleSize=" + l.toString-impl(this.a) + ", bounds=" + this.b + ")";
    }
}

