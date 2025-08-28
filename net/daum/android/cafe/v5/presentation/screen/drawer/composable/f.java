package net.daum.android.cafe.v5.presentation.screen.drawer.composable;

import U7.l;
import U7.p;
import kotlin.L;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.favorite.FavoriteState;
import net.daum.android.cafe.v5.presentation.screen.drawer.k;

public final class f implements p {
    public final l b;

    public f(l l0) {
        super();
        this.b = l0;
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        this.invoke(((Number)object0).longValue(), ((FavoriteState)object1));
        return L.INSTANCE;
    }

    public final void invoke(long v, FavoriteState favoriteState0) {
        A.checkNotNullParameter(favoriteState0, "state");
        k k0 = new k(v, favoriteState0);
        this.b.invoke(k0);
    }
}

