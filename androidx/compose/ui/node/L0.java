package androidx.compose.ui.node;

public final class l0 {
    public static final int $stable = 8;
    public final LayoutNode a;
    public final boolean b;
    public final boolean c;

    public l0(LayoutNode layoutNode0, boolean z, boolean z1) {
        super();
        this.a = layoutNode0;
        this.b = z;
        this.c = z1;
    }

    public final LayoutNode getNode() {
        return this.a;
    }

    public final boolean isForced() {
        return this.c;
    }

    public final boolean isLookahead() {
        return this.b;
    }
}

