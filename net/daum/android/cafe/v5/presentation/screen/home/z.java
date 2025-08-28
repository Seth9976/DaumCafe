package net.daum.android.cafe.v5.presentation.screen.home;

import U7.l;

public final class z implements l {
    public final int b;
    public final boolean c;

    public z(boolean z, int v) {
        this.b = v;
        this.c = z;
        super();
    }

    @Override  // U7.l
    public final Object invoke(Object object0) {
        return this.b == 0 ? net.daum.android.cafe.v5.presentation.screen.home.HomeViewModel.observeIsSettingBadge.1.1.invokeSuspend$lambda$0(this.c, ((s)object0)) : net.daum.android.cafe.v5.presentation.screen.home.HomeViewModel.updateShowSearchTooltip.1.invokeSuspend$lambda$0(this.c, ((s)object0));
    }
}

