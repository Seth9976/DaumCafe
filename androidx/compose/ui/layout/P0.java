package androidx.compose.ui.layout;

import U7.l;
import androidx.compose.ui.node.j0;
import androidx.compose.ui.unit.LayoutDirection;
import java.util.Map;

public final class p0 implements o0 {
    public final int a;
    public final int b;
    public final Map c;
    public final l d;
    public final int e;
    public final q0 f;
    public final l g;

    public p0(q0 q00, int v, int v1, Map map0, l l0, l l1) {
        super();
        this.e = v;
        this.f = q00;
        this.g = l1;
        this.a = v;
        this.b = v1;
        this.c = map0;
        this.d = l0;
    }

    @Override  // androidx.compose.ui.layout.o0
    public Map getAlignmentLines() {
        return this.c;
    }

    @Override  // androidx.compose.ui.layout.o0
    public int getHeight() {
        return this.b;
    }

    @Override  // androidx.compose.ui.layout.o0
    public l getRulers() {
        return this.d;
    }

    @Override  // androidx.compose.ui.layout.o0
    public int getWidth() {
        return this.a;
    }

    @Override  // androidx.compose.ui.layout.o0
    public void placeChildren() {
        q0 q00 = this.f;
        l l0 = this.g;
        if(q00 instanceof j0) {
            l0.invoke(((j0)q00).getPlacementScope());
            return;
        }
        LayoutDirection layoutDirection0 = q00.getLayoutDirection();
        l0.invoke(new W0(this.e, layoutDirection0));
    }
}

