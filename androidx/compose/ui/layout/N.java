package androidx.compose.ui.layout;

import W.a;
import androidx.compose.ui.node.LayoutNode;
import androidx.compose.ui.node.NodeCoordinator;
import androidx.compose.ui.node.O;
import androidx.compose.ui.unit.LayoutDirection;
import g0.B;
import g0.c;
import g0.o;
import java.util.Map;
import kotlin.jvm.internal.A;

public final class n implements k0, l, q0 {
    public static final int $stable;
    public final O b;
    public ApproachLayoutModifierNode c;
    public boolean d;

    public n(O o0, ApproachLayoutModifierNode approachLayoutModifierNode0) {
        super();
        this.b = o0;
        this.c = approachLayoutModifierNode0;
    }

    public final boolean getApproachMeasureRequired$ui_release() {
        return this.d;
    }

    public final ApproachLayoutModifierNode getApproachNode() {
        return this.c;
    }

    public final O getCoordinator() {
        return this.b;
    }

    @Override  // androidx.compose.ui.layout.l, androidx.compose.ui.layout.q0
    public float getDensity() {
        return this.b.getDensity();
    }

    @Override  // androidx.compose.ui.layout.l, androidx.compose.ui.layout.q0
    public float getFontScale() {
        return this.b.getFontScale();
    }

    @Override  // androidx.compose.ui.layout.l, androidx.compose.ui.layout.q0
    public LayoutDirection getLayoutDirection() {
        return this.b.getLayoutDirection();
    }

    @Override  // androidx.compose.ui.layout.l
    public long getLookaheadConstraints-msEJaDk() {
        c c0 = this.b.getLookaheadConstraints-DWUhwKw$ui_release();
        if(c0 == null) {
            throw new IllegalArgumentException("Error: Lookahead constraints requested before lookahead measure.");
        }
        return c0.unbox-impl();
    }

    @Override  // androidx.compose.ui.layout.k0
    public N getLookaheadScopeCoordinates(M0 m00) {
        LayoutNode layoutNode0 = this.b.getLayoutNode().getLookaheadRoot$ui_release();
        if(layoutNode0 == null) {
            throw new IllegalArgumentException("Error: Requesting LookaheadScopeCoordinates is not permitted from outside of a LookaheadScope.");
        }
        if(layoutNode0.isVirtualLookaheadRoot$ui_release()) {
            LayoutNode layoutNode1 = layoutNode0.getParent$ui_release();
            if(layoutNode1 != null) {
                N n0 = layoutNode1.getInnerCoordinator$ui_release();
                if(n0 != null) {
                    return n0;
                }
            }
            return ((LayoutNode)layoutNode0.getChildren$ui_release().get(0)).getOuterCoordinator$ui_release();
        }
        return layoutNode0.getOuterCoordinator$ui_release();
    }

    @Override  // androidx.compose.ui.layout.l
    public long getLookaheadSize-YbymL2g() {
        androidx.compose.ui.node.k0 k00 = this.b.getLookaheadDelegate();
        A.checkNotNull(k00);
        o0 o00 = k00.getMeasureResult$ui_release();
        return B.IntSize(o00.getWidth(), o00.getHeight());
    }

    @Override  // androidx.compose.ui.layout.l, androidx.compose.ui.layout.q0
    public boolean isLookingAhead() {
        return false;
    }

    @Override  // androidx.compose.ui.layout.l, androidx.compose.ui.layout.q0
    public o0 layout(int v, int v1, Map map0, U7.l l0) {
        return this.b.layout(v, v1, map0, l0);
    }

    @Override  // androidx.compose.ui.layout.l, androidx.compose.ui.layout.q0
    public o0 layout(int v, int v1, Map map0, U7.l l0, U7.l l1) {
        if((v & 0xFF000000) != 0 || (0xFF000000 & v1) != 0) {
            a.throwIllegalStateException(("Size(" + v + " x " + v1 + ") is out of range. Each dimension must be between 0 and 16777215."));
        }
        return new m(v, v1, map0, l0, l1, this);
    }

    @Override  // androidx.compose.ui.layout.k0
    public long localLookaheadPositionOf-au-aQtc(N n0, N n1, long v, boolean z) {
        return k0.super.localLookaheadPositionOf-au-aQtc(n0, n1, v, z);
    }

    @Override  // androidx.compose.ui.layout.l, androidx.compose.ui.layout.q0
    public int roundToPx--R2X_6o(long v) {
        return this.b.roundToPx--R2X_6o(v);
    }

    @Override  // androidx.compose.ui.layout.l, androidx.compose.ui.layout.q0
    public int roundToPx-0680j_4(float f) {
        return this.b.roundToPx-0680j_4(f);
    }

    public final void setApproachMeasureRequired$ui_release(boolean z) {
        this.d = z;
    }

    public final void setApproachNode(ApproachLayoutModifierNode approachLayoutModifierNode0) {
        this.c = approachLayoutModifierNode0;
    }

    @Override  // androidx.compose.ui.layout.l, androidx.compose.ui.layout.q0
    public float toDp-GaN1DYA(long v) {
        return this.b.toDp-GaN1DYA(v);
    }

    @Override  // androidx.compose.ui.layout.l, androidx.compose.ui.layout.q0
    public float toDp-u2uoSUM(float f) {
        return this.b.toDp-u2uoSUM(f);
    }

    @Override  // androidx.compose.ui.layout.l, androidx.compose.ui.layout.q0
    public float toDp-u2uoSUM(int v) {
        return this.b.toDp-u2uoSUM(v);
    }

    @Override  // androidx.compose.ui.layout.l, androidx.compose.ui.layout.q0
    public long toDpSize-k-rfVVM(long v) {
        return this.b.toDpSize-k-rfVVM(v);
    }

    @Override  // androidx.compose.ui.layout.k0
    public N toLookaheadCoordinates(N n0) {
        if(n0 instanceof i0) {
            return n0;
        }
        if(!(n0 instanceof NodeCoordinator)) {
            throw new IllegalArgumentException("Unsupported LayoutCoordinates: " + n0);
        }
        androidx.compose.ui.node.k0 k00 = ((NodeCoordinator)n0).getLookaheadDelegate();
        if(k00 != null) {
            i0 i00 = k00.getLookaheadLayoutCoordinates();
            if(i00 != null) {
                return i00;
            }
        }
        return n0;
    }

    @Override  // androidx.compose.ui.layout.l, androidx.compose.ui.layout.q0
    public float toPx--R2X_6o(long v) {
        return this.b.toPx--R2X_6o(v);
    }

    @Override  // androidx.compose.ui.layout.l, androidx.compose.ui.layout.q0
    public float toPx-0680j_4(float f) {
        return this.b.toPx-0680j_4(f);
    }

    @Override  // androidx.compose.ui.layout.l, androidx.compose.ui.layout.q0
    public O.l toRect(o o0) {
        return this.b.toRect(o0);
    }

    @Override  // androidx.compose.ui.layout.l, androidx.compose.ui.layout.q0
    public long toSize-XkaWNTQ(long v) {
        return this.b.toSize-XkaWNTQ(v);
    }

    @Override  // androidx.compose.ui.layout.l, androidx.compose.ui.layout.q0
    public long toSp-0xMU5do(float f) {
        return this.b.toSp-0xMU5do(f);
    }

    @Override  // androidx.compose.ui.layout.l, androidx.compose.ui.layout.q0
    public long toSp-kPz2Gy4(float f) {
        return this.b.toSp-kPz2Gy4(f);
    }

    @Override  // androidx.compose.ui.layout.l, androidx.compose.ui.layout.q0
    public long toSp-kPz2Gy4(int v) {
        return this.b.toSp-kPz2Gy4(v);
    }
}

