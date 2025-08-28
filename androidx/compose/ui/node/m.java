package androidx.compose.ui.node;

import U7.l;
import androidx.compose.ui.layout.N0;
import androidx.compose.ui.layout.b;
import androidx.compose.ui.layout.o0;
import g0.c;
import g0.o;
import java.util.Map;
import kotlin.jvm.internal.A;

public final class M extends k0 {
    public final O u;

    public M(O o0) {
        this.u = o0;
        super(o0);
    }

    @Override  // androidx.compose.ui.node.j0
    public int calculateAlignmentLine(b b0) {
        int v = P.access$calculateAlignmentAndPlaceChildAsNeeded(this, b0);
        this.t.put(b0, v);
        return v;
    }

    @Override  // androidx.compose.ui.node.k0
    public o0 layout(int v, int v1, Map map0, l l0) {
        return super.layout(v, v1, map0, l0);
    }

    @Override  // androidx.compose.ui.node.k0
    public int maxIntrinsicHeight(int v) {
        K k0 = this.u.getLayoutModifierNode();
        k0 k00 = this.u.getWrappedNonNull().getLookaheadDelegate();
        A.checkNotNull(k00);
        return k0.maxIntrinsicHeight(this, k00, v);
    }

    @Override  // androidx.compose.ui.node.k0
    public int maxIntrinsicWidth(int v) {
        k0 k00 = this.u.getWrappedNonNull().getLookaheadDelegate();
        A.checkNotNull(k00);
        return this.u.getLayoutModifierNode().maxIntrinsicWidth(this, k00, v);
    }

    @Override  // androidx.compose.ui.node.k0
    public N0 measure-BRTryo0(long v) {
        this.f(v);
        c c0 = c.box-impl(v);
        this.u.setLookaheadConstraints-_Sx5XlM$ui_release(c0);
        k0 k00 = this.u.getWrappedNonNull().getLookaheadDelegate();
        A.checkNotNull(k00);
        k0.access$set_measureResult(this, this.u.getLayoutModifierNode().measure-3p2s80s(this, k00, v));
        return this;
    }

    @Override  // androidx.compose.ui.node.k0
    public int minIntrinsicHeight(int v) {
        k0 k00 = this.u.getWrappedNonNull().getLookaheadDelegate();
        A.checkNotNull(k00);
        return this.u.getLayoutModifierNode().minIntrinsicHeight(this, k00, v);
    }

    @Override  // androidx.compose.ui.node.k0
    public int minIntrinsicWidth(int v) {
        k0 k00 = this.u.getWrappedNonNull().getLookaheadDelegate();
        A.checkNotNull(k00);
        return this.u.getLayoutModifierNode().minIntrinsicWidth(this, k00, v);
    }

    @Override  // androidx.compose.ui.node.k0
    public int roundToPx--R2X_6o(long v) {
        return super.roundToPx--R2X_6o(v);
    }

    @Override  // androidx.compose.ui.node.k0
    public int roundToPx-0680j_4(float f) {
        return super.roundToPx-0680j_4(f);
    }

    @Override  // androidx.compose.ui.node.k0
    public float toDp-GaN1DYA(long v) {
        return super.toDp-GaN1DYA(v);
    }

    @Override  // androidx.compose.ui.node.k0
    public float toDp-u2uoSUM(float f) {
        return super.toDp-u2uoSUM(f);
    }

    @Override  // androidx.compose.ui.node.k0
    public float toDp-u2uoSUM(int v) {
        return super.toDp-u2uoSUM(v);
    }

    @Override  // androidx.compose.ui.node.k0
    public long toDpSize-k-rfVVM(long v) {
        return super.toDpSize-k-rfVVM(v);
    }

    @Override  // androidx.compose.ui.node.k0
    public float toPx--R2X_6o(long v) {
        return super.toPx--R2X_6o(v);
    }

    @Override  // androidx.compose.ui.node.k0
    public float toPx-0680j_4(float f) {
        return super.toPx-0680j_4(f);
    }

    @Override  // androidx.compose.ui.node.k0
    public O.l toRect(o o0) {
        return super.toRect(o0);
    }

    @Override  // androidx.compose.ui.node.k0
    public long toSize-XkaWNTQ(long v) {
        return super.toSize-XkaWNTQ(v);
    }

    @Override  // androidx.compose.ui.node.k0
    public long toSp-0xMU5do(float f) {
        return super.toSp-0xMU5do(f);
    }

    @Override  // androidx.compose.ui.node.k0
    public long toSp-kPz2Gy4(float f) {
        return super.toSp-kPz2Gy4(f);
    }

    @Override  // androidx.compose.ui.node.k0
    public long toSp-kPz2Gy4(int v) {
        return super.toSp-kPz2Gy4(v);
    }
}

