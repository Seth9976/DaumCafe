package net.daum.android.cafe.v5.presentation.screen.otable.home.popular;

import U7.a;
import kotlin.L;

public final class s implements a {
    public final int b;
    public final String c;
    public final Object d;

    public s(Object object0, int v, String s) {
        this.b = v;
        this.d = object0;
        this.c = s;
        super();
    }

    @Override  // U7.a
    public final Object invoke() {
        String s = this.c;
        Object object0 = this.d;
        if(this.b != 0) {
            ((OtablePopularPostFragment)object0).o().requestUnblockProfile(s);
            return L.INSTANCE;
        }
        return net.daum.android.cafe.v5.presentation.screen.otable.home.popular.OtablePopularPostViewModel.fetchPopularPosts.1.invokeSuspend$lambda$1(((OtablePopularPostViewModel)object0), s);
    }
}

