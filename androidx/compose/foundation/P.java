package androidx.compose.foundation;

import O.b;
import O.c;
import O.i;
import O.o;
import androidx.compose.ui.draw.CacheDrawScope;
import androidx.compose.ui.draw.j;
import androidx.compose.ui.graphics.B;
import androidx.compose.ui.graphics.P;
import androidx.compose.ui.graphics.U0;
import androidx.compose.ui.graphics.c1;
import androidx.compose.ui.graphics.drawscope.m;
import androidx.compose.ui.graphics.m1;
import androidx.compose.ui.graphics.r;
import androidx.compose.ui.graphics.w1;
import androidx.compose.ui.graphics.x1;
import androidx.compose.ui.w;

public abstract class p {
    public static final long a(long v, float f) {
        return c.CornerRadius(Math.max(0.0f, b.getX-impl(v) - f), Math.max(0.0f, b.getY-impl(v) - f));
    }

    public static final U0 access$createRoundRectPath(U0 u00, o o0, float f, boolean z) {
        ((r)u00).reset();
        U0.addRoundRect$default(((r)u00), o0, null, 2, null);
        if(!z) {
            U0 u01 = B.Path();
            U0.addRoundRect$default(u01, new o(f, f, o0.getWidth() - f, o0.getHeight() - f, p.a(o0.getTopLeftCornerRadius-kKHJgLs(), f), p.a(o0.getTopRightCornerRadius-kKHJgLs(), f), p.a(o0.getBottomRightCornerRadius-kKHJgLs(), f), p.a(o0.getBottomLeftCornerRadius-kKHJgLs(), f), null), null, 2, null);
            ((r)u00).op-N5in7k0(((r)u00), u01, c1.Companion.getDifference-b3I0S0c());
            return (r)u00;
        }
        return (r)u00;
    }

    public static final j access$drawContentWithoutBorder(CacheDrawScope cacheDrawScope0) {
        return cacheDrawScope0.onDrawWithContent(BorderKt.drawContentWithoutBorder.1.INSTANCE);
    }

    // 去混淆评级： 低(20)
    public static final j access$drawRectBorder-NsqcLGU(CacheDrawScope cacheDrawScope0, P p0, long v, long v1, boolean z, float f) {
        long v2 = z ? i.Companion.getZero-F1C5BW0() : v;
        long v3 = z ? cacheDrawScope0.getSize-NH-jbRc() : v1;
        return z ? cacheDrawScope0.onDrawWithContent(new BorderKt.drawRectBorder.1(p0, v2, v3, m.INSTANCE)) : cacheDrawScope0.onDrawWithContent(new BorderKt.drawRectBorder.1(p0, v2, v3, new androidx.compose.ui.graphics.drawscope.o(f, 0.0f, 0, 0, null, 30, null)));
    }

    public static final long access$shrink-Kibmq7A(long v, float f) {
        return p.a(v, f);
    }

    public static final w border(w w0, androidx.compose.foundation.r r0, w1 w10) {
        return p.border-ziNgDLE(w0, r0.getWidth-D9Ej5fM(), r0.getBrush(), w10);
    }

    public static w border$default(w w0, androidx.compose.foundation.r r0, w1 w10, int v, Object object0) {
        if((v & 2) != 0) {
            w10 = m1.getRectangleShape();
        }
        return p.border(w0, r0, w10);
    }

    public static final w border-xT4_qwU(w w0, float f, long v, w1 w10) {
        return p.border-ziNgDLE(w0, f, new x1(v, null), w10);
    }

    public static w border-xT4_qwU$default(w w0, float f, long v, w1 w10, int v1, Object object0) {
        if((v1 & 4) != 0) {
            w10 = m1.getRectangleShape();
        }
        return p.border-xT4_qwU(w0, f, v, w10);
    }

    public static final w border-ziNgDLE(w w0, float f, P p0, w1 w10) {
        return w0.then(new BorderModifierNodeElement(f, p0, w10, null));
    }
}

