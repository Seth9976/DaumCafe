package net.daum.android.cafe.v5.presentation.screen.drawer;

import U7.a;
import U7.l;
import kotlin.L;

public final class y implements a {
    public final int b;
    public final l c;

    public y(l l0, int v) {
        this.b = v;
        this.c = l0;
        super();
    }

    @Override  // U7.a
    public final Object invoke() {
        if(this.b != 0) {
            this.c.invoke(h.INSTANCE);
            return L.INSTANCE;
        }
        this.c.invoke(d.INSTANCE);
        return L.INSTANCE;
    }
}

