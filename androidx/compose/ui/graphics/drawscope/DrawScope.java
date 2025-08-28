package androidx.compose.ui.graphics.drawscope;

import O.b;
import O.r;
import O.s;
import U7.l;
import androidx.compose.ui.graphics.A0;
import androidx.compose.ui.graphics.B1;
import androidx.compose.ui.graphics.P;
import androidx.compose.ui.graphics.T;
import androidx.compose.ui.graphics.U0;
import androidx.compose.ui.graphics.W0;
import androidx.compose.ui.graphics.d0;
import androidx.compose.ui.graphics.layer.GraphicsLayer;
import androidx.compose.ui.unit.LayoutDirection;
import g0.B;
import g0.e;
import g0.o;
import g0.u;
import java.util.List;
import kotlin.L;
import kotlin.f;

public interface DrawScope extends e {
    public static final i Companion;

    static {
        DrawScope.Companion = i.a;
    }

    static long a(long v, long v1) {
        return s.Size(r.getWidth-impl(v) - O.i.getX-impl(v1), r.getHeight-impl(v) - O.i.getY-impl(v1));
    }

    static void access$drawImage-AZ2fEMs$jd(DrawScope drawScope0, A0 a00, long v, long v1, long v2, long v3, float f, j j0, d0 d00, int v4, int v5) {
        drawScope0.super.drawImage-AZ2fEMs(a00, v, v1, v2, v3, f, j0, d00, v4, v5);
    }

    static long access$getCenter-F1C5BW0$jd(DrawScope drawScope0) {
        return drawScope0.super.getCenter-F1C5BW0();
    }

    static long access$getSize-NH-jbRc$jd(DrawScope drawScope0) {
        return drawScope0.super.getSize-NH-jbRc();
    }

    static void access$record-JVtK1S4$jd(DrawScope drawScope0, GraphicsLayer graphicsLayer0, long v, l l0) {
        drawScope0.super.record-JVtK1S4(graphicsLayer0, v, l0);
    }

    static int access$roundToPx--R2X_6o$jd(DrawScope drawScope0, long v) {
        return drawScope0.super.roundToPx--R2X_6o(v);
    }

    static int access$roundToPx-0680j_4$jd(DrawScope drawScope0, float f) {
        return drawScope0.super.roundToPx-0680j_4(f);
    }

    static float access$toDp-GaN1DYA$jd(DrawScope drawScope0, long v) {
        return drawScope0.super.toDp-GaN1DYA(v);
    }

    static float access$toDp-u2uoSUM$jd(DrawScope drawScope0, float f) {
        return drawScope0.super.toDp-u2uoSUM(f);
    }

    static float access$toDp-u2uoSUM$jd(DrawScope drawScope0, int v) {
        return drawScope0.super.toDp-u2uoSUM(v);
    }

    static long access$toDpSize-k-rfVVM$jd(DrawScope drawScope0, long v) {
        return drawScope0.super.toDpSize-k-rfVVM(v);
    }

    static float access$toPx--R2X_6o$jd(DrawScope drawScope0, long v) {
        return drawScope0.super.toPx--R2X_6o(v);
    }

    static float access$toPx-0680j_4$jd(DrawScope drawScope0, float f) {
        return drawScope0.super.toPx-0680j_4(f);
    }

    static O.l access$toRect$jd(DrawScope drawScope0, o o0) {
        return drawScope0.super.toRect(o0);
    }

    static long access$toSize-XkaWNTQ$jd(DrawScope drawScope0, long v) {
        return drawScope0.super.toSize-XkaWNTQ(v);
    }

    static long access$toSp-0xMU5do$jd(DrawScope drawScope0, float f) {
        return drawScope0.super.toSp-0xMU5do(f);
    }

    static long access$toSp-kPz2Gy4$jd(DrawScope drawScope0, float f) {
        return drawScope0.super.toSp-kPz2Gy4(f);
    }

    static long access$toSp-kPz2Gy4$jd(DrawScope drawScope0, int v) {
        return drawScope0.super.toSp-kPz2Gy4(v);
    }

    void drawArc-illE91I(P arg1, float arg2, float arg3, boolean arg4, long arg5, long arg6, float arg7, j arg8, d0 arg9, int arg10);

    static void drawArc-illE91I$default(DrawScope drawScope0, P p0, float f, float f1, boolean z, long v, long v1, float f2, j j0, d0 d00, int v2, int v3, Object object0) {
        if(object0 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: drawArc-illE91I");
        }
        long v4 = (v3 & 16) == 0 ? v : O.i.Companion.getZero-F1C5BW0();
        long v5 = (v3 & 0x20) == 0 ? v1 : DrawScope.a(drawScope0.getSize-NH-jbRc(), v4);
        j j1 = (v3 & 0x80) == 0 ? j0 : m.INSTANCE;
        drawScope0.drawArc-illE91I(p0, f, f1, z, v4, v5, ((v3 & 0x40) == 0 ? f2 : 1.0f), j1, ((v3 & 0x100) == 0 ? d00 : null), ((v3 & 0x200) == 0 ? v2 : DrawScope.Companion.getDefaultBlendMode-0nO6VwU()));
    }

    void drawArc-yD3GUKo(long arg1, float arg2, float arg3, boolean arg4, long arg5, long arg6, float arg7, j arg8, d0 arg9, int arg10);

    static void drawArc-yD3GUKo$default(DrawScope drawScope0, long v, float f, float f1, boolean z, long v1, long v2, float f2, j j0, d0 d00, int v3, int v4, Object object0) {
        if(object0 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: drawArc-yD3GUKo");
        }
        long v5 = (v4 & 16) == 0 ? v1 : O.i.Companion.getZero-F1C5BW0();
        long v6 = (v4 & 0x20) == 0 ? v2 : DrawScope.a(drawScope0.getSize-NH-jbRc(), v5);
        j j1 = (v4 & 0x80) == 0 ? j0 : m.INSTANCE;
        drawScope0.drawArc-yD3GUKo(v, f, f1, z, v5, v6, ((v4 & 0x40) == 0 ? f2 : 1.0f), j1, ((v4 & 0x100) == 0 ? d00 : null), ((v4 & 0x200) == 0 ? v3 : DrawScope.Companion.getDefaultBlendMode-0nO6VwU()));
    }

    void drawCircle-V9BoPsw(P arg1, float arg2, long arg3, float arg4, j arg5, d0 arg6, int arg7);

    static void drawCircle-V9BoPsw$default(DrawScope drawScope0, P p0, float f, long v, float f1, j j0, d0 d00, int v1, int v2, Object object0) {
        if(object0 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: drawCircle-V9BoPsw");
        }
        float f2 = (v2 & 2) == 0 ? f : r.getMinDimension-impl(drawScope0.getSize-NH-jbRc()) / 2.0f;
        long v3 = (v2 & 4) == 0 ? v : drawScope0.getCenter-F1C5BW0();
        j j1 = (v2 & 16) == 0 ? j0 : m.INSTANCE;
        drawScope0.drawCircle-V9BoPsw(p0, f2, v3, ((v2 & 8) == 0 ? f1 : 1.0f), j1, ((v2 & 0x20) == 0 ? d00 : null), ((v2 & 0x40) == 0 ? v1 : DrawScope.Companion.getDefaultBlendMode-0nO6VwU()));
    }

    void drawCircle-VaOC9Bg(long arg1, float arg2, long arg3, float arg4, j arg5, d0 arg6, int arg7);

    static void drawCircle-VaOC9Bg$default(DrawScope drawScope0, long v, float f, long v1, float f1, j j0, d0 d00, int v2, int v3, Object object0) {
        if(object0 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: drawCircle-VaOC9Bg");
        }
        float f2 = (v3 & 2) == 0 ? f : r.getMinDimension-impl(drawScope0.getSize-NH-jbRc()) / 2.0f;
        long v4 = (v3 & 4) == 0 ? v1 : drawScope0.getCenter-F1C5BW0();
        j j1 = (v3 & 16) == 0 ? j0 : m.INSTANCE;
        drawScope0.drawCircle-VaOC9Bg(v, f2, v4, ((v3 & 8) == 0 ? f1 : 1.0f), j1, ((v3 & 0x20) == 0 ? d00 : null), ((v3 & 0x40) == 0 ? v2 : DrawScope.Companion.getDefaultBlendMode-0nO6VwU()));
    }

    @f
    void drawImage-9jGpkUE(A0 arg1, long arg2, long arg3, long arg4, long arg5, float arg6, j arg7, d0 arg8, int arg9);

    static void drawImage-9jGpkUE$default(DrawScope drawScope0, A0 a00, long v, long v1, long v2, long v3, float f, j j0, d0 d00, int v4, int v5, Object object0) {
        if(object0 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: drawImage-9jGpkUE");
        }
        long v6 = (v5 & 2) == 0 ? v : u.Companion.getZero-nOcc-ac();
        long v7 = (v5 & 4) == 0 ? v1 : B.IntSize(((androidx.compose.ui.graphics.l)a00).getWidth(), ((androidx.compose.ui.graphics.l)a00).getHeight());
        long v8 = (v5 & 8) == 0 ? v2 : u.Companion.getZero-nOcc-ac();
        j j1 = (v5 & 0x40) == 0 ? j0 : m.INSTANCE;
        drawScope0.drawImage-9jGpkUE(a00, v6, v7, v8, ((v5 & 16) == 0 ? v3 : v7), ((v5 & 0x20) == 0 ? f : 1.0f), j1, ((v5 & 0x80) == 0 ? d00 : null), ((v5 & 0x100) == 0 ? v4 : DrawScope.Companion.getDefaultBlendMode-0nO6VwU()));
    }

    default void drawImage-AZ2fEMs(A0 a00, long v, long v1, long v2, long v3, float f, j j0, d0 d00, int v4, int v5) {
        DrawScope.drawImage-AZ2fEMs$default(this, a00, v, v1, v2, v3, f, j0, d00, v4, 0, 0x200, null);
    }

    static void drawImage-AZ2fEMs$default(DrawScope drawScope0, A0 a00, long v, long v1, long v2, long v3, float f, j j0, d0 d00, int v4, int v5, int v6, Object object0) {
        if(object0 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: drawImage-AZ2fEMs");
        }
        long v7 = (v6 & 2) == 0 ? v : u.Companion.getZero-nOcc-ac();
        long v8 = (v6 & 4) == 0 ? v1 : B.IntSize(((androidx.compose.ui.graphics.l)a00).getWidth(), ((androidx.compose.ui.graphics.l)a00).getHeight());
        long v9 = (v6 & 8) == 0 ? v2 : u.Companion.getZero-nOcc-ac();
        j j1 = (v6 & 0x40) == 0 ? j0 : m.INSTANCE;
        drawScope0.drawImage-AZ2fEMs(a00, v7, v8, v9, ((v6 & 16) == 0 ? v3 : v8), ((v6 & 0x20) == 0 ? f : 1.0f), j1, ((v6 & 0x80) == 0 ? d00 : null), ((v6 & 0x100) == 0 ? v4 : DrawScope.Companion.getDefaultBlendMode-0nO6VwU()), ((v6 & 0x200) == 0 ? v5 : DrawScope.Companion.getDefaultFilterQuality-f-v9h1I()));
    }

    void drawImage-gbVJVH8(A0 arg1, long arg2, float arg3, j arg4, d0 arg5, int arg6);

    static void drawImage-gbVJVH8$default(DrawScope drawScope0, A0 a00, long v, float f, j j0, d0 d00, int v1, int v2, Object object0) {
        if(object0 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: drawImage-gbVJVH8");
        }
        long v3 = (v2 & 2) == 0 ? v : O.i.Companion.getZero-F1C5BW0();
        j j1 = (v2 & 8) == 0 ? j0 : m.INSTANCE;
        drawScope0.drawImage-gbVJVH8(a00, v3, ((v2 & 4) == 0 ? f : 1.0f), j1, ((v2 & 16) == 0 ? d00 : null), ((v2 & 0x20) == 0 ? v1 : DrawScope.Companion.getDefaultBlendMode-0nO6VwU()));
    }

    void drawLine-1RTmtNc(P arg1, long arg2, long arg3, float arg4, int arg5, W0 arg6, float arg7, d0 arg8, int arg9);

    static void drawLine-1RTmtNc$default(DrawScope drawScope0, P p0, long v, long v1, float f, int v2, W0 w00, float f1, d0 d00, int v3, int v4, Object object0) {
        if(object0 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: drawLine-1RTmtNc");
        }
        drawScope0.drawLine-1RTmtNc(p0, v, v1, ((v4 & 8) == 0 ? f : 0.0f), ((v4 & 16) == 0 ? v2 : androidx.compose.ui.graphics.drawscope.o.Companion.getDefaultCap-KaPHkGw()), ((v4 & 0x20) == 0 ? w00 : null), ((v4 & 0x40) == 0 ? f1 : 1.0f), ((v4 & 0x80) == 0 ? d00 : null), ((v4 & 0x100) == 0 ? v3 : DrawScope.Companion.getDefaultBlendMode-0nO6VwU()));
    }

    void drawLine-NGM6Ib0(long arg1, long arg2, long arg3, float arg4, int arg5, W0 arg6, float arg7, d0 arg8, int arg9);

    static void drawLine-NGM6Ib0$default(DrawScope drawScope0, long v, long v1, long v2, float f, int v3, W0 w00, float f1, d0 d00, int v4, int v5, Object object0) {
        if(object0 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: drawLine-NGM6Ib0");
        }
        drawScope0.drawLine-NGM6Ib0(v, v1, v2, ((v5 & 8) == 0 ? f : 0.0f), ((v5 & 16) == 0 ? v3 : androidx.compose.ui.graphics.drawscope.o.Companion.getDefaultCap-KaPHkGw()), ((v5 & 0x20) == 0 ? w00 : null), ((v5 & 0x40) == 0 ? f1 : 1.0f), ((v5 & 0x80) == 0 ? d00 : null), ((v5 & 0x100) == 0 ? v4 : DrawScope.Companion.getDefaultBlendMode-0nO6VwU()));
    }

    void drawOval-AsUm42w(P arg1, long arg2, long arg3, float arg4, j arg5, d0 arg6, int arg7);

    static void drawOval-AsUm42w$default(DrawScope drawScope0, P p0, long v, long v1, float f, j j0, d0 d00, int v2, int v3, Object object0) {
        if(object0 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: drawOval-AsUm42w");
        }
        long v4 = (v3 & 2) == 0 ? v : O.i.Companion.getZero-F1C5BW0();
        long v5 = (v3 & 4) == 0 ? v1 : DrawScope.a(drawScope0.getSize-NH-jbRc(), v4);
        j j1 = (v3 & 16) == 0 ? j0 : m.INSTANCE;
        drawScope0.drawOval-AsUm42w(p0, v4, v5, ((v3 & 8) == 0 ? f : 1.0f), j1, ((v3 & 0x20) == 0 ? d00 : null), ((v3 & 0x40) == 0 ? v2 : DrawScope.Companion.getDefaultBlendMode-0nO6VwU()));
    }

    void drawOval-n-J9OG0(long arg1, long arg2, long arg3, float arg4, j arg5, d0 arg6, int arg7);

    static void drawOval-n-J9OG0$default(DrawScope drawScope0, long v, long v1, long v2, float f, j j0, d0 d00, int v3, int v4, Object object0) {
        if(object0 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: drawOval-n-J9OG0");
        }
        long v5 = (v4 & 2) == 0 ? v1 : O.i.Companion.getZero-F1C5BW0();
        long v6 = (v4 & 4) == 0 ? v2 : DrawScope.a(drawScope0.getSize-NH-jbRc(), v5);
        j j1 = (v4 & 16) == 0 ? j0 : m.INSTANCE;
        drawScope0.drawOval-n-J9OG0(v, v5, v6, ((v4 & 8) == 0 ? f : 1.0f), j1, ((v4 & 0x20) == 0 ? d00 : null), ((v4 & 0x40) == 0 ? v3 : DrawScope.Companion.getDefaultBlendMode-0nO6VwU()));
    }

    void drawPath-GBMwjPU(U0 arg1, P arg2, float arg3, j arg4, d0 arg5, int arg6);

    static void drawPath-GBMwjPU$default(DrawScope drawScope0, U0 u00, P p0, float f, j j0, d0 d00, int v, int v1, Object object0) {
        if(object0 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: drawPath-GBMwjPU");
        }
        if((v1 & 4) != 0) {
            f = 1.0f;
        }
        if((v1 & 8) != 0) {
            j0 = m.INSTANCE;
        }
        if((v1 & 16) != 0) {
            d00 = null;
        }
        if((v1 & 0x20) != 0) {
            v = DrawScope.Companion.getDefaultBlendMode-0nO6VwU();
        }
        drawScope0.drawPath-GBMwjPU(u00, p0, f, j0, d00, v);
    }

    void drawPath-LG529CI(U0 arg1, long arg2, float arg3, j arg4, d0 arg5, int arg6);

    static void drawPath-LG529CI$default(DrawScope drawScope0, U0 u00, long v, float f, j j0, d0 d00, int v1, int v2, Object object0) {
        if(object0 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: drawPath-LG529CI");
        }
        j j1 = (v2 & 8) == 0 ? j0 : m.INSTANCE;
        drawScope0.drawPath-LG529CI(u00, v, ((v2 & 4) == 0 ? f : 1.0f), j1, ((v2 & 16) == 0 ? d00 : null), ((v2 & 0x20) == 0 ? v1 : DrawScope.Companion.getDefaultBlendMode-0nO6VwU()));
    }

    void drawPoints-F8ZwMP8(List arg1, int arg2, long arg3, float arg4, int arg5, W0 arg6, float arg7, d0 arg8, int arg9);

    static void drawPoints-F8ZwMP8$default(DrawScope drawScope0, List list0, int v, long v1, float f, int v2, W0 w00, float f1, d0 d00, int v3, int v4, Object object0) {
        if(object0 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: drawPoints-F8ZwMP8");
        }
        drawScope0.drawPoints-F8ZwMP8(list0, v, v1, ((v4 & 8) == 0 ? f : 0.0f), ((v4 & 16) == 0 ? v2 : B1.Companion.getButt-KaPHkGw()), ((v4 & 0x20) == 0 ? w00 : null), ((v4 & 0x40) == 0 ? f1 : 1.0f), ((v4 & 0x80) == 0 ? d00 : null), ((v4 & 0x100) == 0 ? v3 : DrawScope.Companion.getDefaultBlendMode-0nO6VwU()));
    }

    void drawPoints-Gsft0Ws(List arg1, int arg2, P arg3, float arg4, int arg5, W0 arg6, float arg7, d0 arg8, int arg9);

    static void drawPoints-Gsft0Ws$default(DrawScope drawScope0, List list0, int v, P p0, float f, int v1, W0 w00, float f1, d0 d00, int v2, int v3, Object object0) {
        if(object0 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: drawPoints-Gsft0Ws");
        }
        drawScope0.drawPoints-Gsft0Ws(list0, v, p0, ((v3 & 8) == 0 ? f : 0.0f), ((v3 & 16) == 0 ? v1 : B1.Companion.getButt-KaPHkGw()), ((v3 & 0x20) == 0 ? w00 : null), ((v3 & 0x40) == 0 ? f1 : 1.0f), ((v3 & 0x80) == 0 ? d00 : null), ((v3 & 0x100) == 0 ? v2 : DrawScope.Companion.getDefaultBlendMode-0nO6VwU()));
    }

    void drawRect-AsUm42w(P arg1, long arg2, long arg3, float arg4, j arg5, d0 arg6, int arg7);

    static void drawRect-AsUm42w$default(DrawScope drawScope0, P p0, long v, long v1, float f, j j0, d0 d00, int v2, int v3, Object object0) {
        if(object0 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: drawRect-AsUm42w");
        }
        long v4 = (v3 & 2) == 0 ? v : O.i.Companion.getZero-F1C5BW0();
        long v5 = (v3 & 4) == 0 ? v1 : DrawScope.a(drawScope0.getSize-NH-jbRc(), v4);
        j j1 = (v3 & 16) == 0 ? j0 : m.INSTANCE;
        drawScope0.drawRect-AsUm42w(p0, v4, v5, ((v3 & 8) == 0 ? f : 1.0f), j1, ((v3 & 0x20) == 0 ? d00 : null), ((v3 & 0x40) == 0 ? v2 : DrawScope.Companion.getDefaultBlendMode-0nO6VwU()));
    }

    void drawRect-n-J9OG0(long arg1, long arg2, long arg3, float arg4, j arg5, d0 arg6, int arg7);

    static void drawRect-n-J9OG0$default(DrawScope drawScope0, long v, long v1, long v2, float f, j j0, d0 d00, int v3, int v4, Object object0) {
        if(object0 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: drawRect-n-J9OG0");
        }
        long v5 = (v4 & 2) == 0 ? v1 : O.i.Companion.getZero-F1C5BW0();
        long v6 = (v4 & 4) == 0 ? v2 : DrawScope.a(drawScope0.getSize-NH-jbRc(), v5);
        j j1 = (v4 & 16) == 0 ? j0 : m.INSTANCE;
        drawScope0.drawRect-n-J9OG0(v, v5, v6, ((v4 & 8) == 0 ? f : 1.0f), j1, ((v4 & 0x20) == 0 ? d00 : null), ((v4 & 0x40) == 0 ? v3 : DrawScope.Companion.getDefaultBlendMode-0nO6VwU()));
    }

    void drawRoundRect-ZuiqVtQ(P arg1, long arg2, long arg3, long arg4, float arg5, j arg6, d0 arg7, int arg8);

    static void drawRoundRect-ZuiqVtQ$default(DrawScope drawScope0, P p0, long v, long v1, long v2, float f, j j0, d0 d00, int v3, int v4, Object object0) {
        if(object0 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: drawRoundRect-ZuiqVtQ");
        }
        long v5 = (v4 & 2) == 0 ? v : O.i.Companion.getZero-F1C5BW0();
        long v6 = (v4 & 4) == 0 ? v1 : DrawScope.a(drawScope0.getSize-NH-jbRc(), v5);
        long v7 = (v4 & 8) == 0 ? v2 : b.Companion.getZero-kKHJgLs();
        j j1 = (v4 & 0x20) == 0 ? j0 : m.INSTANCE;
        drawScope0.drawRoundRect-ZuiqVtQ(p0, v5, v6, v7, ((v4 & 16) == 0 ? f : 1.0f), j1, ((v4 & 0x40) == 0 ? d00 : null), ((v4 & 0x80) == 0 ? v3 : DrawScope.Companion.getDefaultBlendMode-0nO6VwU()));
    }

    void drawRoundRect-u-Aw5IA(long arg1, long arg2, long arg3, long arg4, j arg5, float arg6, d0 arg7, int arg8);

    static void drawRoundRect-u-Aw5IA$default(DrawScope drawScope0, long v, long v1, long v2, long v3, j j0, float f, d0 d00, int v4, int v5, Object object0) {
        if(object0 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: drawRoundRect-u-Aw5IA");
        }
        long v6 = (v5 & 2) == 0 ? v1 : O.i.Companion.getZero-F1C5BW0();
        long v7 = (v5 & 4) == 0 ? v2 : DrawScope.a(drawScope0.getSize-NH-jbRc(), v6);
        long v8 = (v5 & 8) == 0 ? v3 : b.Companion.getZero-kKHJgLs();
        j j1 = (v5 & 16) == 0 ? j0 : m.INSTANCE;
        drawScope0.drawRoundRect-u-Aw5IA(v, v6, v7, v8, j1, ((v5 & 0x20) == 0 ? f : 1.0f), ((v5 & 0x40) == 0 ? d00 : null), ((v5 & 0x80) == 0 ? v4 : DrawScope.Companion.getDefaultBlendMode-0nO6VwU()));
    }

    default long getCenter-F1C5BW0() {
        return s.getCenter-uvyYCjk(((androidx.compose.ui.graphics.drawscope.b)this.getDrawContext()).getSize-NH-jbRc());
    }

    @Override  // g0.e
    float getDensity();

    g getDrawContext();

    @Override  // g0.e
    float getFontScale();

    LayoutDirection getLayoutDirection();

    default long getSize-NH-jbRc() {
        return ((androidx.compose.ui.graphics.drawscope.b)this.getDrawContext()).getSize-NH-jbRc();
    }

    default void record-JVtK1S4(GraphicsLayer graphicsLayer0, long v, l l0) {
        graphicsLayer0.record-mL-hObY(this, this.getLayoutDirection(), v, new l(l0) {
            final l $block;

            {
                DrawScope.this = drawScope0;
                this.$block = l0;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((DrawScope)object0));
                return L.INSTANCE;
            }

            public final void invoke(DrawScope drawScope0) {
                DrawScope drawScope1 = DrawScope.this;
                e e0 = ((androidx.compose.ui.graphics.drawscope.b)drawScope0.getDrawContext()).getDensity();
                LayoutDirection layoutDirection0 = ((androidx.compose.ui.graphics.drawscope.b)drawScope0.getDrawContext()).getLayoutDirection();
                T t0 = ((androidx.compose.ui.graphics.drawscope.b)drawScope0.getDrawContext()).getCanvas();
                long v = ((androidx.compose.ui.graphics.drawscope.b)drawScope0.getDrawContext()).getSize-NH-jbRc();
                GraphicsLayer graphicsLayer0 = ((androidx.compose.ui.graphics.drawscope.b)drawScope0.getDrawContext()).getGraphicsLayer();
                e e1 = ((androidx.compose.ui.graphics.drawscope.b)drawScope1.getDrawContext()).getDensity();
                LayoutDirection layoutDirection1 = ((androidx.compose.ui.graphics.drawscope.b)drawScope1.getDrawContext()).getLayoutDirection();
                T t1 = ((androidx.compose.ui.graphics.drawscope.b)drawScope1.getDrawContext()).getCanvas();
                long v1 = ((androidx.compose.ui.graphics.drawscope.b)drawScope1.getDrawContext()).getSize-NH-jbRc();
                GraphicsLayer graphicsLayer1 = ((androidx.compose.ui.graphics.drawscope.b)drawScope1.getDrawContext()).getGraphicsLayer();
                androidx.compose.ui.graphics.drawscope.b b0 = (androidx.compose.ui.graphics.drawscope.b)drawScope1.getDrawContext();
                b0.setDensity(e0);
                b0.setLayoutDirection(layoutDirection0);
                b0.setCanvas(t0);
                b0.setSize-uvyYCjk(v);
                b0.setGraphicsLayer(graphicsLayer0);
                t0.save();
                try {
                    this.$block.invoke(drawScope1);
                }
                catch(Throwable throwable0) {
                    t0.restore();
                    androidx.compose.ui.graphics.drawscope.b b1 = (androidx.compose.ui.graphics.drawscope.b)drawScope1.getDrawContext();
                    b1.setDensity(e1);
                    b1.setLayoutDirection(layoutDirection1);
                    b1.setCanvas(t1);
                    b1.setSize-uvyYCjk(v1);
                    b1.setGraphicsLayer(graphicsLayer1);
                    throw throwable0;
                }
                t0.restore();
                androidx.compose.ui.graphics.drawscope.b b2 = (androidx.compose.ui.graphics.drawscope.b)drawScope1.getDrawContext();
                b2.setDensity(e1);
                b2.setLayoutDirection(layoutDirection1);
                b2.setCanvas(t1);
                b2.setSize-uvyYCjk(v1);
                b2.setGraphicsLayer(graphicsLayer1);
            }
        });
    }

    static void record-JVtK1S4$default(DrawScope drawScope0, GraphicsLayer graphicsLayer0, long v, l l0, int v1, Object object0) {
        if(object0 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: record-JVtK1S4");
        }
        if((v1 & 1) != 0) {
            v = B.toIntSize-uvyYCjk(drawScope0.getSize-NH-jbRc());
        }
        drawScope0.record-JVtK1S4(graphicsLayer0, v, l0);
    }

    @Override  // g0.e
    default int roundToPx--R2X_6o(long v) {
        return e.super.roundToPx--R2X_6o(v);
    }

    @Override  // g0.e
    default int roundToPx-0680j_4(float f) {
        return e.super.roundToPx-0680j_4(f);
    }

    @Override  // g0.e
    default float toDp-GaN1DYA(long v) {
        return super.toDp-GaN1DYA(v);
    }

    @Override  // g0.e
    default float toDp-u2uoSUM(float f) {
        return e.super.toDp-u2uoSUM(f);
    }

    @Override  // g0.e
    default float toDp-u2uoSUM(int v) {
        return e.super.toDp-u2uoSUM(v);
    }

    @Override  // g0.e
    default long toDpSize-k-rfVVM(long v) {
        return e.super.toDpSize-k-rfVVM(v);
    }

    @Override  // g0.e
    default float toPx--R2X_6o(long v) {
        return e.super.toPx--R2X_6o(v);
    }

    @Override  // g0.e
    default float toPx-0680j_4(float f) {
        return e.super.toPx-0680j_4(f);
    }

    @Override  // g0.e
    default O.l toRect(o o0) {
        return e.super.toRect(o0);
    }

    @Override  // g0.e
    default long toSize-XkaWNTQ(long v) {
        return e.super.toSize-XkaWNTQ(v);
    }

    @Override  // g0.e
    default long toSp-0xMU5do(float f) {
        return super.toSp-0xMU5do(f);
    }

    @Override  // g0.e
    default long toSp-kPz2Gy4(float f) {
        return e.super.toSp-kPz2Gy4(f);
    }

    @Override  // g0.e
    default long toSp-kPz2Gy4(int v) {
        return e.super.toSp-kPz2Gy4(v);
    }
}

