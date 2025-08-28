package dev.chrisbanes.haze;

import androidx.compose.ui.graphics.b0;
import androidx.compose.ui.graphics.m1;
import androidx.compose.ui.graphics.w1;
import androidx.compose.ui.w;
import kotlin.f;
import kotlin.jvm.internal.A;

public abstract class d {
    public static final w hazeChild(w w0, h h0, w1 w10, j j0) {
        A.checkNotNullParameter(w0, "<this>");
        A.checkNotNullParameter(h0, "state");
        A.checkNotNullParameter(w10, "shape");
        A.checkNotNullParameter(j0, "style");
        return w0.then(new HazeChildNodeElement(h0, w10, j0));
    }

    public static w hazeChild$default(w w0, h h0, w1 w10, j j0, int v, Object object0) {
        if((v & 2) != 0) {
            w10 = m1.getRectangleShape();
        }
        if((v & 4) != 0) {
            j0 = j.Companion.getUnspecified();
        }
        return d.hazeChild(w0, h0, w10, j0);
    }

    @f
    public static final w hazeChild-rXlOB7A(w w0, h h0, w1 w10, long v, float f, float f1) {
        A.checkNotNullParameter(w0, "$this$hazeChild");
        A.checkNotNullParameter(h0, "state");
        A.checkNotNullParameter(w10, "shape");
        return d.hazeChild(w0, h0, w10, new j(v, f, f1, null));
    }

    public static w hazeChild-rXlOB7A$default(w w0, h h0, w1 w10, long v, float f, float f1, int v1, Object object0) {
        if((v1 & 2) != 0) {
            w10 = m1.getRectangleShape();
        }
        if((v1 & 4) != 0) {
            v = b0.Companion.getUnspecified-0d7_KjU();
        }
        if((v1 & 8) != 0) {
            f = g0.j.Companion.getUnspecified-D9Ej5fM();
        }
        if((v1 & 16) != 0) {
            f1 = 1.401298E-45f;
        }
        return d.hazeChild-rXlOB7A(w0, h0, w10, v, f, f1);
    }
}

