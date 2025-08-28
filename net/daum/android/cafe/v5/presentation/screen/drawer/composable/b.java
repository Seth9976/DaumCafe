package net.daum.android.cafe.v5.presentation.screen.drawer.composable;

import U7.a;
import U7.l;
import kotlin.L;
import net.daum.android.cafe.v5.presentation.screen.drawer.j;

public final class b implements a {
    public final int b;
    public final Object c;

    public b(Object object0, int v) {
        this.b = v;
        this.c = object0;
        super();
    }

    @Override  // U7.a
    public final Object invoke() {
        if(this.b != 0) {
            ((l)this.c).invoke(j.INSTANCE);
            return L.INSTANCE;
        }
        return net.daum.android.cafe.v5.presentation.screen.drawer.composable.OcafeDrawerStateKt.rememberOcafeDrawerState.2.1.1.invokeSuspend$lambda$0(((net.daum.android.cafe.v5.presentation.screen.drawer.composable.a)this.c));
    }
}

