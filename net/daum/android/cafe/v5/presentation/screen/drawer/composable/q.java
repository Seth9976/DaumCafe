package net.daum.android.cafe.v5.presentation.screen.drawer.composable;

import U7.a;
import U7.p;
import net.daum.android.cafe.favorite.FavoriteState;
import net.daum.android.cafe.v5.presentation.model.SideMenuTableInfo;

public final class q implements a {
    public final int b;
    public final p c;
    public final SideMenuTableInfo d;

    public q(p p0, SideMenuTableInfo sideMenuTableInfo0, int v) {
        this.b = v;
        this.c = p0;
        this.d = sideMenuTableInfo0;
        super();
    }

    @Override  // U7.a
    public final Object invoke() {
        if(this.b != 0) {
            Long long0 = this.d.getTableId();
            FavoriteState favoriteState0 = this.d.getFavoriteState();
            this.c.invoke(long0, favoriteState0);
            return true;
        }
        Long long1 = this.d.getTableId();
        FavoriteState favoriteState1 = this.d.getFavoriteState();
        this.c.invoke(long1, favoriteState1);
        return true;
    }
}

