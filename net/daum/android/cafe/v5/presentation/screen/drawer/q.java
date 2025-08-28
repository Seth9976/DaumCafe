package net.daum.android.cafe.v5.presentation.screen.drawer;

import U7.a;
import kotlin.L;
import net.daum.android.cafe.favorite.FavoriteState;
import net.daum.android.cafe.v5.presentation.base.CafeNewBaseFragment;
import net.daum.android.cafe.v5.presentation.screen.ocafe.explore.OcafeTableExploreFragment;
import net.daum.android.cafe.v5.presentation.screen.otable.OcafeFavoriteViewModel;
import net.daum.android.cafe.v5.presentation.screen.otable.home.OtableHomeFragment;

public final class q implements a {
    public final int b;
    public final long c;
    public final FavoriteState d;
    public final CafeNewBaseFragment e;

    public q(CafeNewBaseFragment cafeNewBaseFragment0, long v, FavoriteState favoriteState0, int v1) {
        this.b = v1;
        this.e = cafeNewBaseFragment0;
        this.c = v;
        this.d = favoriteState0;
        super();
    }

    @Override  // U7.a
    public final Object invoke() {
        CafeNewBaseFragment cafeNewBaseFragment0 = this.e;
        switch(this.b) {
            case 0: {
                ((OcafeDrawerFragment)cafeNewBaseFragment0).getClass();
                OcafeFavoriteViewModel.toggleFavorite$default(((OcafeFavoriteViewModel)((OcafeDrawerFragment)cafeNewBaseFragment0).w.getValue(((OcafeDrawerFragment)cafeNewBaseFragment0), OcafeDrawerFragment.A[1])), this.c, this.d, false, 4, null);
                return L.INSTANCE;
            }
            case 1: {
                OcafeFavoriteViewModel.toggleFavorite$default(((OcafeTableExploreFragment)cafeNewBaseFragment0).p(), this.c, this.d, false, 4, null);
                return L.INSTANCE;
            }
            default: {
                ((OtableHomeFragment)cafeNewBaseFragment0).getClass();
                OcafeFavoriteViewModel.toggleFavorite$default(((OcafeFavoriteViewModel)((OtableHomeFragment)cafeNewBaseFragment0).s.getValue(((OtableHomeFragment)cafeNewBaseFragment0), OtableHomeFragment.y[0])), this.c, this.d, false, 4, null);
                return L.INSTANCE;
            }
        }
    }
}

