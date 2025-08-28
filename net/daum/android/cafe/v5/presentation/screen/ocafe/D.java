package net.daum.android.cafe.v5.presentation.screen.ocafe;

import U7.l;
import Yb.g;
import android.content.Context;
import kotlin.L;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.favorite.FavoriteState;
import net.daum.android.cafe.favorite.FavoriteToggleType;
import net.daum.android.cafe.favorite.e;
import net.daum.android.cafe.favorite.k;
import net.daum.android.cafe.v5.presentation.model.OcafeProfile;
import net.daum.android.cafe.v5.presentation.screen.ocafe.main.composable.n;
import net.daum.android.cafe.v5.presentation.screen.ocafe.main.composable.u;
import net.daum.android.cafe.v5.presentation.screen.ocafe.main.composable.v;
import net.daum.android.cafe.v5.presentation.screen.ocafe.main.composable.x;
import net.daum.android.cafe.v5.presentation.screen.otable.OcafeFavoriteViewModel;

public final class d implements l {
    public final int b;
    public final Object c;
    public final Object d;

    public d(int v, Object object0, Object object1) {
        this.b = v;
        this.d = object0;
        this.c = object1;
        super();
    }

    public d(OcafeMainFragment ocafeMainFragment0, x x0, int v) {
        this.b = v;
        this.c = ocafeMainFragment0;
        this.d = x0;
        super();
    }

    @Override  // U7.l
    public final Object invoke(Object object0) {
        Object object1 = this.d;
        Object object2 = this.c;
        switch(this.b) {
            case 0: {
                A.checkNotNullParameter(((OcafeProfile)object0), "it");
                FavoriteState favoriteState0 = ((n)(((x)object1))).getFavoriteState();
                long v = ((n)(((x)object1))).getTableId();
                k k0 = new k(new e(favoriteState0, FavoriteToggleType.Favorite, v));
                Context context0 = ((OcafeMainFragment)object2).requireContext();
                A.checkNotNullExpressionValue(context0, "requireContext(...)");
                k0.checkThenAction(context0, new H(2, ((OcafeMainFragment)object2), ((x)object1)));
                return L.INSTANCE;
            }
            case 1: {
                A.checkNotNullParameter(((OcafeProfile)object0), "it");
                ((OcafeMainFragment)object2).q().toggleRecommendPost(((u)(((x)object1))).getLatestPost());
                return L.INSTANCE;
            }
            case 2: {
                A.checkNotNullParameter(((OcafeProfile)object0), "it");
                ((OcafeMainFragment)object2).getClass();
                ((OcafeFavoriteViewModel)((OcafeMainFragment)object2).w.getValue(((OcafeMainFragment)object2), OcafeMainFragment.C[1])).toggleNewPostAlim(((v)(((x)object1))).getTableId(), ((v)(((x)object1))).getFavoriteState());
                return L.INSTANCE;
            }
            default: {
                return OcafeUserStatusEventCollector.connectUserStatusEvent.2.invokeSuspend$lambda$1(((y)object1), ((net.daum.android.cafe.v5.data.repository.x)object2), ((g)object0));
            }
        }
    }
}

