package net.daum.android.cafe.activity.setting;

import Gd.c;
import v7.N;

public final class k implements c {
    public final p b;

    public k(p p0) {
        super();
        this.b = p0;
    }

    @Override  // Gd.c
    public String getMoreDefaultMessage() {
        return null;
    }

    @Override  // Gd.c
    public boolean hasMoreList(int v) {
        return this.b.q;
    }

    @Override  // Gd.c
    public void more() {
        p p0 = this.b;
        if(p0.h) {
            int v = p0.s;
            p0.j.show();
            N n0 = p0.p.getBlockUserList(v);
            j j0 = new j(p0, 2);
            j j1 = new j(p0, 3);
            p0.o.subscribe(n0, j0, j1);
            return;
        }
        int v1 = p0.s;
        p0.j.show();
        N n1 = p0.p.getBlockCafeList(v1);
        j j2 = new j(p0, 0);
        j j3 = new j(p0, 1);
        p0.o.subscribe(n1, j2, j3);
    }
}

