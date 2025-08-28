package net.daum.android.cafe.v5.presentation.screen.ocafe.explore.contents;

import U7.a;
import kotlin.L;

public final class q implements a {
    public final int b;
    public final s c;

    public q(s s0, int v) {
        this.b = v;
        this.c = s0;
        super();
    }

    @Override  // U7.a
    public final Object invoke() {
        if(this.b != 0) {
            this.c.loadMore();
            return L.INSTANCE;
        }
        this.c.refresh();
        return L.INSTANCE;
    }
}

