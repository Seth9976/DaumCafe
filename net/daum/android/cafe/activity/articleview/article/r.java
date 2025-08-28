package net.daum.android.cafe.activity.articleview.article;

import W8.b;

public final class r extends b {
    public final ArticleViewFragment a;

    public r(ArticleViewFragment articleViewFragment0) {
        this.a = articleViewFragment0;
        super();
    }

    @Override  // W8.b
    public void updateViewMode() {
        this.a.n().toggleNightMode();
    }
}

