package androidx.recyclerview.widget;

import java.util.List;

public final class i implements Runnable {
    public final List b;
    public final List c;
    public final int d;
    public final Runnable e;
    public final l f;

    public i(l l0, List list0, List list1, int v, Runnable runnable0) {
        super();
        this.f = l0;
        this.b = list0;
        this.c = list1;
        this.d = v;
        this.e = runnable0;
    }

    @Override
    public void run() {
        h h0 = new h(this, O.calculateDiff(new g(this)));
        this.f.c.execute(h0);
    }
}

