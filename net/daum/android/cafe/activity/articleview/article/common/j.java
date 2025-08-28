package net.daum.android.cafe.activity.articleview.article.common;

import Dd.b;

public final class j implements b {
    public final CafeArticleViewFragment a;

    public j(CafeArticleViewFragment cafeArticleViewFragment0) {
        super();
        this.a = cafeArticleViewFragment0;
    }

    @Override  // Dd.b
    public void onHide() {
        CafeArticleViewFragment.access$setOrientationFullUser(this.a);
    }

    @Override  // Dd.b
    public void onShow() {
        this.a.r();
    }
}

