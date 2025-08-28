package net.daum.android.cafe.activity.cafe.articlelist;

import G1.o;

public final class f implements o {
    public final ArticleListFragment b;

    public f(ArticleListFragment articleListFragment0) {
        super();
        this.b = articleListFragment0;
    }

    @Override  // G1.o
    public final void onRefresh() {
        this.b.E.onRequestRefresh();
    }
}

