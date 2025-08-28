package net.daum.android.cafe.v5.presentation.screen.drawer.composable;

import U7.l;
import kotlin.L;
import net.daum.android.cafe.v5.presentation.screen.drawer.g;

public final class e implements l {
    public final l b;

    public e(l l0) {
        super();
        this.b = l0;
    }

    @Override  // U7.l
    public Object invoke(Object object0) {
        this.invoke(((Number)object0).longValue());
        return L.INSTANCE;
    }

    public final void invoke(long v) {
        g g0 = new g(v);
        this.b.invoke(g0);
    }
}

