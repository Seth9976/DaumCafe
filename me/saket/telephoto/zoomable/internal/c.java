package me.saket.telephoto.zoomable.internal;

import O.i;
import O.j;
import O.r;
import O.s;
import U7.l;
import W7.d;
import androidx.compose.ui.graphics.I1;
import androidx.compose.ui.graphics.K1;
import androidx.compose.ui.layout.T0;
import androidx.compose.ui.layout.U0;
import androidx.compose.ui.layout.V0;
import g0.B;
import kotlin.jvm.internal.A;
import me.saket.telephoto.zoomable.b;

public abstract class c {
    public static final long discardFractionalParts-uvyYCjk(long v) {
        return B.IntSize(((int)r.getWidth-impl(v)), ((int)r.getHeight-impl(v)));
    }

    public static final long div-3MmeM6k(long v, b b0) {
        A.checkNotNullParameter(b0, "zoom");
        return c.div-v9Z02wA(v, b0.finalZoom-_hLwfpc());
    }

    public static final long div-v9Z02wA(long v, long v1) {
        return j.Offset(i.getX-impl(v) / U0.getScaleX-impl(v1), i.getY-impl(v) / U0.getScaleY-impl(v1));
    }

    public static final float getMaxScale-FK8aYYs(long v) {
        return Math.max(U0.getScaleX-impl(v), U0.getScaleY-impl(v));
    }

    public static final long getZero(I1 i10) {
        A.checkNotNullParameter(i10, "<this>");
        return K1.TransformOrigin(0.0f, 0.0f);
    }

    public static final long getZero(T0 t00) {
        A.checkNotNullParameter(t00, "<this>");
        return V0.ScaleFactor(0.0f, 0.0f);
    }

    public static final boolean isPositiveAndFinite-FK8aYYs(long v) {
        if(U0.getScaleX-impl(v) >= 0.0f && U0.getScaleY-impl(v) >= 0.0f) {
            float f = U0.getScaleX-impl(v);
            if(!Float.isInfinite(f) && !Float.isNaN(f)) {
                float f1 = U0.getScaleY-impl(v);
                return !Float.isInfinite(f1) && !Float.isNaN(f1);
            }
        }
        return false;
    }

    public static final long roundToIntSize-uvyYCjk(long v) {
        return B.IntSize(d.roundToInt(r.getWidth-impl(v)), d.roundToInt(r.getHeight-impl(v)));
    }

    public static final long times-3MmeM6k(long v, b b0) {
        A.checkNotNullParameter(b0, "zoom");
        return c.times-v9Z02wA(v, b0.finalZoom-_hLwfpc());
    }

    public static final long times-TmRCtEA(long v, b b0) {
        A.checkNotNullParameter(b0, "zoom");
        return c.times-UQTWf7w(v, b0.finalZoom-_hLwfpc());
    }

    public static final long times-UQTWf7w(long v, long v1) {
        float f = r.getWidth-impl(v);
        float f1 = U0.getScaleX-impl(v1);
        float f2 = r.getHeight-impl(v);
        return s.Size(f1 * f, U0.getScaleY-impl(v1) * f2);
    }

    public static final long times-v9Z02wA(long v, long v1) {
        return j.Offset(U0.getScaleX-impl(v1) * i.getX-impl(v), U0.getScaleY-impl(v1) * i.getY-impl(v));
    }

    public static final long unaryMinus-FK8aYYs(long v) {
        return U0.times-44nBxM0(v, -1.0f);
    }

    public static final long withZoomAndTranslate-aysBKyA(long v, long v1, long v2, l l0) {
        A.checkNotNullParameter(l0, "action");
        return c.div-v9Z02wA(i.minus-MK-Hz9U(((i)l0.invoke(i.box-impl(i.plus-MK-Hz9U(c.times-v9Z02wA(v, v1), v2)))).unbox-impl(), v2), v1);
    }
}

