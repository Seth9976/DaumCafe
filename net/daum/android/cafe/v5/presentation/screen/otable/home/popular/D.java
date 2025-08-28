package net.daum.android.cafe.v5.presentation.screen.otable.home.popular;

import U7.a;
import kotlin.L;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.v5.presentation.screen.composable.util.CafeScrollableState;

public final class d implements a {
    public final int b;
    public final Object c;

    public d(Object object0, int v) {
        this.b = v;
        this.c = object0;
        super();
    }

    @Override  // U7.a
    public final Object invoke() {
        Object object0 = this.c;
        switch(this.b) {
            case 0: {
                Object object1 = ((OtablePopularPostFragment)object0).requireParentFragment();
                A.checkNotNullExpressionValue(object1, "requireParentFragment(...)");
                return object1;
            }
            case 1: {
                ((OtablePopularPostFragment)object0).o().fetchPopularPosts(false);
                return L.INSTANCE;
            }
            default: {
                return Boolean.valueOf(((CafeScrollableState)object0).isScrollToTop());
            }
        }
    }
}

