package me.saket.telephoto.subsamplingimage.internal;

import O.i;
import O.l;
import O.r;
import androidx.compose.ui.layout.U0;
import g0.A;
import g0.B;
import g0.v;
import g0.x;

public abstract class n {
    public static final long coerceAtLeast-TemP2vQ(long v, long v1) {
        return B.IntSize(Z7.B.coerceAtLeast(A.getWidth-impl(v), A.getWidth-impl(v1)), Z7.B.coerceAtLeast(A.getHeight-impl(v), A.getHeight-impl(v1)));
    }

    public static final long coerceIn-dFh3_74(long v, long v1, long v2) {
        return B.IntSize(Z7.B.coerceIn(A.getWidth-impl(v), A.getWidth-impl(v1), A.getWidth-impl(v2)), Z7.B.coerceIn(A.getHeight-impl(v), A.getHeight-impl(v1), A.getHeight-impl(v2)));
    }

    public static final boolean contains-MZcJ67o(x x0, i i0) {
        kotlin.jvm.internal.A.checkNotNullParameter(x0, "$this$contains");
        return i0 == null ? false : x0.contains--gyyYBs(n.discardFractionalParts-k-4lQ0M(i0.unbox-impl()));
    }

    public static final long discardFractionalParts-k-4lQ0M(long v) {
        return v.IntOffset(((int)i.getX-impl(v)), ((int)i.getY-impl(v)));
    }

    public static final long discardFractionalParts-uvyYCjk(long v) {
        return B.IntSize(((int)r.getWidth-impl(v)), ((int)r.getHeight-impl(v)));
    }

    public static final x discardFractionalValues(l l0) {
        kotlin.jvm.internal.A.checkNotNullParameter(l0, "<this>");
        return new x(((int)l0.getLeft()), ((int)l0.getTop()), ((int)l0.getRight()), ((int)l0.getBottom()));
    }

    public static final float getMaxScale-FK8aYYs(long v) {
        return Math.max(U0.getScaleX-impl(v), U0.getScaleY-impl(v));
    }

    public static final int getMinDimension-ozmzZPI(long v) {
        return Math.min(Math.abs(A.getWidth-impl(v)), Math.abs(A.getHeight-impl(v)));
    }

    public static final boolean overlaps-O0kMr_c(l l0, long v) {
        kotlin.jvm.internal.A.checkNotNullParameter(l0, "$this$overlaps");
        return Float.compare(l0.getRight(), 0.0f) > 0 && ((float)A.getWidth-impl(v)) > l0.getLeft() && l0.getBottom() > 0.0f && ((float)A.getHeight-impl(v)) > l0.getTop();
    }

    public static final l scaledAndOffsetBy-8XQqqMA(x x0, long v, long v1) {
        kotlin.jvm.internal.A.checkNotNullParameter(x0, "$this$scaledAndOffsetBy");
        float f = U0.getScaleX-impl(v);
        float f1 = U0.getScaleX-impl(v);
        return new l(i.getX-impl(v1) + f * ((float)x0.getLeft()), i.getY-impl(v1) + U0.getScaleY-impl(v) * ((float)x0.getTop()), i.getX-impl(v1) + f1 * ((float)x0.getRight()), i.getY-impl(v1) + U0.getScaleY-impl(v) * ((float)x0.getBottom()));
    }

    public static final int toCeilInt(float f) {
        return (int)(((float)Math.ceil(f)));
    }
}

