package me.saket.telephoto.zoomable;

import B.e;
import O.i;
import O.r;
import androidx.compose.animation.j0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

public final class f {
    public final long a;
    public final b b;
    public final long c;
    public final long d;

    public f(long v, b b0, long v1, long v2, s s0) {
        A.checkNotNullParameter(b0, "zoom");
        super();
        this.a = v;
        this.b = b0;
        this.c = v1;
        this.d = v2;
    }

    public final long component1-F1C5BW0() {
        return this.a;
    }

    public final b component2() {
        return this.b;
    }

    public final long component3-F1C5BW0() {
        return this.c;
    }

    public final long component4-NH-jbRc() {
        return this.d;
    }

    public final f copy-lq-_M4o(long v, b b0, long v1, long v2) {
        A.checkNotNullParameter(b0, "zoom");
        return new f(v, b0, v1, v2, null);
    }

    public static f copy-lq-_M4o$default(f f0, long v, b b0, long v1, long v2, int v3, Object object0) {
        long v4 = (v3 & 1) == 0 ? v : f0.a;
        b b1 = (v3 & 2) == 0 ? b0 : f0.b;
        long v5 = (v3 & 4) == 0 ? v1 : f0.c;
        return (v3 & 8) == 0 ? f0.copy-lq-_M4o(v4, b1, v5, v2) : f0.copy-lq-_M4o(v4, b1, v5, f0.d);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof f)) {
            return false;
        }
        if(!i.equals-impl0(this.a, ((f)object0).a)) {
            return false;
        }
        if(!A.areEqual(this.b, ((f)object0).b)) {
            return false;
        }
        return i.equals-impl0(this.c, ((f)object0).c) ? r.equals-impl0(this.d, ((f)object0).d) : false;
    }

    public final long getContentSize-NH-jbRc() {
        return this.d;
    }

    public final long getLastCentroid-F1C5BW0() {
        return this.c;
    }

    public final long getOffset-F1C5BW0() {
        return this.a;
    }

    public final b getZoom() {
        return this.b;
    }

    @Override
    public int hashCode() {
        return r.hashCode-impl(this.d) + (i.hashCode-impl(this.c) + (this.b.hashCode() + i.hashCode-impl(this.a) * 0x1F) * 0x1F) * 0x1F;
    }

    @Override
    public String toString() {
        String s = i.toString-impl(this.a);
        String s1 = i.toString-impl(this.c);
        String s2 = r.toString-impl(this.d);
        StringBuilder stringBuilder0 = e.y("RawTransformation(offset=", s, ", zoom=");
        stringBuilder0.append(this.b);
        stringBuilder0.append(", lastCentroid=");
        stringBuilder0.append(s1);
        stringBuilder0.append(", contentSize=");
        return j0.r(stringBuilder0, s2, ")");
    }
}

