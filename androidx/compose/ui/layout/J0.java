package androidx.compose.ui.layout;

import androidx.compose.ui.node.LayoutNode;
import androidx.compose.ui.node.k0;
import kotlin.jvm.internal.A;

public abstract class j0 {
    public static final k0 getRootLookaheadDelegate(k0 k00) {
        LayoutNode layoutNode0 = k00.getLayoutNode();
        while(true) {
            LayoutNode layoutNode1 = layoutNode0.getParent$ui_release();
            LayoutNode layoutNode2 = null;
            if((layoutNode1 == null ? null : layoutNode1.getLookaheadRoot$ui_release()) == null) {
                break;
            }
            LayoutNode layoutNode3 = layoutNode0.getParent$ui_release();
            if(layoutNode3 != null) {
                layoutNode2 = layoutNode3.getLookaheadRoot$ui_release();
            }
            A.checkNotNull(layoutNode2);
            if(layoutNode2.isVirtualLookaheadRoot$ui_release()) {
                layoutNode0 = layoutNode0.getParent$ui_release();
            }
            else {
                LayoutNode layoutNode4 = layoutNode0.getParent$ui_release();
                A.checkNotNull(layoutNode4);
                layoutNode0 = layoutNode4.getLookaheadRoot$ui_release();
            }
            A.checkNotNull(layoutNode0);
        }
        k0 k01 = layoutNode0.getOuterCoordinator$ui_release().getLookaheadDelegate();
        A.checkNotNull(k01);
        return k01;
    }
}

