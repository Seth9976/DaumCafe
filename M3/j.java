package m3;

import f3.E;
import o3.a;

public final class j implements a {
    public final n b;
    public final E c;
    public final int d;

    public j(n n0, E e0, int v) {
        super();
        this.b = n0;
        this.c = e0;
        this.d = v;
    }

    @Override  // o3.a
    public final Object execute() {
        this.b.d.schedule(this.c, this.d + 1);
        return null;
    }
}

