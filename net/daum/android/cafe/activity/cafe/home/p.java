package net.daum.android.cafe.activity.cafe.home;

import U7.l;
import pc.i;
import pc.j;

public final class p implements i {
    public final l a;
    public final l b;
    public final l c;

    public p(l l0, l l1, l l2) {
        super();
        this.a = l0;
        this.b = l1;
        this.c = l2;
    }

    @Override  // pc.i
    public void onError(int v) {
        this.b.invoke(v);
    }

    @Override  // pc.i
    public void onProgressUpdate(int v) {
        this.c.invoke(v);
    }

    @Override  // pc.i
    public void onSuccess(j j0) {
        String s = j0 == null ? null : j0.url();
        this.a.invoke(s);
    }
}

