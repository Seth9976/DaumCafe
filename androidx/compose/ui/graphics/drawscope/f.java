package androidx.compose.ui.graphics.drawscope;

import U7.l;
import androidx.compose.ui.graphics.A0;
import androidx.compose.ui.graphics.P;
import androidx.compose.ui.graphics.U0;
import androidx.compose.ui.graphics.W0;
import androidx.compose.ui.graphics.d0;
import androidx.compose.ui.graphics.layer.GraphicsLayer;
import androidx.compose.ui.unit.LayoutDirection;
import g0.o;
import java.util.List;

public interface f extends DrawScope {
    static void access$drawImage-AZ2fEMs$jd(f f0, A0 a00, long v, long v1, long v2, long v3, float f1, j j0, d0 d00, int v4, int v5) {
        f0.super.drawImage-AZ2fEMs(a00, v, v1, v2, v3, f1, j0, d00, v4, v5);
    }

    static long access$getCenter-F1C5BW0$jd(f f0) {
        return f0.super.getCenter-F1C5BW0();
    }

    static long access$getSize-NH-jbRc$jd(f f0) {
        return f0.super.getSize-NH-jbRc();
    }

    static void access$record-JVtK1S4$jd(f f0, GraphicsLayer graphicsLayer0, long v, l l0) {
        f0.super.record-JVtK1S4(graphicsLayer0, v, l0);
    }

    static int access$roundToPx--R2X_6o$jd(f f0, long v) {
        return f0.super.roundToPx--R2X_6o(v);
    }

    static int access$roundToPx-0680j_4$jd(f f0, float f1) {
        return f0.super.roundToPx-0680j_4(f1);
    }

    static float access$toDp-GaN1DYA$jd(f f0, long v) {
        return f0.super.toDp-GaN1DYA(v);
    }

    static float access$toDp-u2uoSUM$jd(f f0, float f1) {
        return f0.super.toDp-u2uoSUM(f1);
    }

    static float access$toDp-u2uoSUM$jd(f f0, int v) {
        return f0.super.toDp-u2uoSUM(v);
    }

    static long access$toDpSize-k-rfVVM$jd(f f0, long v) {
        return f0.super.toDpSize-k-rfVVM(v);
    }

    static float access$toPx--R2X_6o$jd(f f0, long v) {
        return f0.super.toPx--R2X_6o(v);
    }

    static float access$toPx-0680j_4$jd(f f0, float f1) {
        return f0.super.toPx-0680j_4(f1);
    }

    static O.l access$toRect$jd(f f0, o o0) {
        return f0.super.toRect(o0);
    }

    static long access$toSize-XkaWNTQ$jd(f f0, long v) {
        return f0.super.toSize-XkaWNTQ(v);
    }

    static long access$toSp-0xMU5do$jd(f f0, float f1) {
        return f0.super.toSp-0xMU5do(f1);
    }

    static long access$toSp-kPz2Gy4$jd(f f0, float f1) {
        return f0.super.toSp-kPz2Gy4(f1);
    }

    static long access$toSp-kPz2Gy4$jd(f f0, int v) {
        return f0.super.toSp-kPz2Gy4(v);
    }

    @Override  // androidx.compose.ui.graphics.drawscope.DrawScope
    void drawArc-illE91I(P arg1, float arg2, float arg3, boolean arg4, long arg5, long arg6, float arg7, j arg8, d0 arg9, int arg10);

    @Override  // androidx.compose.ui.graphics.drawscope.DrawScope
    void drawArc-yD3GUKo(long arg1, float arg2, float arg3, boolean arg4, long arg5, long arg6, float arg7, j arg8, d0 arg9, int arg10);

    @Override  // androidx.compose.ui.graphics.drawscope.DrawScope
    void drawCircle-V9BoPsw(P arg1, float arg2, long arg3, float arg4, j arg5, d0 arg6, int arg7);

    @Override  // androidx.compose.ui.graphics.drawscope.DrawScope
    void drawCircle-VaOC9Bg(long arg1, float arg2, long arg3, float arg4, j arg5, d0 arg6, int arg7);

    void drawContent();

    @Override  // androidx.compose.ui.graphics.drawscope.DrawScope
    @kotlin.f
    void drawImage-9jGpkUE(A0 arg1, long arg2, long arg3, long arg4, long arg5, float arg6, j arg7, d0 arg8, int arg9);

    @Override  // androidx.compose.ui.graphics.drawscope.DrawScope
    default void drawImage-AZ2fEMs(A0 a00, long v, long v1, long v2, long v3, float f, j j0, d0 d00, int v4, int v5) {
        DrawScope.super.drawImage-AZ2fEMs(a00, v, v1, v2, v3, f, j0, d00, v4, v5);
    }

    @Override  // androidx.compose.ui.graphics.drawscope.DrawScope
    void drawImage-gbVJVH8(A0 arg1, long arg2, float arg3, j arg4, d0 arg5, int arg6);

    @Override  // androidx.compose.ui.graphics.drawscope.DrawScope
    void drawLine-1RTmtNc(P arg1, long arg2, long arg3, float arg4, int arg5, W0 arg6, float arg7, d0 arg8, int arg9);

    @Override  // androidx.compose.ui.graphics.drawscope.DrawScope
    void drawLine-NGM6Ib0(long arg1, long arg2, long arg3, float arg4, int arg5, W0 arg6, float arg7, d0 arg8, int arg9);

    @Override  // androidx.compose.ui.graphics.drawscope.DrawScope
    void drawOval-AsUm42w(P arg1, long arg2, long arg3, float arg4, j arg5, d0 arg6, int arg7);

    @Override  // androidx.compose.ui.graphics.drawscope.DrawScope
    void drawOval-n-J9OG0(long arg1, long arg2, long arg3, float arg4, j arg5, d0 arg6, int arg7);

    @Override  // androidx.compose.ui.graphics.drawscope.DrawScope
    void drawPath-GBMwjPU(U0 arg1, P arg2, float arg3, j arg4, d0 arg5, int arg6);

    @Override  // androidx.compose.ui.graphics.drawscope.DrawScope
    void drawPath-LG529CI(U0 arg1, long arg2, float arg3, j arg4, d0 arg5, int arg6);

    @Override  // androidx.compose.ui.graphics.drawscope.DrawScope
    void drawPoints-F8ZwMP8(List arg1, int arg2, long arg3, float arg4, int arg5, W0 arg6, float arg7, d0 arg8, int arg9);

    @Override  // androidx.compose.ui.graphics.drawscope.DrawScope
    void drawPoints-Gsft0Ws(List arg1, int arg2, P arg3, float arg4, int arg5, W0 arg6, float arg7, d0 arg8, int arg9);

    @Override  // androidx.compose.ui.graphics.drawscope.DrawScope
    void drawRect-AsUm42w(P arg1, long arg2, long arg3, float arg4, j arg5, d0 arg6, int arg7);

    @Override  // androidx.compose.ui.graphics.drawscope.DrawScope
    void drawRect-n-J9OG0(long arg1, long arg2, long arg3, float arg4, j arg5, d0 arg6, int arg7);

    @Override  // androidx.compose.ui.graphics.drawscope.DrawScope
    void drawRoundRect-ZuiqVtQ(P arg1, long arg2, long arg3, long arg4, float arg5, j arg6, d0 arg7, int arg8);

    @Override  // androidx.compose.ui.graphics.drawscope.DrawScope
    void drawRoundRect-u-Aw5IA(long arg1, long arg2, long arg3, long arg4, j arg5, float arg6, d0 arg7, int arg8);

    @Override  // androidx.compose.ui.graphics.drawscope.DrawScope
    default long getCenter-F1C5BW0() {
        return DrawScope.super.getCenter-F1C5BW0();
    }

    @Override  // androidx.compose.ui.graphics.drawscope.DrawScope
    float getDensity();

    @Override  // androidx.compose.ui.graphics.drawscope.DrawScope
    g getDrawContext();

    @Override  // androidx.compose.ui.graphics.drawscope.DrawScope
    float getFontScale();

    @Override  // androidx.compose.ui.graphics.drawscope.DrawScope
    LayoutDirection getLayoutDirection();

    @Override  // androidx.compose.ui.graphics.drawscope.DrawScope
    default long getSize-NH-jbRc() {
        return DrawScope.super.getSize-NH-jbRc();
    }

    @Override  // androidx.compose.ui.graphics.drawscope.DrawScope
    default void record-JVtK1S4(GraphicsLayer graphicsLayer0, long v, l l0) {
        DrawScope.super.record-JVtK1S4(graphicsLayer0, v, l0);
    }

    @Override  // androidx.compose.ui.graphics.drawscope.DrawScope
    default int roundToPx--R2X_6o(long v) {
        return super.roundToPx--R2X_6o(v);
    }

    @Override  // androidx.compose.ui.graphics.drawscope.DrawScope
    default int roundToPx-0680j_4(float f) {
        return super.roundToPx-0680j_4(f);
    }

    @Override  // androidx.compose.ui.graphics.drawscope.DrawScope
    default float toDp-GaN1DYA(long v) {
        return super.toDp-GaN1DYA(v);
    }

    @Override  // androidx.compose.ui.graphics.drawscope.DrawScope
    default float toDp-u2uoSUM(float f) {
        return super.toDp-u2uoSUM(f);
    }

    @Override  // androidx.compose.ui.graphics.drawscope.DrawScope
    default float toDp-u2uoSUM(int v) {
        return super.toDp-u2uoSUM(v);
    }

    @Override  // androidx.compose.ui.graphics.drawscope.DrawScope
    default long toDpSize-k-rfVVM(long v) {
        return super.toDpSize-k-rfVVM(v);
    }

    @Override  // androidx.compose.ui.graphics.drawscope.DrawScope
    default float toPx--R2X_6o(long v) {
        return super.toPx--R2X_6o(v);
    }

    @Override  // androidx.compose.ui.graphics.drawscope.DrawScope
    default float toPx-0680j_4(float f) {
        return super.toPx-0680j_4(f);
    }

    @Override  // androidx.compose.ui.graphics.drawscope.DrawScope
    default O.l toRect(o o0) {
        return super.toRect(o0);
    }

    @Override  // androidx.compose.ui.graphics.drawscope.DrawScope
    default long toSize-XkaWNTQ(long v) {
        return super.toSize-XkaWNTQ(v);
    }

    @Override  // androidx.compose.ui.graphics.drawscope.DrawScope
    default long toSp-0xMU5do(float f) {
        return super.toSp-0xMU5do(f);
    }

    @Override  // androidx.compose.ui.graphics.drawscope.DrawScope
    default long toSp-kPz2Gy4(float f) {
        return super.toSp-kPz2Gy4(f);
    }

    @Override  // androidx.compose.ui.graphics.drawscope.DrawScope
    default long toSp-kPz2Gy4(int v) {
        return super.toSp-kPz2Gy4(v);
    }
}

