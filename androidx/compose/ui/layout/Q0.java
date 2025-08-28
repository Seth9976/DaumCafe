package androidx.compose.ui.layout;

import U7.l;
import W.a;
import androidx.compose.ui.unit.LayoutDirection;
import g0.o;
import java.util.Map;
import kotlin.collections.G0;

public interface q0 extends K {
    static boolean access$isLookingAhead$jd(q0 q00) {
        return q00.super.isLookingAhead();
    }

    static o0 access$layout$jd(q0 q00, int v, int v1, Map map0, l l0) {
        return q00.super.layout(v, v1, map0, l0);
    }

    static o0 access$layout$jd(q0 q00, int v, int v1, Map map0, l l0, l l1) {
        return q00.super.layout(v, v1, map0, l0, l1);
    }

    static int access$roundToPx--R2X_6o$jd(q0 q00, long v) {
        return q00.super.roundToPx--R2X_6o(v);
    }

    static int access$roundToPx-0680j_4$jd(q0 q00, float f) {
        return q00.super.roundToPx-0680j_4(f);
    }

    static float access$toDp-GaN1DYA$jd(q0 q00, long v) {
        return q00.super.toDp-GaN1DYA(v);
    }

    static float access$toDp-u2uoSUM$jd(q0 q00, float f) {
        return q00.super.toDp-u2uoSUM(f);
    }

    static float access$toDp-u2uoSUM$jd(q0 q00, int v) {
        return q00.super.toDp-u2uoSUM(v);
    }

    static long access$toDpSize-k-rfVVM$jd(q0 q00, long v) {
        return q00.super.toDpSize-k-rfVVM(v);
    }

    static float access$toPx--R2X_6o$jd(q0 q00, long v) {
        return q00.super.toPx--R2X_6o(v);
    }

    static float access$toPx-0680j_4$jd(q0 q00, float f) {
        return q00.super.toPx-0680j_4(f);
    }

    static O.l access$toRect$jd(q0 q00, o o0) {
        return q00.super.toRect(o0);
    }

    static long access$toSize-XkaWNTQ$jd(q0 q00, long v) {
        return q00.super.toSize-XkaWNTQ(v);
    }

    static long access$toSp-0xMU5do$jd(q0 q00, float f) {
        return q00.super.toSp-0xMU5do(f);
    }

    static long access$toSp-kPz2Gy4$jd(q0 q00, float f) {
        return q00.super.toSp-kPz2Gy4(f);
    }

    static long access$toSp-kPz2Gy4$jd(q0 q00, int v) {
        return q00.super.toSp-kPz2Gy4(v);
    }

    @Override  // androidx.compose.ui.layout.K
    float getDensity();

    @Override  // androidx.compose.ui.layout.K
    float getFontScale();

    @Override  // androidx.compose.ui.layout.K
    LayoutDirection getLayoutDirection();

    @Override  // androidx.compose.ui.layout.K
    default boolean isLookingAhead() {
        return K.super.isLookingAhead();
    }

    default o0 layout(int v, int v1, Map map0, l l0) {
        return this.layout(v, v1, map0, null, l0);
    }

    default o0 layout(int v, int v1, Map map0, l l0, l l1) {
        if((v & 0xFF000000) != 0 || (0xFF000000 & v1) != 0) {
            a.throwIllegalStateException(("Size(" + v + " x " + v1 + ") is out of range. Each dimension must be between 0 and 16777215."));
        }
        return new p0(this, v, v1, map0, l0, l1);
    }

    static o0 layout$default(q0 q00, int v, int v1, Map map0, l l0, int v2, Object object0) {
        if(object0 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: layout");
        }
        if((v2 & 4) != 0) {
            map0 = G0.emptyMap();
        }
        return q00.layout(v, v1, map0, l0);
    }

    static o0 layout$default(q0 q00, int v, int v1, Map map0, l l0, l l1, int v2, Object object0) {
        if(object0 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: layout");
        }
        if((v2 & 4) != 0) {
            map0 = G0.emptyMap();
        }
        if((v2 & 8) != 0) {
            l0 = null;
        }
        return q00.layout(v, v1, map0, l0, l1);
    }

    @Override  // androidx.compose.ui.layout.K
    default int roundToPx--R2X_6o(long v) {
        return super.roundToPx--R2X_6o(v);
    }

    @Override  // androidx.compose.ui.layout.K
    default int roundToPx-0680j_4(float f) {
        return super.roundToPx-0680j_4(f);
    }

    @Override  // androidx.compose.ui.layout.K
    default float toDp-GaN1DYA(long v) {
        return super.toDp-GaN1DYA(v);
    }

    @Override  // androidx.compose.ui.layout.K
    default float toDp-u2uoSUM(float f) {
        return super.toDp-u2uoSUM(f);
    }

    @Override  // androidx.compose.ui.layout.K
    default float toDp-u2uoSUM(int v) {
        return super.toDp-u2uoSUM(v);
    }

    @Override  // androidx.compose.ui.layout.K
    default long toDpSize-k-rfVVM(long v) {
        return super.toDpSize-k-rfVVM(v);
    }

    @Override  // androidx.compose.ui.layout.K
    default float toPx--R2X_6o(long v) {
        return super.toPx--R2X_6o(v);
    }

    @Override  // androidx.compose.ui.layout.K
    default float toPx-0680j_4(float f) {
        return super.toPx-0680j_4(f);
    }

    @Override  // androidx.compose.ui.layout.K
    default O.l toRect(o o0) {
        return super.toRect(o0);
    }

    @Override  // androidx.compose.ui.layout.K
    default long toSize-XkaWNTQ(long v) {
        return super.toSize-XkaWNTQ(v);
    }

    @Override  // androidx.compose.ui.layout.K
    default long toSp-0xMU5do(float f) {
        return super.toSp-0xMU5do(f);
    }

    @Override  // androidx.compose.ui.layout.K
    default long toSp-kPz2Gy4(float f) {
        return super.toSp-kPz2Gy4(f);
    }

    @Override  // androidx.compose.ui.layout.K
    default long toSp-kPz2Gy4(int v) {
        return super.toSp-kPz2Gy4(v);
    }
}

