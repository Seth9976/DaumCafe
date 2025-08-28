package m3;

import f3.E;
import n3.r;
import o3.a;

public final class l implements a {
    public final int b;
    public final n c;
    public final E d;

    public l(n n0, E e0, int v) {
        this.b = v;
        this.c = n0;
        this.d = e0;
        super();
    }

    @Override  // o3.a
    public final Object execute() {
        return this.b != 0 ? ((r)this.c.c).loadBatch(this.d) : Boolean.valueOf(((r)this.c.c).hasPendingEventsFor(this.d));
    }
}

