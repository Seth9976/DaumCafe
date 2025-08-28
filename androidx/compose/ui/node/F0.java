package androidx.compose.ui.node;

import O.i;
import O.j;
import androidx.compose.ui.layout.b;
import g0.u;
import java.util.Map;
import kotlin.jvm.internal.A;

public final class f0 extends AlignmentLines {
    public static final int $stable;

    public f0(a a0) {
        super(a0, null);
    }

    @Override  // androidx.compose.ui.node.AlignmentLines
    public final long a(NodeCoordinator nodeCoordinator0, long v) {
        k0 k00 = nodeCoordinator0.getLookaheadDelegate();
        A.checkNotNull(k00);
        long v1 = k00.getPosition-nOcc-ac();
        return i.plus-MK-Hz9U(j.Offset(u.getX-impl(v1), u.getY-impl(v1)), v);
    }

    @Override  // androidx.compose.ui.node.AlignmentLines
    public final Map b(NodeCoordinator nodeCoordinator0) {
        k0 k00 = nodeCoordinator0.getLookaheadDelegate();
        A.checkNotNull(k00);
        return k00.getMeasureResult$ui_release().getAlignmentLines();
    }

    @Override  // androidx.compose.ui.node.AlignmentLines
    public final int c(NodeCoordinator nodeCoordinator0, b b0) {
        k0 k00 = nodeCoordinator0.getLookaheadDelegate();
        A.checkNotNull(k00);
        return k00.get(b0);
    }
}

