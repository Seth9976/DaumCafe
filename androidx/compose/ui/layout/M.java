package androidx.compose.ui.layout;

import U7.l;
import java.util.Map;

public final class m implements o0 {
    public final int a;
    public final int b;
    public final Map c;
    public final l d;
    public final l e;
    public final n f;

    public m(int v, int v1, Map map0, l l0, l l1, n n0) {
        super();
        this.e = l1;
        this.f = n0;
        this.a = v;
        this.b = v1;
        this.c = map0;
        this.d = l0;
    }

    @Override  // androidx.compose.ui.layout.o0
    public Map getAlignmentLines() {
        return this.c;
    }

    public static void getAlignmentLines$annotations() {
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
        M0 m00 = this.f.getCoordinator().getPlacementScope();
        this.e.invoke(m00);
    }
}

