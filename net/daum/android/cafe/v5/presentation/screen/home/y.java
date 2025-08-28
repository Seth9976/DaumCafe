package net.daum.android.cafe.v5.presentation.screen.home;

import U7.l;
import net.daum.android.cafe.v5.presentation.model.home.HomeItems.Refresh;

public final class y implements l {
    public final int b;

    public y(int v) {
        this.b = v;
        super();
    }

    @Override  // U7.l
    public final Object invoke(Object object0) {
        switch(this.b) {
            case 0: {
                return Boolean.valueOf(net.daum.android.cafe.v5.presentation.screen.home.HomeViewModel.fetch.1.invokeSuspend$lambda$1$lambda$0(((Refresh)object0)));
            }
            case 1: {
                return net.daum.android.cafe.v5.presentation.screen.home.HomeViewModel.fetch.1.invokeSuspend$lambda$2(((s)object0));
            }
            default: {
                return net.daum.android.cafe.v5.presentation.screen.home.HomeViewModel.fetchMore.1.invokeSuspend$lambda$1(((s)object0));
            }
        }
    }
}

