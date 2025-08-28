package va;

import U7.a;
import kotlin.L;

public final class j implements a {
    public final int b;
    public final m c;

    public j(m m0, int v) {
        this.b = v;
        this.c = m0;
        super();
    }

    @Override  // U7.a
    public final Object invoke() {
        if(this.b != 0) {
            this.c.j.performClick();
            return L.INSTANCE;
        }
        this.c.e.performClick();
        return L.INSTANCE;
    }
}

