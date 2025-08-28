package net.daum.android.cafe.v5.presentation.screen.ocafe.explore;

import U7.l;
import android.content.Context;
import kotlin.L;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.favorite.FavoriteState;
import net.daum.android.cafe.favorite.FavoriteToggleType;
import net.daum.android.cafe.favorite.e;
import net.daum.android.cafe.favorite.k;
import net.daum.android.cafe.v5.presentation.model.OcafeProfile;
import net.daum.android.cafe.v5.presentation.screen.drawer.q;

public final class h implements l {
    public final int b;
    public final OcafeTableExploreFragment c;
    public final long d;
    public final FavoriteState e;

    public h(FavoriteState favoriteState0, long v, OcafeTableExploreFragment ocafeTableExploreFragment0) {
        this.b = 0;
        super();
        this.e = favoriteState0;
        this.d = v;
        this.c = ocafeTableExploreFragment0;
    }

    public h(OcafeTableExploreFragment ocafeTableExploreFragment0, long v, FavoriteState favoriteState0) {
        this.b = 1;
        super();
        this.c = ocafeTableExploreFragment0;
        this.d = v;
        this.e = favoriteState0;
    }

    @Override  // U7.l
    public final Object invoke(Object object0) {
        if(this.b != 0) {
            A.checkNotNullParameter(((OcafeProfile)object0), "it");
            this.c.p().toggleNewPostAlim(this.d, this.e);
            return L.INSTANCE;
        }
        A.checkNotNullParameter(((OcafeProfile)object0), "it");
        k k0 = new k(new e(this.e, FavoriteToggleType.Favorite, this.d));
        Context context0 = this.c.requireContext();
        A.checkNotNullExpressionValue(context0, "requireContext(...)");
        k0.checkThenAction(context0, new q(this.c, this.d, this.e, 1));
        return L.INSTANCE;
    }
}

