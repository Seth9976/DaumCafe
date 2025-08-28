package va;

import kotlin.L;

public final class a implements U7.a {
    public final int b;
    public final d c;

    public a(d d0, int v) {
        this.b = v;
        this.c = d0;
        super();
    }

    @Override  // U7.a
    public final Object invoke() {
        switch(this.b) {
            case 0: {
                this.c.f.performClick();
                return L.INSTANCE;
            }
            case 1: {
                this.c.e.performClick();
                return L.INSTANCE;
            }
            default: {
                this.c.j.performClick();
                return L.INSTANCE;
            }
        }
    }
}

