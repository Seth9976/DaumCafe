package net.daum.android.cafe.v5.presentation.screen.drawer;

import U7.a;
import kotlin.L;
import kotlinx.coroutines.flow.j;

public final class x implements a {
    public final int b;
    public final Object c;

    public x(Object object0, int v) {
        this.b = v;
        this.c = object0;
        super();
    }

    @Override  // U7.a
    public final Object invoke() {
        switch(this.b) {
            case 0: {
                ((net.daum.android.cafe.v5.presentation.screen.drawer.composable.a)this.c).clearFocus();
                return L.INSTANCE;
            }
            case 1: {
                ((net.daum.android.cafe.v5.presentation.screen.drawer.composable.a)this.c).clearQuery();
                return L.INSTANCE;
            }
            default: {
                return j.catch(((OcafeDrawerViewModel)this.c).s.invoke(), new net.daum.android.cafe.v5.presentation.screen.drawer.OcafeDrawerViewModel.1.1(((OcafeDrawerViewModel)this.c), null));
            }
        }
    }
}

