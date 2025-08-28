package androidx.compose.foundation.relocation;

import O.l;
import androidx.compose.ui.layout.N;
import androidx.compose.ui.node.j;
import androidx.compose.ui.node.l1;
import androidx.compose.ui.v;
import androidx.compose.ui.w;

public abstract class e {
    public static final l access$localRectOf(N n0, N n1, l l0) {
        return l0.translate-k-4lQ0M(n0.localBoundingBoxOf(n1, false).getTopLeft-F1C5BW0());
    }

    public static final w bringIntoViewResponder(w w0, g g0) {
        return w0.then(new BringIntoViewResponderElement(g0));
    }

    public static final a findBringIntoViewParent(j j0) {
        if(!((v)j0).getNode().isAttached()) {
            return null;
        }
        a a0 = (a)l1.findNearestAncestor(((v)j0), BringIntoViewResponderNode.TraverseKey);
        return a0 == null ? androidx.compose.foundation.relocation.j.defaultBringIntoViewParent(((v)j0)) : a0;
    }
}

