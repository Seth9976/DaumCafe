package net.daum.android.cafe.activity.articleview.article;

import Dd.b;

public final class o implements b {
    public final ArticleViewFragment a;

    public o(ArticleViewFragment articleViewFragment0) {
        super();
        this.a = articleViewFragment0;
    }

    @Override  // Dd.b
    public void onHide() {
        this.a.n().setBottomTabBarVisible(true);
        ArticleViewFragment.access$setOrientationFullUser(this.a);
    }

    @Override  // Dd.b
    public void onShow() {
        this.a.n().setBottomTabBarVisible(false);
        ArticleViewFragment.access$setOrientationToPrev(this.a);
    }
}

