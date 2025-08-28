package net.daum.android.cafe.activity.setting;

import Gd.h;
import v7.N;

public final class m implements h {
    public final p b;

    public m(p p0) {
        super();
        this.b = p0;
    }

    @Override  // Gd.h
    public void refresh() {
        p p0 = this.b;
        p0.n.clear();
        p0.s = 1;
        if(p0.h) {
            p0.j.show();
            N n0 = p0.p.getBlockUserList(1);
            j j0 = new j(p0, 2);
            j j1 = new j(p0, 3);
            p0.o.subscribe(n0, j0, j1);
            return;
        }
        p0.j.show();
        N n1 = p0.p.getBlockCafeList(1);
        j j2 = new j(p0, 0);
        j j3 = new j(p0, 1);
        p0.o.subscribe(n1, j2, j3);
    }
}

