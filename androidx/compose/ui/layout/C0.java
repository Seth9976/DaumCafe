package androidx.compose.ui.layout;

import U7.l;
import java.util.Map;

public final class c0 implements o0 {
    public final o0 a;
    public final g0 b;
    public final int c;
    public final o0 d;

    public c0(o0 o00, g0 g00, int v, o0 o01) {
        this.b = g00;
        this.c = v;
        this.d = o01;
        super();
        this.a = o00;
    }

    @Override  // androidx.compose.ui.layout.o0
    public Map getAlignmentLines() {
        return this.a.getAlignmentLines();
    }

    @Override  // androidx.compose.ui.layout.o0
    public int getHeight() {
        return this.a.getHeight();
    }

    @Override  // androidx.compose.ui.layout.o0
    public l getRulers() {
        return this.a.getRulers();
    }

    @Override  // androidx.compose.ui.layout.o0
    public int getWidth() {
        return this.a.getWidth();
    }

    @Override  // androidx.compose.ui.layout.o0
    public void placeChildren() {
        g0.access$setCurrentIndex$p(this.b, this.c);
        this.d.placeChildren();
        int v = g0.access$getCurrentIndex$p(this.b);
        this.b.disposeOrReuseStartingFromIndex(v);
    }
}

