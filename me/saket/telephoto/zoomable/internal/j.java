package me.saket.telephoto.zoomable.internal;

import O.i;
import kotlin.jvm.internal.s;

public final class j implements k {
    public static final int $stable;
    public final long a;
    public final float b;

    public j(long v, float f, s s0) {
        super();
        this.a = v;
        this.b = f;
    }

    public final long component1-F1C5BW0() {
        return this.a;
    }

    public final float component2() {
        return this.b;
    }

    public final j copy-3MmeM6k(long v, float f) {
        return new j(v, f, null);
    }

    public static j copy-3MmeM6k$default(j j0, long v, float f, int v1, Object object0) {
        if((v1 & 1) != 0) {
            v = j0.a;
        }
        if((v1 & 2) != 0) {
            f = j0.b;
        }
        return j0.copy-3MmeM6k(v, f);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof j)) {
            return false;
        }
        return i.equals-impl0(this.a, ((j)object0).a) ? Float.compare(this.b, ((j)object0).b) == 0 : false;
    }

    public final long getCentroid-F1C5BW0() {
        return this.a;
    }

    public final float getZoomDelta() {
        return this.b;
    }

    @Override
    public int hashCode() {
        return Float.hashCode(this.b) + i.hashCode-impl(this.a) * 0x1F;
    }

    @Override
    public String toString() {
        return "Zooming(centroid=" + i.toString-impl(this.a) + ", zoomDelta=" + this.b + ")";
    }
}

