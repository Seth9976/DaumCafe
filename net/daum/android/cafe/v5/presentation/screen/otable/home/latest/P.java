package net.daum.android.cafe.v5.presentation.screen.otable.home.latest;

import U7.a;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.v5.presentation.screen.composable.util.CafeScrollableState;

public final class p implements a {
    public final int b;
    public final Object c;

    public p(Object object0, int v) {
        this.b = v;
        this.c = object0;
        super();
    }

    @Override  // U7.a
    public final Object invoke() {
        Object object0 = this.c;
        if(this.b != 0) {
            return Boolean.valueOf(((CafeScrollableState)object0).isScrollToTop());
        }
        Object object1 = ((OtableLatestPostFragment)object0).requireParentFragment();
        A.checkNotNullExpressionValue(object1, "requireParentFragment(...)");
        return object1;
    }
}

