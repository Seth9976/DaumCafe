package net.daum.android.cafe.v5.presentation.screen.otable;

import Qc.d;
import dagger.internal.e;
import h7.b;

public final class l implements b {
    public final e b;

    public l(e e0) {
        super();
        this.b = e0;
    }

    public static b create(e e0) {
        return new l(e0);
    }

    public static void injectFavoriteStateEventBus(OcafeFavoriteViewModel ocafeFavoriteViewModel0, d d0) {
        ocafeFavoriteViewModel0.favoriteStateEventBus = d0;
    }

    @Override  // h7.b
    public void injectMembers(Object object0) {
        this.injectMembers(((OcafeFavoriteViewModel)object0));
    }

    public void injectMembers(OcafeFavoriteViewModel ocafeFavoriteViewModel0) {
        l.injectFavoriteStateEventBus(ocafeFavoriteViewModel0, ((d)this.b.get()));
    }
}

