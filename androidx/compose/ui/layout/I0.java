package androidx.compose.ui.layout;

import O.i;
import O.j;
import O.l;
import W.a;
import androidx.compose.ui.node.NodeCoordinator;
import androidx.compose.ui.node.k0;
import g0.B;
import g0.u;
import g0.v;
import java.util.Set;
import kotlin.jvm.internal.A;

public final class i0 implements N {
    public static final int $stable;
    public final k0 b;

    public i0(k0 k00) {
        super();
        this.b = k00;
    }

    public final long a() {
        k0 k00 = j0.getRootLookaheadDelegate(this.b);
        return i.minus-MK-Hz9U(this.localPositionOf-R5De75A(k00.getCoordinates(), i.Companion.getZero-F1C5BW0()), this.getCoordinator().localPositionOf-R5De75A(k00.getCoordinator(), i.Companion.getZero-F1C5BW0()));
    }

    @Override  // androidx.compose.ui.layout.N
    public int get(b b0) {
        return this.b.get(b0);
    }

    public final NodeCoordinator getCoordinator() {
        return this.b.getCoordinator();
    }

    @Override  // androidx.compose.ui.layout.N
    public boolean getIntroducesMotionFrameOfReference() {
        return this.b.isPlacedUnderMotionFrameOfReference();
    }

    public final k0 getLookaheadDelegate() {
        return this.b;
    }

    @Override  // androidx.compose.ui.layout.N
    public N getParentCoordinates() {
        if(!this.isAttached()) {
            a.throwIllegalStateException("LayoutCoordinate operations are only valid when isAttached is true");
        }
        NodeCoordinator nodeCoordinator0 = this.getCoordinator().getWrappedBy$ui_release();
        if(nodeCoordinator0 != null) {
            k0 k00 = nodeCoordinator0.getLookaheadDelegate();
            return k00 == null ? null : k00.getCoordinates();
        }
        return null;
    }

    @Override  // androidx.compose.ui.layout.N
    public N getParentLayoutCoordinates() {
        if(!this.isAttached()) {
            a.throwIllegalStateException("LayoutCoordinate operations are only valid when isAttached is true");
        }
        NodeCoordinator nodeCoordinator0 = this.getCoordinator().getLayoutNode().getOuterCoordinator$ui_release().getWrappedBy$ui_release();
        if(nodeCoordinator0 != null) {
            k0 k00 = nodeCoordinator0.getLookaheadDelegate();
            return k00 == null ? null : k00.getCoordinates();
        }
        return null;
    }

    @Override  // androidx.compose.ui.layout.N
    public Set getProvidedAlignmentLines() {
        return this.getCoordinator().getProvidedAlignmentLines();
    }

    @Override  // androidx.compose.ui.layout.N
    public long getSize-YbymL2g() {
        return B.IntSize(this.b.getWidth(), this.b.getHeight());
    }

    @Override  // androidx.compose.ui.layout.N
    public boolean isAttached() {
        return this.getCoordinator().isAttached();
    }

    @Override  // androidx.compose.ui.layout.N
    public l localBoundingBoxOf(N n0, boolean z) {
        return this.getCoordinator().localBoundingBoxOf(n0, z);
    }

    @Override  // androidx.compose.ui.layout.N
    public long localPositionOf-R5De75A(N n0, long v) {
        return this.localPositionOf-S_NoaFU(n0, v, true);
    }

    @Override  // androidx.compose.ui.layout.N
    public long localPositionOf-S_NoaFU(N n0, long v, boolean z) {
        k0 k00 = this.b;
        if(n0 instanceof i0) {
            k0 k01 = ((i0)n0).b;
            k01.getCoordinator().onCoordinatesUsed$ui_release();
            k0 k02 = this.getCoordinator().findCommonAncestor$ui_release(k01.getCoordinator()).getLookaheadDelegate();
            if(k02 != null) {
                long v1 = u.minus-qkQi6aY(u.plus-qkQi6aY(k01.positionIn-iSbpLlY$ui_release(k02, !z), v.round-k-4lQ0M(v)), k00.positionIn-iSbpLlY$ui_release(k02, !z));
                return j.Offset(u.getX-impl(v1), u.getY-impl(v1));
            }
            k0 k03 = j0.getRootLookaheadDelegate(k01);
            long v2 = u.plus-qkQi6aY(u.plus-qkQi6aY(k01.positionIn-iSbpLlY$ui_release(k03, !z), k03.getPosition-nOcc-ac()), v.round-k-4lQ0M(v));
            k0 k04 = j0.getRootLookaheadDelegate(k00);
            long v3 = u.minus-qkQi6aY(v2, u.plus-qkQi6aY(k00.positionIn-iSbpLlY$ui_release(k04, !z), k04.getPosition-nOcc-ac()));
            NodeCoordinator nodeCoordinator0 = k04.getCoordinator().getWrappedBy$ui_release();
            A.checkNotNull(nodeCoordinator0);
            NodeCoordinator nodeCoordinator1 = k03.getCoordinator().getWrappedBy$ui_release();
            A.checkNotNull(nodeCoordinator1);
            return nodeCoordinator0.localPositionOf-S_NoaFU(nodeCoordinator1, j.Offset(u.getX-impl(v3), u.getY-impl(v3)), z);
        }
        k0 k05 = j0.getRootLookaheadDelegate(k00);
        return i.plus-MK-Hz9U(this.localPositionOf-S_NoaFU(k05.getLookaheadLayoutCoordinates(), v, z), k05.getCoordinator().getCoordinates().localPositionOf-S_NoaFU(n0, i.Companion.getZero-F1C5BW0(), z));
    }

    @Override  // androidx.compose.ui.layout.N
    public long localToRoot-MK-Hz9U(long v) {
        return this.getCoordinator().localToRoot-MK-Hz9U(i.plus-MK-Hz9U(v, this.a()));
    }

    @Override  // androidx.compose.ui.layout.N
    public long localToScreen-MK-Hz9U(long v) {
        return this.getCoordinator().localToScreen-MK-Hz9U(i.plus-MK-Hz9U(v, this.a()));
    }

    @Override  // androidx.compose.ui.layout.N
    public long localToWindow-MK-Hz9U(long v) {
        return this.getCoordinator().localToWindow-MK-Hz9U(i.plus-MK-Hz9U(v, this.a()));
    }

    @Override  // androidx.compose.ui.layout.N
    public long screenToLocal-MK-Hz9U(long v) {
        return i.plus-MK-Hz9U(this.getCoordinator().screenToLocal-MK-Hz9U(v), this.a());
    }

    @Override  // androidx.compose.ui.layout.N
    public void transformFrom-EL8BTi8(N n0, float[] arr_f) {
        this.getCoordinator().transformFrom-EL8BTi8(n0, arr_f);
    }

    @Override  // androidx.compose.ui.layout.N
    public void transformToScreen-58bKbWc(float[] arr_f) {
        this.getCoordinator().transformToScreen-58bKbWc(arr_f);
    }

    @Override  // androidx.compose.ui.layout.N
    public long windowToLocal-MK-Hz9U(long v) {
        return i.plus-MK-Hz9U(this.getCoordinator().windowToLocal-MK-Hz9U(v), this.a());
    }
}

