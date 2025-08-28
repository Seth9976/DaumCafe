package net.daum.android.cafe.v5.presentation.screen.otable.home;

import U7.p;
import android.os.Bundle;
import kotlin.L;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.extension.y;
import net.daum.android.cafe.favorite.FavoriteState;
import net.daum.android.cafe.v5.presentation.model.OtableHome;

public final class g implements p {
    public final int b;
    public final OtableHomeFragment c;

    public g(OtableHomeFragment otableHomeFragment0, int v) {
        this.b = v;
        this.c = otableHomeFragment0;
        super();
    }

    @Override  // U7.p
    public final Object invoke(Object object0, Object object1) {
        OtableHomeFragment otableHomeFragment0 = this.c;
        switch(this.b) {
            case 0: {
                A.checkNotNullParameter(((String)object0), "<unused var>");
                A.checkNotNullParameter(((Bundle)object1), "bundle");
                OtableHome otableHome0 = (OtableHome)y.getParcelableCompat(((Bundle)object1), "TABLE_HOME", OtableHome.class);
                if(otableHome0 != null) {
                    otableHomeFragment0.n().setOtableHome(otableHome0);
                }
                FavoriteState favoriteState0 = (FavoriteState)y.getParcelableCompat(((Bundle)object1), "IS_FAVORITE", FavoriteState.class);
                otableHomeFragment0.p().setFavoriteState(favoriteState0);
                return L.INSTANCE;
            }
            case 1: {
                A.checkNotNullParameter(((String)object0), "<unused var>");
                A.checkNotNullParameter(((Bundle)object1), "bundle");
                if(((Bundle)object1).getBoolean("IS_MODIFIED")) {
                    otableHomeFragment0.n().fetchOtableDetails();
                }
                return L.INSTANCE;
            }
            default: {
                A.checkNotNullParameter(((String)object0), "<unused var>");
                A.checkNotNullParameter(((Bundle)object1), "bundle");
                if(((Bundle)object1).getBoolean("IS_DELETED")) {
                    otableHomeFragment0.p().refreshLatestPostList();
                }
                return L.INSTANCE;
            }
        }
    }
}

