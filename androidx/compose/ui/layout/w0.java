package androidx.compose.ui.layout;

import androidx.compose.ui.unit.LayoutDirection;

public final class W0 extends M0 {
    public final int b;
    public final LayoutDirection c;

    public W0(int v, LayoutDirection layoutDirection0) {
        super();
        this.b = v;
        this.c = layoutDirection0;
    }

    @Override  // androidx.compose.ui.layout.M0
    public final LayoutDirection a() {
        return this.c;
    }

    @Override  // androidx.compose.ui.layout.M0
    public final int b() {
        return this.b;
    }
}

