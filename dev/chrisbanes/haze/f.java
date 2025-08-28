package dev.chrisbanes.haze;

import O.i;
import O.j;
import O.l;
import O.s;
import androidx.compose.ui.graphics.a0;
import androidx.compose.ui.graphics.b0;
import androidx.compose.ui.w;
import kotlin.jvm.internal.A;

public abstract class f {
    public static final l boundsInLocal-Uv8p0NA(c c0, long v) {
        A.checkNotNullParameter(c0, "$this$boundsInLocal");
        if(!c0.isValid()) {
            return null;
        }
        return j.isUnspecified-k-4lQ0M(v) ? null : s.toRect-uvyYCjk(c0.getSize-NH-jbRc()).translate-k-4lQ0M(i.minus-MK-Hz9U(c0.getPositionOnScreen-F1C5BW0(), v));
    }

    public static final w haze(w w0, h h0, dev.chrisbanes.haze.j j0) {
        A.checkNotNullParameter(w0, "<this>");
        A.checkNotNullParameter(h0, "state");
        A.checkNotNullParameter(j0, "style");
        return w0.then(new HazeNodeElement(h0, j0));
    }

    public static w haze$default(w w0, h h0, dev.chrisbanes.haze.j j0, int v, Object object0) {
        if((v & 2) != 0) {
            j0 = e.style-gs-jSAA$default(e.INSTANCE, 0L, 0L, 0.0f, 0.0f, 15, null);
        }
        return f.haze(w0, h0, j0);
    }

    @kotlin.f
    public static final w haze-joJhUZM(w w0, h h0, long v, long v1, float f, float f1) {
        A.checkNotNullParameter(w0, "$this$haze");
        A.checkNotNullParameter(h0, "state");
        return f.haze(w0, h0, new dev.chrisbanes.haze.j(v1, f, f1, null));
    }

    public static w haze-joJhUZM$default(w w0, h h0, long v, long v1, float f, float f1, int v2, Object object0) {
        long v3 = (v2 & 4) == 0 ? v1 : e.INSTANCE.tint-l2rxGTc(v);
        float f2 = (v2 & 8) == 0 ? f : e.INSTANCE.getBlurRadius-D9Ej5fM();
        return (v2 & 16) == 0 ? f.haze-joJhUZM(w0, h0, v, v3, f2, f1) : f.haze-joJhUZM(w0, h0, v, v3, f2, 0.15f);
    }

    public static final dev.chrisbanes.haze.j resolveStyle(dev.chrisbanes.haze.j j0, dev.chrisbanes.haze.j j1) {
        A.checkNotNullParameter(j0, "default");
        A.checkNotNullParameter(j1, "child");
        long v = j1.getTint-0d7_KjU();
        a0 a00 = b0.Companion;
        if(v == a00.getUnspecified-0d7_KjU()) {
            v = j0.getTint-0d7_KjU();
        }
        if(v == a00.getUnspecified-0d7_KjU()) {
            v = a00.getTransparent-0d7_KjU();
        }
        float f = Float.isNaN(j1.getBlurRadius-D9Ej5fM()) ? j0.getBlurRadius-D9Ej5fM() : j1.getBlurRadius-D9Ej5fM();
        if(Float.isNaN(f)) {
            f = 0.0f;
        }
        float f1 = j1.getNoiseFactor();
        f1 = Float.compare(0.0f, f1) <= 0 && f1 <= 1.0f ? j1.getNoiseFactor() : j0.getNoiseFactor();
        return 0.0f > f1 || f1 > 1.0f ? new dev.chrisbanes.haze.j(v, f, 0.0f, null) : new dev.chrisbanes.haze.j(v, f, f1, null);
    }
}

