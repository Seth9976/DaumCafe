package androidx.compose.ui.node;

public abstract class d0 {
    public static final boolean isOutMostLookaheadRoot(LayoutNode layoutNode0) {
        if(layoutNode0.getLookaheadRoot$ui_release() != null) {
            LayoutNode layoutNode1 = layoutNode0.getParent$ui_release();
            return (layoutNode1 == null ? null : layoutNode1.getLookaheadRoot$ui_release()) == null || layoutNode0.getLayoutDelegate$ui_release().getDetachedFromParentLookaheadPass$ui_release();
        }
        return false;
    }
}

