package androidx.compose.ui.layout;

import O.l;
import androidx.compose.ui.unit.LayoutDirection;
import g0.o;

public interface d extends K {
    @Override  // androidx.compose.ui.layout.K
    float getDensity();

    @Override  // androidx.compose.ui.layout.K
    float getFontScale();

    @Override  // androidx.compose.ui.layout.K
    LayoutDirection getLayoutDirection();

    long getLookaheadConstraints-msEJaDk();

    long getLookaheadSize-YbymL2g();

    @Override  // androidx.compose.ui.layout.K
    default boolean isLookingAhead() {
        return K.super.isLookingAhead();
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
    default l toRect(o o0) {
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

