package androidx.compose.ui.layout;

import O.i;
import O.j;
import O.l;
import androidx.compose.ui.node.NodeCoordinator;
import g0.A;

public abstract class O {
    public static final l boundsInParent(N n0) {
        N n1 = n0.getParentLayoutCoordinates();
        if(n1 != null) {
            l l0 = N.localBoundingBoxOf$default(n1, n0, false, 2, null);
            return l0 == null ? new l(0.0f, 0.0f, ((float)A.getWidth-impl(n0.getSize-YbymL2g())), ((float)A.getHeight-impl(n0.getSize-YbymL2g()))) : l0;
        }
        return new l(0.0f, 0.0f, ((float)A.getWidth-impl(n0.getSize-YbymL2g())), ((float)A.getHeight-impl(n0.getSize-YbymL2g())));
    }

    public static final l boundsInRoot(N n0) {
        return N.localBoundingBoxOf$default(O.findRootCoordinates(n0), n0, false, 2, null);
    }

    public static final l boundsInWindow(N n0) {
        N n1 = O.findRootCoordinates(n0);
        float f = (float)A.getWidth-impl(n1.getSize-YbymL2g());
        float f1 = (float)A.getHeight-impl(n1.getSize-YbymL2g());
        l l0 = O.boundsInRoot(n0);
        float f2 = l0.getLeft();
        float f3 = 0.0f;
        if(f2 < 0.0f) {
            f2 = 0.0f;
        }
        if(f2 > f) {
            f2 = f;
        }
        float f4 = l0.getTop() < 0.0f ? 0.0f : l0.getTop();
        if(f4 > f1) {
            f4 = f1;
        }
        float f5 = l0.getRight() < 0.0f ? 0.0f : l0.getRight();
        if(f5 <= f) {
            f = f5;
        }
        float f6 = l0.getBottom();
        if(f6 >= 0.0f) {
            f3 = f6;
        }
        if(f3 <= f1) {
            f1 = f3;
        }
        if(f2 == f || f4 == f1) {
            return l.Companion.getZero();
        }
        long v = n1.localToWindow-MK-Hz9U(j.Offset(f2, f4));
        long v1 = n1.localToWindow-MK-Hz9U(j.Offset(f, f4));
        long v2 = n1.localToWindow-MK-Hz9U(j.Offset(f, f1));
        long v3 = n1.localToWindow-MK-Hz9U(j.Offset(f2, f1));
        float f7 = i.getX-impl(v);
        float f8 = i.getX-impl(v1);
        float f9 = i.getX-impl(v3);
        float f10 = i.getX-impl(v2);
        float f11 = i.getY-impl(v);
        float f12 = i.getY-impl(v1);
        float f13 = i.getY-impl(v3);
        float f14 = i.getY-impl(v2);
        return new l(Math.min(f7, Math.min(f8, Math.min(f9, f10))), Math.min(f11, Math.min(f12, Math.min(f13, f14))), Math.max(f7, Math.max(f8, Math.max(f9, f10))), Math.max(f11, Math.max(f12, Math.max(f13, f14))));
    }

    public static final N findRootCoordinates(N n0) {
        N n3;
        N n2;
        for(N n1 = n0.getParentLayoutCoordinates(); true; n1 = n0.getParentLayoutCoordinates()) {
            n2 = n0;
            n0 = n1;
            if(n0 == null) {
                break;
            }
        }
        NodeCoordinator nodeCoordinator0 = n2 instanceof NodeCoordinator ? ((NodeCoordinator)n2) : null;
        if(nodeCoordinator0 == null) {
            return n2;
        }
        for(NodeCoordinator nodeCoordinator1 = nodeCoordinator0.getWrappedBy$ui_release(); true; nodeCoordinator1 = nodeCoordinator0.getWrappedBy$ui_release()) {
            n3 = nodeCoordinator0;
            nodeCoordinator0 = nodeCoordinator1;
            if(nodeCoordinator0 == null) {
                break;
            }
        }
        return n3;
    }

    public static final long positionInParent(N n0) {
        N n1 = n0.getParentLayoutCoordinates();
        return n1 == null ? i.Companion.getZero-F1C5BW0() : n1.localPositionOf-R5De75A(n0, i.Companion.getZero-F1C5BW0());
    }

    public static final long positionInRoot(N n0) {
        return n0.localToRoot-MK-Hz9U(i.Companion.getZero-F1C5BW0());
    }

    public static final long positionInWindow(N n0) {
        return n0.localToWindow-MK-Hz9U(i.Companion.getZero-F1C5BW0());
    }

    public static final long positionOnScreen(N n0) {
        return n0.localToScreen-MK-Hz9U(i.Companion.getZero-F1C5BW0());
    }
}

