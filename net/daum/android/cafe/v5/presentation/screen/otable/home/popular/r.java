package net.daum.android.cafe.v5.presentation.screen.otable.home.popular;

import U7.l;
import net.daum.android.cafe.v5.presentation.model.OtablePopularPosts;

public final class r implements l {
    public final int b;

    public r(int v) {
        this.b = v;
        super();
    }

    @Override  // U7.l
    public final Object invoke(Object object0) {
        return this.b != 0 ? net.daum.android.cafe.v5.presentation.screen.otable.home.popular.OtablePopularPostViewModel.fetchPopularPosts.1.invokeSuspend$lambda$2(((p)object0)) : Boolean.valueOf(net.daum.android.cafe.v5.presentation.screen.otable.home.popular.OtablePopularPostViewModel.fetchPopularPosts.1.invokeSuspend$lambda$1$lambda$0(((OtablePopularPosts)object0)));
    }
}

