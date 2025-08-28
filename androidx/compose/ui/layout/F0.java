package androidx.compose.ui.layout;

import U7.l;
import androidx.compose.ui.node.LayoutNode;
import androidx.compose.ui.node.a0;
import androidx.compose.ui.node.l1;
import androidx.compose.ui.node.y0;
import androidx.compose.ui.platform.AndroidComposeView;
import androidx.compose.ui.v;
import java.util.List;

public final class f0 implements Y0 {
    public final g0 a;
    public final Object b;

    public f0(g0 g00, Object object0) {
        super();
        this.a = g00;
        this.b = object0;
    }

    @Override  // androidx.compose.ui.layout.Y0
    public void dispose() {
        g0 g00 = this.a;
        g00.makeSureStateIsConsistent();
        LayoutNode layoutNode0 = (LayoutNode)g0.access$getPrecomposeMap$p(g00).remove(this.b);
        if(layoutNode0 != null) {
            if(g0.access$getPrecomposedCount$p(g00) <= 0) {
                throw new IllegalStateException("No pre-composed items to dispose");
            }
            int v = g0.access$getRoot$p(g00).getFoldedChildren$ui_release().indexOf(layoutNode0);
            if(v < g0.access$getRoot$p(g00).getFoldedChildren$ui_release().size() - g0.access$getPrecomposedCount$p(g00)) {
                throw new IllegalStateException("Item is not in pre-composed item range");
            }
            g0.access$setReusableCount$p(g00, g0.access$getReusableCount$p(g00) + 1);
            g0.access$setPrecomposedCount$p(g00, g0.access$getPrecomposedCount$p(g00) - 1);
            int v1 = g0.access$getRoot$p(g00).getFoldedChildren$ui_release().size() - g0.access$getPrecomposedCount$p(g00) - g0.access$getReusableCount$p(g00);
            g0.access$move(g00, v, v1, 1);
            g00.disposeOrReuseStartingFromIndex(v1);
        }
    }

    @Override  // androidx.compose.ui.layout.Y0
    public int getPlaceablesCount() {
        LayoutNode layoutNode0 = (LayoutNode)g0.access$getPrecomposeMap$p(this.a).get(this.b);
        if(layoutNode0 != null) {
            List list0 = layoutNode0.getChildren$ui_release();
            return list0 == null ? 0 : list0.size();
        }
        return 0;
    }

    @Override  // androidx.compose.ui.layout.Y0
    public void premeasure-0kLqBqw(int v, long v1) {
        g0 g00 = this.a;
        LayoutNode layoutNode0 = (LayoutNode)g0.access$getPrecomposeMap$p(g00).get(this.b);
        if(layoutNode0 != null && layoutNode0.isAttached()) {
            int v2 = layoutNode0.getChildren$ui_release().size();
            if(v < 0 || v >= v2) {
                throw new IndexOutOfBoundsException("Index (" + v + ") is out of bound of [0, " + v2 + ')');
            }
            if(layoutNode0.isPlaced()) {
                throw new IllegalArgumentException("Pre-measure called on node that is not placed");
            }
            LayoutNode layoutNode1 = g0.access$getRoot$p(g00);
            LayoutNode.access$setIgnoreRemeasureRequests$p(layoutNode1, true);
            ((AndroidComposeView)a0.requireOwner(layoutNode0)).measureAndLayout-0kLqBqw(((LayoutNode)layoutNode0.getChildren$ui_release().get(v)), v1);
            LayoutNode.access$setIgnoreRemeasureRequests$p(layoutNode1, false);
        }
    }

    @Override  // androidx.compose.ui.layout.Y0
    public void traverseDescendants(Object object0, l l0) {
        LayoutNode layoutNode0 = (LayoutNode)g0.access$getPrecomposeMap$p(this.a).get(this.b);
        if(layoutNode0 != null) {
            y0 y00 = layoutNode0.getNodes$ui_release();
            if(y00 != null) {
                v v0 = y00.getHead$ui_release();
                if(v0 != null) {
                    l1.traverseDescendants(v0, object0, l0);
                }
            }
        }
    }
}

