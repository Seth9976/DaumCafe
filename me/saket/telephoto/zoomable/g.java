package me.saket.telephoto.zoomable;

import O.j;
import O.l;
import O.r;
import androidx.compose.ui.layout.B;
import androidx.compose.ui.layout.V0;
import androidx.compose.ui.unit.LayoutDirection;
import g0.u;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import me.saket.telephoto.zoomable.internal.c;

public final class g implements m {
    public final long a;
    public final B b;
    public final androidx.compose.ui.g c;

    public g(long v, B b0, androidx.compose.ui.g g0, s s0) {
        A.checkNotNullParameter(b0, "scale");
        A.checkNotNullParameter(g0, "alignment");
        super();
        this.a = v;
        this.b = b0;
        this.c = g0;
    }

    public final g copy-Pq9zytI(long v, B b0, androidx.compose.ui.g g0) {
        A.checkNotNullParameter(b0, "scale");
        A.checkNotNullParameter(g0, "alignment");
        return new g(v, b0, g0, null);
    }

    public static g copy-Pq9zytI$default(g g0, long v, B b0, androidx.compose.ui.g g1, int v1, Object object0) {
        if((v1 & 1) != 0) {
            v = g0.a;
        }
        if((v1 & 2) != 0) {
            b0 = g0.b;
        }
        if((v1 & 4) != 0) {
            g1 = g0.c;
        }
        return g0.copy-Pq9zytI(v, b0, g1);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof g)) {
            return false;
        }
        if(!r.equals-impl0(this.a, ((g)object0).a)) {
            return false;
        }
        return A.areEqual(this.b, ((g)object0).b) ? A.areEqual(this.c, ((g)object0).c) : false;
    }

    @Override
    public int hashCode() {
        return this.c.hashCode() + (this.b.hashCode() + r.hashCode-impl(this.a) * 0x1F) * 0x1F;
    }

    @Override  // me.saket.telephoto.zoomable.m
    public l location-TmRCtEA(long v, LayoutDirection layoutDirection0) {
        A.checkNotNullParameter(layoutDirection0, "direction");
        long v1 = this.b.computeScaleFactor-H7hwNQA(this.a, v);
        long v2 = V0.times-UQTWf7w(this.a, v1);
        long v3 = c.discardFractionalParts-uvyYCjk(v2);
        long v4 = c.discardFractionalParts-uvyYCjk(v);
        long v5 = this.c.align-KFBX0sM(v3, v4, layoutDirection0);
        return O.m.Rect-tz77jQw(j.Offset(u.getX-impl(v5), u.getY-impl(v5)), v2);
    }

    @Override  // me.saket.telephoto.zoomable.m
    public long size-E7KxVPU(long v) {
        return this.a;
    }

    @Override
    public String toString() {
        return "RelativeContentLocation(size=" + r.toString-impl(this.a) + ", scale=" + this.b + ", alignment=" + this.c + ")";
    }
}

