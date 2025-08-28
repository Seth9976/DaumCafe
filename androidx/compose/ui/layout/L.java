package androidx.compose.ui.layout;

import androidx.compose.ui.unit.LayoutDirection;
import g0.o;
import java.util.Map;

public interface l extends d, q0 {
    @Override  // androidx.compose.ui.layout.d, androidx.compose.ui.layout.q0
    float getDensity();

    @Override  // androidx.compose.ui.layout.d, androidx.compose.ui.layout.q0
    float getFontScale();

    @Override  // androidx.compose.ui.layout.d, androidx.compose.ui.layout.q0
    LayoutDirection getLayoutDirection();

    @Override  // androidx.compose.ui.layout.d
    long getLookaheadConstraints-msEJaDk();

    @Override  // androidx.compose.ui.layout.d
    long getLookaheadSize-YbymL2g();

    @Override  // androidx.compose.ui.layout.d, androidx.compose.ui.layout.q0
    default boolean isLookingAhead() {
        return super.isLookingAhead();
    }

    @Override  // androidx.compose.ui.layout.q0
    default o0 layout(int v, int v1, Map map0, U7.l l0) {
        return q0.super.layout(v, v1, map0, l0);
    }

    @Override  // androidx.compose.ui.layout.q0
    default o0 layout(int v, int v1, Map map0, U7.l l0, U7.l l1) {
        return q0.super.layout(v, v1, map0, l0, l1);
    }

    @Override  // androidx.compose.ui.layout.d, androidx.compose.ui.layout.q0
    default int roundToPx--R2X_6o(long v) {
        return super.roundToPx--R2X_6o(v);
    }

    @Override  // androidx.compose.ui.layout.d, androidx.compose.ui.layout.q0
    default int roundToPx-0680j_4(float f) {
        return super.roundToPx-0680j_4(f);
    }

    @Override  // androidx.compose.ui.layout.d, androidx.compose.ui.layout.q0
    default float toDp-GaN1DYA(long v) {
        return super.toDp-GaN1DYA(v);
    }

    @Override  // androidx.compose.ui.layout.d, androidx.compose.ui.layout.q0
    default float toDp-u2uoSUM(float f) {
        return super.toDp-u2uoSUM(f);
    }

    @Override  // androidx.compose.ui.layout.d, androidx.compose.ui.layout.q0
    default float toDp-u2uoSUM(int v) {
        return super.toDp-u2uoSUM(v);
    }

    @Override  // androidx.compose.ui.layout.d, androidx.compose.ui.layout.q0
    default long toDpSize-k-rfVVM(long v) {
        return super.toDpSize-k-rfVVM(v);
    }

    @Override  // androidx.compose.ui.layout.d, androidx.compose.ui.layout.q0
    default float toPx--R2X_6o(long v) {
        return super.toPx--R2X_6o(v);
    }

    @Override  // androidx.compose.ui.layout.d, androidx.compose.ui.layout.q0
    default float toPx-0680j_4(float f) {
        return super.toPx-0680j_4(f);
    }

    @Override  // androidx.compose.ui.layout.d, androidx.compose.ui.layout.q0
    default O.l toRect(o o0) {
        return super.toRect(o0);
    }

    @Override  // androidx.compose.ui.layout.d, androidx.compose.ui.layout.q0
    default long toSize-XkaWNTQ(long v) {
        return super.toSize-XkaWNTQ(v);
    }

    @Override  // androidx.compose.ui.layout.d, androidx.compose.ui.layout.q0
    default long toSp-0xMU5do(float f) {
        return super.toSp-0xMU5do(f);
    }

    @Override  // androidx.compose.ui.layout.d, androidx.compose.ui.layout.q0
    default long toSp-kPz2Gy4(float f) {
        return super.toSp-kPz2Gy4(f);
    }

    @Override  // androidx.compose.ui.layout.d, androidx.compose.ui.layout.q0
    default long toSp-kPz2Gy4(int v) {
        return super.toSp-kPz2Gy4(v);
    }
}

