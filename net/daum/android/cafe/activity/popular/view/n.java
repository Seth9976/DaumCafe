package net.daum.android.cafe.activity.popular.view;

import U7.a;
import kotlin.L;
import kotlin.jvm.internal.A;

public final class n implements a {
    public final int b;
    public final PopularListFragment c;

    public n(PopularListFragment popularListFragment0, int v) {
        this.b = v;
        this.c = popularListFragment0;
        super();
    }

    @Override  // U7.a
    public final Object invoke() {
        PopularListFragment popularListFragment0 = this.c;
        if(this.b != 0) {
            popularListFragment0.m();
            return L.INSTANCE;
        }
        Object object0 = popularListFragment0.requireParentFragment();
        A.checkNotNullExpressionValue(object0, "requireParentFragment(...)");
        return object0;
    }
}

