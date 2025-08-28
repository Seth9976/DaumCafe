package androidx.compose.ui.node;

import O.l;
import androidx.compose.ui.layout.N;
import androidx.compose.ui.layout.R0;
import androidx.compose.ui.layout.S0;
import androidx.compose.ui.layout.e1;
import g0.o;

public final class i0 implements S0 {
    public final j0 b;

    public i0(j0 j00) {
        super();
        this.b = j00;
    }

    @Override  // androidx.compose.ui.layout.S0
    public N getCoordinates() {
        this.b.getLayoutNode().getLayoutDelegate$ui_release().onCoordinatesUsed();
        return this.b.getCoordinates();
    }

    @Override  // androidx.compose.ui.layout.S0
    public float getDensity() {
        return this.b.getDensity();
    }

    @Override  // androidx.compose.ui.layout.S0
    public float getFontScale() {
        return this.b.getFontScale();
    }

    @Override  // androidx.compose.ui.layout.S0
    public void provides(R0 r00, float f) {
        this.b.provideRulerValue(r00, f);
    }

    @Override  // androidx.compose.ui.layout.S0
    public void providesRelative(e1 e10, float f) {
        this.b.provideRelativeRulerValue(e10, f);
    }

    @Override  // androidx.compose.ui.layout.S0
    public int roundToPx--R2X_6o(long v) {
        return super.roundToPx--R2X_6o(v);
    }

    @Override  // androidx.compose.ui.layout.S0
    public int roundToPx-0680j_4(float f) {
        return super.roundToPx-0680j_4(f);
    }

    @Override  // androidx.compose.ui.layout.S0
    public float toDp-GaN1DYA(long v) {
        return super.toDp-GaN1DYA(v);
    }

    @Override  // androidx.compose.ui.layout.S0
    public float toDp-u2uoSUM(float f) {
        return super.toDp-u2uoSUM(f);
    }

    @Override  // androidx.compose.ui.layout.S0
    public float toDp-u2uoSUM(int v) {
        return super.toDp-u2uoSUM(v);
    }

    @Override  // androidx.compose.ui.layout.S0
    public long toDpSize-k-rfVVM(long v) {
        return super.toDpSize-k-rfVVM(v);
    }

    @Override  // androidx.compose.ui.layout.S0
    public float toPx--R2X_6o(long v) {
        return super.toPx--R2X_6o(v);
    }

    @Override  // androidx.compose.ui.layout.S0
    public float toPx-0680j_4(float f) {
        return super.toPx-0680j_4(f);
    }

    @Override  // androidx.compose.ui.layout.S0
    public l toRect(o o0) {
        return super.toRect(o0);
    }

    @Override  // androidx.compose.ui.layout.S0
    public long toSize-XkaWNTQ(long v) {
        return super.toSize-XkaWNTQ(v);
    }

    @Override  // androidx.compose.ui.layout.S0
    public long toSp-0xMU5do(float f) {
        return super.toSp-0xMU5do(f);
    }

    @Override  // androidx.compose.ui.layout.S0
    public long toSp-kPz2Gy4(float f) {
        return super.toSp-kPz2Gy4(f);
    }

    @Override  // androidx.compose.ui.layout.S0
    public long toSp-kPz2Gy4(int v) {
        return super.toSp-kPz2Gy4(v);
    }
}

