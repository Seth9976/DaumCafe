package net.daum.android.cafe.activity.cafe.articlelist;

import U7.a;
import kotlin.L;

public final class i implements a {
    public final int b;
    public final ArticleListFragment c;

    public i(ArticleListFragment articleListFragment0, int v) {
        this.b = v;
        this.c = articleListFragment0;
        super();
    }

    @Override  // U7.a
    public final Object invoke() {
        ArticleListFragment articleListFragment0 = this.c;
        if(this.b != 0) {
            articleListFragment0.m().requestRecentFolderUpdateDrawer();
            return L.INSTANCE;
        }
        articleListFragment0.n().loadMore();
        return L.INSTANCE;
    }
}

