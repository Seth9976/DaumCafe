package androidx.compose.ui.layout;

import W.a;
import Z7.B;
import androidx.compose.ui.unit.LayoutDirection;
import g0.o;
import java.util.Map;

public final class f implements d, l {
    public static final int $stable;
    public final LayoutDirection b;
    public final d c;

    public f(d d0, LayoutDirection layoutDirection0) {
        super();
        this.b = layoutDirection0;
        this.c = d0;
    }

    @Override  // androidx.compose.ui.layout.l, androidx.compose.ui.layout.d
    public float getDensity() {
        return this.c.getDensity();
    }

    @Override  // androidx.compose.ui.layout.l, androidx.compose.ui.layout.d
    public float getFontScale() {
        return this.c.getFontScale();
    }

    @Override  // androidx.compose.ui.layout.l, androidx.compose.ui.layout.d
    public LayoutDirection getLayoutDirection() {
        return this.b;
    }

    @Override  // androidx.compose.ui.layout.l, androidx.compose.ui.layout.d
    public long getLookaheadConstraints-msEJaDk() {
        return this.c.getLookaheadConstraints-msEJaDk();
    }

    @Override  // androidx.compose.ui.layout.l, androidx.compose.ui.layout.d
    public long getLookaheadSize-YbymL2g() {
        return this.c.getLookaheadSize-YbymL2g();
    }

    @Override  // androidx.compose.ui.layout.l, androidx.compose.ui.layout.d
    public boolean isLookingAhead() {
        return this.c.isLookingAhead();
    }

    @Override  // androidx.compose.ui.layout.l
    public o0 layout(int v, int v1, Map map0, U7.l l0) {
        return super.layout(v, v1, map0, l0);
    }

    @Override  // androidx.compose.ui.layout.l
    public o0 layout(int v, int v1, Map map0, U7.l l0, U7.l l1) {
        int v2 = B.coerceAtLeast(v, 0);
        int v3 = B.coerceAtLeast(v1, 0);
        if((v2 & 0xFF000000) != 0 || (0xFF000000 & v3) != 0) {
            a.throwIllegalStateException(("Size(" + v2 + " x " + v3 + ") is out of range. Each dimension must be between 0 and 16777215."));
        }
        return new e(v2, v3, map0, l0);
    }

    @Override  // androidx.compose.ui.layout.l, androidx.compose.ui.layout.d
    public int roundToPx--R2X_6o(long v) {
        return this.c.roundToPx--R2X_6o(v);
    }

    @Override  // androidx.compose.ui.layout.l, androidx.compose.ui.layout.d
    public int roundToPx-0680j_4(float f) {
        return this.c.roundToPx-0680j_4(f);
    }

    @Override  // androidx.compose.ui.layout.l, androidx.compose.ui.layout.d
    public float toDp-GaN1DYA(long v) {
        return this.c.toDp-GaN1DYA(v);
    }

    @Override  // androidx.compose.ui.layout.l, androidx.compose.ui.layout.d
    public float toDp-u2uoSUM(float f) {
        return this.c.toDp-u2uoSUM(f);
    }

    @Override  // androidx.compose.ui.layout.l, androidx.compose.ui.layout.d
    public float toDp-u2uoSUM(int v) {
        return this.c.toDp-u2uoSUM(v);
    }

    @Override  // androidx.compose.ui.layout.l, androidx.compose.ui.layout.d
    public long toDpSize-k-rfVVM(long v) {
        return this.c.toDpSize-k-rfVVM(v);
    }

    @Override  // androidx.compose.ui.layout.l, androidx.compose.ui.layout.d
    public float toPx--R2X_6o(long v) {
        return this.c.toPx--R2X_6o(v);
    }

    @Override  // androidx.compose.ui.layout.l, androidx.compose.ui.layout.d
    public float toPx-0680j_4(float f) {
        return this.c.toPx-0680j_4(f);
    }

    @Override  // androidx.compose.ui.layout.l, androidx.compose.ui.layout.d
    public O.l toRect(o o0) {
        return this.c.toRect(o0);
    }

    @Override  // androidx.compose.ui.layout.l, androidx.compose.ui.layout.d
    public long toSize-XkaWNTQ(long v) {
        return this.c.toSize-XkaWNTQ(v);
    }

    @Override  // androidx.compose.ui.layout.l, androidx.compose.ui.layout.d
    public long toSp-0xMU5do(float f) {
        return this.c.toSp-0xMU5do(f);
    }

    @Override  // androidx.compose.ui.layout.l, androidx.compose.ui.layout.d
    public long toSp-kPz2Gy4(float f) {
        return this.c.toSp-kPz2Gy4(f);
    }

    @Override  // androidx.compose.ui.layout.l, androidx.compose.ui.layout.d
    public long toSp-kPz2Gy4(int v) {
        return this.c.toSp-kPz2Gy4(v);
    }
}

