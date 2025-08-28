package me.saket.telephoto.zoomable;

import kotlin.jvm.internal.s;
import me.saket.telephoto.zoomable.internal.c;

public final class h {
    public final float a;
    public final float b;

    public h(float f, float f1) {
        super();
        this.a = f;
        this.b = f1;
    }

    public h(float f, float f1, int v, s s0) {
        if((v & 1) != 0) {
            f = 1.0f;
        }
        this(f, f1);
    }

    public final h copy(float f, float f1) {
        return new h(f, f1);
    }

    public static h copy$default(h h0, float f, float f1, int v, Object object0) {
        if((v & 1) != 0) {
            f = h0.a;
        }
        if((v & 2) != 0) {
            f1 = h0.b;
        }
        return h0.copy(f, f1);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof h)) {
            return false;
        }
        return Float.compare(this.a, ((h)object0).a) == 0 ? Float.compare(this.b, ((h)object0).b) == 0 : false;
    }

    @Override
    public int hashCode() {
        return Float.hashCode(this.b) + Float.hashCode(this.a) * 0x1F;
    }

    public final float maxZoom-FK8aYYs$zoomable_release(long v) {
        float f = this.minZoom-FK8aYYs$zoomable_release(v);
        return Math.max(this.b, f);
    }

    public final float minZoom-FK8aYYs$zoomable_release(long v) {
        return c.getMaxScale-FK8aYYs(v) * this.a;
    }

    @Override
    public String toString() {
        return "ZoomRange(minZoomAsRatioOfBaseZoom=" + this.a + ", maxZoomAsRatioOfSize=" + this.b + ")";
    }
}

