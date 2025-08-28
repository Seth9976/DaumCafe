package androidx.compose.ui.focus;

import U7.l;

public final class p implements x {
    public static final int $stable;
    public final l b;

    public p(l l0) {
        super();
        this.b = l0;
    }

    @Override  // androidx.compose.ui.focus.x
    public void apply(FocusProperties focusProperties0) {
        o o0 = new o(focusProperties0);
        this.b.invoke(o0);
    }

    public final l getFocusOrderReceiver() {
        return this.b;
    }
}

