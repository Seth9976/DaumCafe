package me.saket.telephoto.zoomable;

import B.e;
import O.i;
import O.r;
import androidx.compose.ui.graphics.J1;
import androidx.compose.ui.layout.U0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import me.saket.telephoto.zoomable.internal.c;

public final class o {
    public static final int $stable;
    public final boolean a;
    public final long b;
    public final long c;
    public final float d;
    public final long e;
    public final long f;
    public final i g;

    public o(boolean z, long v, long v1, float f, long v2, long v3, i i0, int v4, s s0) {
        this(z, ((v4 & 2) == 0 ? v : r.Companion.getUnspecified-NH-jbRc()), v1, ((v4 & 8) == 0 ? f : 0.0f), v2, ((v4 & 0x20) == 0 ? v3 : c.getZero(J1.Companion)), i0, null);
    }

    public o(boolean z, long v, long v1, float f, long v2, long v3, i i0, s s0) {
        super();
        this.a = z;
        this.b = v;
        this.c = v1;
        this.d = f;
        this.e = v2;
        this.f = v3;
        this.g = i0;
    }

    public final boolean component1() {
        return this.a;
    }

    public final long component2-NH-jbRc() {
        return this.b;
    }

    public final long component3-_hLwfpc() {
        return this.c;
    }

    public final float component4() {
        return this.d;
    }

    public final long component5-F1C5BW0() {
        return this.e;
    }

    public final long component6-SzJe1aQ() {
        return this.f;
    }

    public final i component7-_m7T9-E() {
        return this.g;
    }

    public final o copy-mxk4kfM(boolean z, long v, long v1, float f, long v2, long v3, i i0) {
        return new o(z, v, v1, f, v2, v3, i0, null);
    }

    public static o copy-mxk4kfM$default(o o0, boolean z, long v, long v1, float f, long v2, long v3, i i0, int v4, Object object0) {
        boolean z1 = (v4 & 1) == 0 ? z : o0.a;
        long v5 = (v4 & 2) == 0 ? v : o0.b;
        long v6 = (v4 & 4) == 0 ? v1 : o0.c;
        float f1 = (v4 & 8) == 0 ? f : o0.d;
        long v7 = (v4 & 16) == 0 ? v2 : o0.e;
        long v8 = (v4 & 0x20) == 0 ? v3 : o0.f;
        return (v4 & 0x40) == 0 ? o0.copy-mxk4kfM(z1, v5, v6, f1, v7, v8, i0) : o0.copy-mxk4kfM(z1, v5, v6, f1, v7, v8, o0.g);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof o)) {
            return false;
        }
        if(this.a != ((o)object0).a) {
            return false;
        }
        if(!r.equals-impl0(this.b, ((o)object0).b)) {
            return false;
        }
        if(!U0.equals-impl0(this.c, ((o)object0).c)) {
            return false;
        }
        if(Float.compare(this.d, ((o)object0).d) != 0) {
            return false;
        }
        if(!i.equals-impl0(this.e, ((o)object0).e)) {
            return false;
        }
        return J1.equals-impl0(this.f, ((o)object0).f) ? A.areEqual(this.g, ((o)object0).g) : false;
    }

    public final i getCentroid-_m7T9-E() {
        return this.g;
    }

    public final long getContentSize-NH-jbRc() {
        return this.b;
    }

    public final long getOffset-F1C5BW0() {
        return this.e;
    }

    public final float getRotationZ() {
        return this.d;
    }

    public final long getScale-_hLwfpc() {
        return this.c;
    }

    public final long getTransformOrigin-SzJe1aQ() {
        return this.f;
    }

    @Override
    public int hashCode() {
        int v = this.a;
        if(v) {
            v = 1;
        }
        int v1 = e.a(this.d, (U0.hashCode-impl(this.c) + (r.hashCode-impl(this.b) + v * 0x1F) * 0x1F) * 0x1F, 0x1F);
        int v2 = i.hashCode-impl(this.e);
        int v3 = J1.hashCode-impl(this.f);
        return this.g == null ? (v3 + (v2 + v1) * 0x1F) * 0x1F : (v3 + (v2 + v1) * 0x1F) * 0x1F + i.hashCode-impl(this.g.unbox-impl());
    }

    public final boolean isSpecified() {
        return this.a;
    }

    public final boolean isUnspecified() {
        return !this.a;
    }

    @Override
    public String toString() {
        String s = r.toString-impl(this.b);
        String s1 = U0.toString-impl(this.c);
        String s2 = i.toString-impl(this.e);
        return "ZoomableContentTransformation(isSpecified=" + this.a + ", contentSize=" + s + ", scale=" + s1 + ", rotationZ=" + this.d + ", offset=" + s2 + ", transformOrigin=" + J1.toString-impl(this.f) + ", centroid=" + this.g + ")";
    }
}

