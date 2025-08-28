package androidx.compose.ui.layout;

import U7.a;
import androidx.compose.ui.node.NodeCoordinator;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

public final class l0 implements k0 {
    public static final int $stable = 8;
    public a b;

    public l0() {
        this(null, 1, null);
    }

    public l0(a a0) {
        super();
        this.b = a0;
    }

    public l0(a a0, int v, s s0) {
        if((v & 1) != 0) {
            a0 = null;
        }
        this(a0);
    }

    @Override  // androidx.compose.ui.layout.k0
    public N getLookaheadScopeCoordinates(M0 m00) {
        a a0 = this.b;
        A.checkNotNull(a0);
        return (N)a0.invoke();
    }

    public final a getScopeCoordinates() {
        return this.b;
    }

    @Override  // androidx.compose.ui.layout.k0
    public long localLookaheadPositionOf-au-aQtc(N n0, N n1, long v, boolean z) {
        return k0.super.localLookaheadPositionOf-au-aQtc(n0, n1, v, z);
    }

    public final void setScopeCoordinates(a a0) {
        this.b = a0;
    }

    @Override  // androidx.compose.ui.layout.k0
    public N toLookaheadCoordinates(N n0) {
        N n1 = n0 instanceof i0 ? ((i0)n0) : null;
        if(n1 == null) {
            A.checkNotNull(n0, "null cannot be cast to non-null type androidx.compose.ui.node.NodeCoordinator");
            androidx.compose.ui.node.k0 k00 = ((NodeCoordinator)n0).getLookaheadDelegate();
            if(k00 == null) {
                return (NodeCoordinator)n0;
            }
            n1 = k00.getLookaheadLayoutCoordinates();
            if(n1 == null) {
                return (NodeCoordinator)n0;
            }
        }
        return n1;
    }
}

