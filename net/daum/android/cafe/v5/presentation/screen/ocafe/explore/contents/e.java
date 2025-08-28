package net.daum.android.cafe.v5.presentation.screen.ocafe.explore.contents;

import U7.a;
import kotlin.L;

public final class e implements a {
    public final int b;
    public final l c;

    public e(l l0, int v) {
        this.b = v;
        this.c = l0;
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

