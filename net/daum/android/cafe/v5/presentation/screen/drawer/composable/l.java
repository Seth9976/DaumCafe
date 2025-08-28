package net.daum.android.cafe.v5.presentation.screen.drawer.composable;

import U7.p;
import kotlin.L;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.favorite.FavoriteState;
import net.daum.android.cafe.v5.presentation.screen.drawer.k;
import net.daum.android.cafe.v5.presentation.screen.drawer.m;

public final class l implements p {
    public final int b;
    public final U7.l c;

    public l(U7.l l0, int v) {
        this.b = v;
        this.c = l0;
        super();
    }

    @Override  // U7.p
    public final Object invoke(Object object0, Object object1) {
        if(this.b != 0) {
            A.checkNotNullParameter(((FavoriteState)object1), "state");
            m m0 = new m(((long)(((Long)object0))), ((FavoriteState)object1));
            this.c.invoke(m0);
            return L.INSTANCE;
        }
        A.checkNotNullParameter(((FavoriteState)object1), "state");
        k k0 = new k(((long)(((Long)object0))), ((FavoriteState)object1));
        this.c.invoke(k0);
        return L.INSTANCE;
    }
}

