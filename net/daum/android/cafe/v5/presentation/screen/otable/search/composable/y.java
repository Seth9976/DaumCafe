package net.daum.android.cafe.v5.presentation.screen.otable.search.composable;

import U7.a;
import U7.l;
import kotlin.L;
import net.daum.android.cafe.v5.presentation.screen.otable.search.i;

public final class y implements a {
    public final int b;
    public final l c;
    public final i d;

    public y(l l0, i i0, int v) {
        this.b = v;
        this.c = l0;
        this.d = i0;
        super();
    }

    @Override  // U7.a
    public final Object invoke() {
        if(this.b != 0) {
            u u0 = new u(this.d.getSortOrder());
            this.c.invoke(u0);
            return L.INSTANCE;
        }
        t t0 = new t(this.d.getSearchRange());
        this.c.invoke(t0);
        return L.INSTANCE;
    }
}

