package me.saket.telephoto.zoomable;

import Z7.B;
import androidx.compose.ui.layout.U0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import me.saket.telephoto.zoomable.internal.c;

public final class b {
    public static final a Companion = null;
    public static final float ZoomDeltaEpsilon = 0.01f;
    public final long a;
    public final float b;

    static {
        b.Companion = new a(null);
    }

    public b(long v, float f, s s0) {
        super();
        this.a = v;
        this.b = f;
    }

    public final b coercedIn(h h0, float f, float f1) {
        A.checkNotNullParameter(h0, "range");
        float f2 = h0.minZoom-FK8aYYs$zoomable_release(this.a);
        float f3 = c.getMaxScale-FK8aYYs(this.a);
        float f4 = h0.maxZoom-FK8aYYs$zoomable_release(this.a);
        float f5 = c.getMaxScale-FK8aYYs(this.a);
        float f6 = B.coerceIn(this.b, (1.0f - f) * (f2 / f3), (f1 + 1.0f) * (f4 / f5));
        return this.copy-oyDd2qo(this.a, f6);
    }

    public static b coercedIn$default(b b0, h h0, float f, float f1, int v, Object object0) {
        if((v & 2) != 0) {
            f = 0.0f;
        }
        if((v & 4) != 0) {
            f1 = f;
        }
        return b0.coercedIn(h0, f, f1);
    }

    public final long component1-_hLwfpc() {
        return this.a;
    }

    public final float component2() {
        return this.b;
    }

    public final b copy-oyDd2qo(long v, float f) {
        return new b(v, f, null);
    }

    public static b copy-oyDd2qo$default(b b0, long v, float f, int v1, Object object0) {
        if((v1 & 1) != 0) {
            v = b0.a;
        }
        if((v1 & 2) != 0) {
            f = b0.b;
        }
        return b0.copy-oyDd2qo(v, f);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof b)) {
            return false;
        }
        return U0.equals-impl0(this.a, ((b)object0).a) ? Float.compare(this.b, ((b)object0).b) == 0 : false;
    }

    public final long finalZoom-_hLwfpc() {
        return U0.times-44nBxM0(this.a, this.b);
    }

    public final long getBaseZoom-_hLwfpc() {
        return this.a;
    }

    public final float getUserZoom() {
        return this.b;
    }

    @Override
    public int hashCode() {
        return Float.hashCode(this.b) + U0.hashCode-impl(this.a) * 0x1F;
    }

    public final boolean isAtMaxZoom(h h0) {
        A.checkNotNullParameter(h0, "range");
        return h0.maxZoom-FK8aYYs$zoomable_release(this.a) - c.getMaxScale-FK8aYYs(this.finalZoom-_hLwfpc()) < 0.01f;
    }

    public final boolean isAtMinZoom(h h0) {
        A.checkNotNullParameter(h0, "range");
        return c.getMaxScale-FK8aYYs(this.finalZoom-_hLwfpc()) - h0.minZoom-FK8aYYs$zoomable_release(this.a) < 0.01f;
    }

    @Override
    public String toString() {
        return "ContentZoom(baseZoom=" + U0.toString-impl(this.a) + ", userZoom=" + this.b + ")";
    }
}

