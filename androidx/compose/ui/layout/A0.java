package androidx.compose.ui.layout;

import U7.l;
import U7.p;
import W.a;
import androidx.compose.ui.node.LayoutNode.LayoutState;
import androidx.compose.ui.unit.LayoutDirection;
import g0.o;
import java.util.List;
import java.util.Map;

public final class a0 implements Z0 {
    public LayoutDirection b;
    public float c;
    public float d;
    public final g0 e;

    public a0(g0 g00) {
        this.e = g00;
        super();
        this.b = LayoutDirection.Rtl;
    }

    @Override  // androidx.compose.ui.layout.Z0
    public float getDensity() {
        return this.c;
    }

    @Override  // androidx.compose.ui.layout.Z0
    public float getFontScale() {
        return this.d;
    }

    @Override  // androidx.compose.ui.layout.Z0
    public LayoutDirection getLayoutDirection() {
        return this.b;
    }

    @Override  // androidx.compose.ui.layout.Z0
    public boolean isLookingAhead() {
        return g0.access$getRoot$p(this.e).getLayoutState$ui_release() == LayoutNode.LayoutState.LookaheadLayingOut || g0.access$getRoot$p(this.e).getLayoutState$ui_release() == LayoutNode.LayoutState.LookaheadMeasuring;
    }

    @Override  // androidx.compose.ui.layout.Z0
    public o0 layout(int v, int v1, Map map0, l l0) {
        return super.layout(v, v1, map0, l0);
    }

    @Override  // androidx.compose.ui.layout.Z0
    public o0 layout(int v, int v1, Map map0, l l0, l l1) {
        if((v & 0xFF000000) != 0 || (0xFF000000 & v1) != 0) {
            a.throwIllegalStateException(("Size(" + v + " x " + v1 + ") is out of range. Each dimension must be between 0 and 16777215."));
        }
        return new Z(v, v1, map0, l0, this, this.e, l1);
    }

    @Override  // androidx.compose.ui.layout.Z0
    public int roundToPx--R2X_6o(long v) {
        return super.roundToPx--R2X_6o(v);
    }

    @Override  // androidx.compose.ui.layout.Z0
    public int roundToPx-0680j_4(float f) {
        return super.roundToPx-0680j_4(f);
    }

    public void setDensity(float f) {
        this.c = f;
    }

    public void setFontScale(float f) {
        this.d = f;
    }

    public void setLayoutDirection(LayoutDirection layoutDirection0) {
        this.b = layoutDirection0;
    }

    @Override  // androidx.compose.ui.layout.Z0
    public List subcompose(Object object0, p p0) {
        return this.e.subcompose(object0, p0);
    }

    @Override  // androidx.compose.ui.layout.Z0
    public float toDp-GaN1DYA(long v) {
        return super.toDp-GaN1DYA(v);
    }

    @Override  // androidx.compose.ui.layout.Z0
    public float toDp-u2uoSUM(float f) {
        return super.toDp-u2uoSUM(f);
    }

    @Override  // androidx.compose.ui.layout.Z0
    public float toDp-u2uoSUM(int v) {
        return super.toDp-u2uoSUM(v);
    }

    @Override  // androidx.compose.ui.layout.Z0
    public long toDpSize-k-rfVVM(long v) {
        return super.toDpSize-k-rfVVM(v);
    }

    @Override  // androidx.compose.ui.layout.Z0
    public float toPx--R2X_6o(long v) {
        return super.toPx--R2X_6o(v);
    }

    @Override  // androidx.compose.ui.layout.Z0
    public float toPx-0680j_4(float f) {
        return super.toPx-0680j_4(f);
    }

    @Override  // androidx.compose.ui.layout.Z0
    public O.l toRect(o o0) {
        return super.toRect(o0);
    }

    @Override  // androidx.compose.ui.layout.Z0
    public long toSize-XkaWNTQ(long v) {
        return super.toSize-XkaWNTQ(v);
    }

    @Override  // androidx.compose.ui.layout.Z0
    public long toSp-0xMU5do(float f) {
        return super.toSp-0xMU5do(f);
    }

    @Override  // androidx.compose.ui.layout.Z0
    public long toSp-kPz2Gy4(float f) {
        return super.toSp-kPz2Gy4(f);
    }

    @Override  // androidx.compose.ui.layout.Z0
    public long toSp-kPz2Gy4(int v) {
        return super.toSp-kPz2Gy4(v);
    }
}

