package net.daum.android.cafe.activity.cafe.home.tabs.recent;

import U7.a;
import kotlin.L;
import kotlin.jvm.internal.A;

public final class c implements a {
    public final int b;
    public final RecentArticleFragment c;

    public c(RecentArticleFragment recentArticleFragment0, int v) {
        this.b = v;
        this.c = recentArticleFragment0;
        super();
    }

    @Override  // U7.a
    public final Object invoke() {
        if(this.b != 0) {
            this.c.n().loadNextPage();
            return L.INSTANCE;
        }
        Object object0 = this.c.requireParentFragment();
        A.checkNotNullExpressionValue(object0, "requireParentFragment(...)");
        return object0;
    }
}

