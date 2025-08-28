package androidx.compose.ui.semantics;

import androidx.compose.ui.node.LayoutNode;

public final class t {
    public static final int $stable = 8;
    public final LayoutNode a;
    public final f b;

    public t(LayoutNode layoutNode0, f f0) {
        super();
        this.a = layoutNode0;
        this.b = f0;
    }

    public final SemanticsNode getRootSemanticsNode() {
        return s.SemanticsNode(this.a, true);
    }

    public final SemanticsNode getUnmergedRootSemanticsNode() {
        o o0 = new o();
        return new SemanticsNode(this.b, false, this.a, o0);
    }
}

