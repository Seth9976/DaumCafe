package net.daum.android.cafe.v5.presentation.screen.home;

import U7.a;
import kotlinx.coroutines.flow.h;
import net.daum.android.cafe.v5.presentation.model.home.HomeQuickIconsItem;

public final class w implements a {
    public final int b;
    public final HomeViewModel c;

    public w(HomeViewModel homeViewModel0, int v) {
        this.b = v;
        this.c = homeViewModel0;
        super();
    }

    @Override  // U7.a
    public final Object invoke() {
        if(this.b != 0) {
            return net.daum.android.cafe.v5.presentation.screen.home.HomeViewModel.fetchMore.1.invokeSuspend$lambda$0(this.c);
        }
        h h0 = this.c.t.invoke(true);
        net.daum.android.cafe.v5.presentation.screen.home.HomeViewModel.refreshQuickIcons.1.1 homeViewModel$refreshQuickIcons$1$10 = new net.daum.android.cafe.v5.presentation.screen.home.HomeViewModel.refreshQuickIcons.1.1(HomeQuickIconsItem.Companion);
        return this.c.mapData(h0, homeViewModel$refreshQuickIcons$1$10);
    }
}

