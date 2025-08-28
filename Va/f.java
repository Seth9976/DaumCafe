package va;

import U7.a;
import kotlin.L;

public final class f implements a {
    public final int b;
    public final h c;

    public f(h h0, int v) {
        this.b = v;
        this.c = h0;
        super();
    }

    @Override  // U7.a
    public final Object invoke() {
        if(this.b != 0) {
            this.c.m.performClick();
            return L.INSTANCE;
        }
        this.c.c.performClick();
        return L.INSTANCE;
    }
}

