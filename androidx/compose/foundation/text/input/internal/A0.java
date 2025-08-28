package androidx.compose.foundation.text.input.internal;

import O.i;
import O.l;
import U7.a;
import androidx.compose.foundation.text.selection.G;

public abstract class a0 {
    public static final float a(long v, l l0) {
        if(G.containsInclusive-Uv8p0NA(l0, v)) {
            return 0.0f;
        }
        float f = i.getDistanceSquared-impl(i.minus-MK-Hz9U(l0.getTopLeft-F1C5BW0(), v));
        if(f >= 3.402823E+38f) {
            f = 3.402823E+38f;
        }
        float f1 = i.getDistanceSquared-impl(i.minus-MK-Hz9U(l0.getTopRight-F1C5BW0(), v));
        if(f1 < f) {
            f = f1;
        }
        float f2 = i.getDistanceSquared-impl(i.minus-MK-Hz9U(l0.getBottomLeft-F1C5BW0(), v));
        if(f2 < f) {
            f = f2;
        }
        float f3 = i.getDistanceSquared-impl(i.minus-MK-Hz9U(l0.getBottomRight-F1C5BW0(), v));
        return f3 < f ? f3 : f;
    }

    public static final int addExactOrElse(int v, int v1, a a0) {
        int v2 = v + v1;
        return ((v ^ v2) & (v1 ^ v2)) >= 0 ? v2 : ((Number)a0.invoke()).intValue();
    }

    public static final int findClosestRect-9KIMszo(long v, l l0, l l1) {
        int v1 = Float.compare(a0.a(v, l0), a0.a(v, l1));
        if(v1 == 0) {
            return 0;
        }
        return v1 >= 0 ? 1 : -1;
    }

    public static final int subtractExactOrElse(int v, int v1, a a0) {
        int v2 = v - v1;
        return ((v ^ v2) & (v1 ^ v)) >= 0 ? v2 : ((Number)a0.invoke()).intValue();
    }
}

