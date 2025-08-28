package androidx.compose.ui.node;

import U7.l;
import androidx.compose.ui.layout.o0;
import java.util.Map;

public final class h0 implements o0 {
    public final int a;
    public final int b;
    public final Map c;
    public final l d;
    public final l e;
    public final j0 f;

    public h0(int v, int v1, Map map0, l l0, l l1, j0 j00) {
        super();
        this.a = v;
        this.b = v1;
        this.c = map0;
        this.d = l0;
        this.e = l1;
        this.f = j00;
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
        this.e.invoke(this.f.getPlacementScope());
    }
}

