package Jd;

import Ib.j3;
import android.view.LayoutInflater;
import android.view.View;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import net.daum.android.cafe.favorite.FavoriteState;

public final class c {
    public c(s s0) {
        super();
    }

    public final d create(View view0, FavoriteState favoriteState0) {
        A.checkNotNullParameter(view0, "view");
        A.checkNotNullParameter(favoriteState0, "state");
        j3 j30 = j3.inflate(LayoutInflater.from(view0.getContext()));
        A.checkNotNullExpressionValue(j30, "inflate(...)");
        return new d(j30, view0, favoriteState0, null);
    }
}

