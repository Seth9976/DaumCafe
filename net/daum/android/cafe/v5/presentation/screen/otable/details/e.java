package net.daum.android.cafe.v5.presentation.screen.otable.details;

import U7.l;
import kotlin.L;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.e0;
import net.daum.android.cafe.favorite.FavoriteState;
import net.daum.android.cafe.v5.presentation.base.i;
import net.daum.android.cafe.v5.presentation.model.OcafeProfile;
import net.daum.android.cafe.v5.presentation.screen.otable.OcafeFavoriteViewModel;
import net.daum.android.cafe.v5.presentation.screen.otable.OtableViewModel;

public final class e implements l {
    public final int b;
    public final OtableDetailsFragment c;

    public e(OtableDetailsFragment otableDetailsFragment0, int v) {
        this.b = v;
        this.c = otableDetailsFragment0;
        super();
    }

    @Override  // U7.l
    public final Object invoke(Object object0) {
        OtableDetailsFragment otableDetailsFragment0 = this.c;
        if(this.b != 0) {
            A.checkNotNullParameter(((m)object0), "factory");
            return ((e0)(((m)object0))).create(otableDetailsFragment0.requireTableId());
        }
        A.checkNotNullParameter(((OcafeProfile)object0), "it");
        otableDetailsFragment0.getClass();
        ((OcafeFavoriteViewModel)otableDetailsFragment0.t.getValue(otableDetailsFragment0, OtableDetailsFragment.x[1])).toggleFavorite(((OtableViewModel)otableDetailsFragment0.r.getValue()).getTableId(), ((FavoriteState)((i)otableDetailsFragment0.n().getFavoriteStateLiveData()).getValue()), true);
        return L.INSTANCE;
    }
}

