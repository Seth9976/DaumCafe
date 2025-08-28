package net.daum.android.cafe.v5.presentation.screen.ocafe.explore;

import dagger.internal.e;
import h7.b;
import net.daum.android.cafe.v5.presentation.screen.otable.OcafeFavoriteEventHandler;

public final class g implements b {
    public final e b;

    public g(e e0) {
        super();
        this.b = e0;
    }

    public static b create(e e0) {
        return new g(e0);
    }

    @Override  // h7.b
    public void injectMembers(Object object0) {
        this.injectMembers(((OcafeTableExploreActivity)object0));
    }

    public void injectMembers(OcafeTableExploreActivity ocafeTableExploreActivity0) {
        g.injectOcafeFavoriteEventHandler(ocafeTableExploreActivity0, ((OcafeFavoriteEventHandler)this.b.get()));
    }

    public static void injectOcafeFavoriteEventHandler(OcafeTableExploreActivity ocafeTableExploreActivity0, OcafeFavoriteEventHandler ocafeFavoriteEventHandler0) {
        ocafeTableExploreActivity0.ocafeFavoriteEventHandler = ocafeFavoriteEventHandler0;
    }
}

