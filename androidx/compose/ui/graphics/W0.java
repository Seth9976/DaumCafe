package androidx.compose.ui.graphics;

import U7.l;
import androidx.compose.ui.platform.InspectableValueKt;
import androidx.compose.ui.w;
import kotlin.f;

public abstract class w0 {
    public static final w graphicsLayer(w w0, l l0) {
        return w0.then(new BlockGraphicsLayerElement(l0));
    }

    @f
    public static final w graphicsLayer-2Xn7asI(w w0, float f, float f1, float f2, float f3, float f4, float f5, float f6, float f7, float f8, float f9, long v, w1 w10, boolean z, n1 n10) {
        return w0.graphicsLayer-Ap8cVGQ(w0, f, f1, f2, f3, f4, f5, f6, f7, f8, f9, v, w10, z, n10, y0.getDefaultShadowColor(), y0.getDefaultShadowColor(), n0.Companion.getAuto--NrFUSI());
    }

    public static w graphicsLayer-2Xn7asI$default(w w0, float f, float f1, float f2, float f3, float f4, float f5, float f6, float f7, float f8, float f9, long v, w1 w10, boolean z, n1 n10, int v1, Object object0) {
        float f10 = 1.0f;
        float f11 = (v1 & 1) == 0 ? f : 1.0f;
        float f12 = (v1 & 2) == 0 ? f1 : 1.0f;
        if((v1 & 4) == 0) {
            f10 = f2;
        }
        float f13 = 0.0f;
        float f14 = (v1 & 8) == 0 ? f3 : 0.0f;
        float f15 = (v1 & 16) == 0 ? f4 : 0.0f;
        float f16 = (v1 & 0x20) == 0 ? f5 : 0.0f;
        float f17 = (v1 & 0x40) == 0 ? f6 : 0.0f;
        float f18 = (v1 & 0x80) == 0 ? f7 : 0.0f;
        if((v1 & 0x100) == 0) {
            f13 = f8;
        }
        float f19 = (v1 & 0x200) == 0 ? f9 : 8.0f;
        long v2 = (v1 & 0x400) == 0 ? v : J1.Companion.getCenter-SzJe1aQ();
        w1 w11 = (v1 & 0x800) == 0 ? w10 : m1.getRectangleShape();
        boolean z1 = (v1 & 0x1000) == 0 ? z : false;
        return (v1 & 0x2000) == 0 ? w0.graphicsLayer-2Xn7asI(w0, f11, f12, f10, f14, f15, f16, f17, f18, f13, f19, v2, w11, z1, n10) : w0.graphicsLayer-2Xn7asI(w0, f11, f12, f10, f14, f15, f16, f17, f18, f13, f19, v2, w11, z1, null);
    }

    public static final w graphicsLayer-Ap8cVGQ(w w0, float f, float f1, float f2, float f3, float f4, float f5, float f6, float f7, float f8, float f9, long v, w1 w10, boolean z, n1 n10, long v1, long v2, int v3) {
        return w0.then(new GraphicsLayerElement(f, f1, f2, f3, f4, f5, f6, f7, f8, f9, v, w10, z, n10, v1, v2, v3, null));
    }

    public static w graphicsLayer-Ap8cVGQ$default(w w0, float f, float f1, float f2, float f3, float f4, float f5, float f6, float f7, float f8, float f9, long v, w1 w10, boolean z, n1 n10, long v1, long v2, int v3, int v4, Object object0) {
        float f10 = 1.0f;
        float f11 = (v4 & 1) == 0 ? f : 1.0f;
        float f12 = (v4 & 2) == 0 ? f1 : 1.0f;
        if((v4 & 4) == 0) {
            f10 = f2;
        }
        float f13 = 0.0f;
        float f14 = (v4 & 8) == 0 ? f3 : 0.0f;
        float f15 = (v4 & 16) == 0 ? f4 : 0.0f;
        float f16 = (v4 & 0x20) == 0 ? f5 : 0.0f;
        float f17 = (v4 & 0x40) == 0 ? f6 : 0.0f;
        float f18 = (v4 & 0x80) == 0 ? f7 : 0.0f;
        if((v4 & 0x100) == 0) {
            f13 = f8;
        }
        float f19 = (v4 & 0x200) == 0 ? f9 : 8.0f;
        long v5 = (v4 & 0x400) == 0 ? v : J1.Companion.getCenter-SzJe1aQ();
        w1 w11 = (v4 & 0x800) == 0 ? w10 : m1.getRectangleShape();
        boolean z1 = (v4 & 0x1000) == 0 ? z : false;
        n1 n11 = (v4 & 0x2000) == 0 ? n10 : null;
        long v6 = (v4 & 0x4000) == 0 ? v1 : y0.getDefaultShadowColor();
        long v7 = (v4 & 0x8000) == 0 ? v2 : y0.getDefaultShadowColor();
        return (v4 & 0x10000) == 0 ? w0.graphicsLayer-Ap8cVGQ(w0, f11, f12, f10, f14, f15, f16, f17, f18, f13, f19, v5, w11, z1, n11, v6, v7, v3) : w0.graphicsLayer-Ap8cVGQ(w0, f11, f12, f10, f14, f15, f16, f17, f18, f13, f19, v5, w11, z1, n11, v6, v7, n0.Companion.getAuto--NrFUSI());
    }

    @f
    public static final w graphicsLayer-pANQ8Wg(w w0, float f, float f1, float f2, float f3, float f4, float f5, float f6, float f7, float f8, float f9, long v, w1 w10, boolean z, n1 n10, long v1, long v2) {
        return w0.graphicsLayer-Ap8cVGQ(w0, f, f1, f2, f3, f4, f5, f6, f7, f8, f9, v, w10, z, n10, v1, v2, n0.Companion.getAuto--NrFUSI());
    }

    public static w graphicsLayer-pANQ8Wg$default(w w0, float f, float f1, float f2, float f3, float f4, float f5, float f6, float f7, float f8, float f9, long v, w1 w10, boolean z, n1 n10, long v1, long v2, int v3, Object object0) {
        float f10 = 1.0f;
        float f11 = (v3 & 1) == 0 ? f : 1.0f;
        float f12 = (v3 & 2) == 0 ? f1 : 1.0f;
        if((v3 & 4) == 0) {
            f10 = f2;
        }
        float f13 = 0.0f;
        float f14 = (v3 & 8) == 0 ? f3 : 0.0f;
        float f15 = (v3 & 16) == 0 ? f4 : 0.0f;
        float f16 = (v3 & 0x20) == 0 ? f5 : 0.0f;
        float f17 = (v3 & 0x40) == 0 ? f6 : 0.0f;
        float f18 = (v3 & 0x80) == 0 ? f7 : 0.0f;
        if((v3 & 0x100) == 0) {
            f13 = f8;
        }
        float f19 = (v3 & 0x200) == 0 ? f9 : 8.0f;
        long v4 = (v3 & 0x400) == 0 ? v : J1.Companion.getCenter-SzJe1aQ();
        w1 w11 = (v3 & 0x800) == 0 ? w10 : m1.getRectangleShape();
        boolean z1 = (v3 & 0x1000) == 0 ? z : false;
        n1 n11 = (v3 & 0x2000) == 0 ? n10 : null;
        long v5 = (v3 & 0x4000) == 0 ? v1 : y0.getDefaultShadowColor();
        return (v3 & 0x8000) == 0 ? w0.graphicsLayer-pANQ8Wg(w0, f11, f12, f10, f14, f15, f16, f17, f18, f13, f19, v4, w11, z1, n11, v5, v2) : w0.graphicsLayer-pANQ8Wg(w0, f11, f12, f10, f14, f15, f16, f17, f18, f13, f19, v4, w11, z1, n11, v5, y0.getDefaultShadowColor());
    }

    @f
    public static final w graphicsLayer-sKFY_QE(w w0, float f, float f1, float f2, float f3, float f4, float f5, float f6, float f7, float f8, float f9, long v, w1 w10, boolean z) {
        return w0.graphicsLayer-Ap8cVGQ$default(w0, f, f1, f2, f3, f4, f5, f6, f7, f8, f9, v, w10, z, null, 0L, 0L, 0, 0x1C000, null);
    }

    public static w graphicsLayer-sKFY_QE$default(w w0, float f, float f1, float f2, float f3, float f4, float f5, float f6, float f7, float f8, float f9, long v, w1 w10, boolean z, int v1, Object object0) {
        float f10 = 1.0f;
        float f11 = (v1 & 1) == 0 ? f : 1.0f;
        float f12 = (v1 & 2) == 0 ? f1 : 1.0f;
        if((v1 & 4) == 0) {
            f10 = f2;
        }
        float f13 = 0.0f;
        float f14 = (v1 & 8) == 0 ? f3 : 0.0f;
        float f15 = (v1 & 16) == 0 ? f4 : 0.0f;
        float f16 = (v1 & 0x20) == 0 ? f5 : 0.0f;
        float f17 = (v1 & 0x40) == 0 ? f6 : 0.0f;
        float f18 = (v1 & 0x80) == 0 ? f7 : 0.0f;
        if((v1 & 0x100) == 0) {
            f13 = f8;
        }
        float f19 = (v1 & 0x200) == 0 ? f9 : 8.0f;
        long v2 = (v1 & 0x400) == 0 ? v : J1.Companion.getCenter-SzJe1aQ();
        w1 w11 = (v1 & 0x800) == 0 ? w10 : m1.getRectangleShape();
        return (v1 & 0x1000) == 0 ? w0.graphicsLayer-sKFY_QE(w0, f11, f12, f10, f14, f15, f16, f17, f18, f13, f19, v2, w11, z) : w0.graphicsLayer-sKFY_QE(w0, f11, f12, f10, f14, f15, f16, f17, f18, f13, f19, v2, w11, false);
    }

    // 去混淆评级： 低(20)
    public static final w toolingGraphicsLayer(w w0) {
        return InspectableValueKt.isDebugInspectorInfoEnabled() ? w0.then(w0.graphicsLayer-Ap8cVGQ$default(w.Companion, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0L, null, false, null, 0L, 0L, 0, 0x1FFFF, null)) : w0;
    }
}

