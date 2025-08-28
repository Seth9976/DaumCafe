package net.daum.android.cafe.activity.cafe.articlelist;

import G1.p;

public final class j implements Runnable {
    public final ArticleListFragment b;

    public j(ArticleListFragment articleListFragment0) {
        super();
        this.b = articleListFragment0;
    }

    @Override
    public final void run() {
        p p0 = this.b.z;
        if(p0 != null) {
            p0.setRefreshing(false);
        }
    }
}

