package net.daum.android.cafe.activity.cafe.articlelist;

import androidx.recyclerview.widget.c0;

public final class t extends c0 {
    public final ArticleListFragment a;

    public t(ArticleListFragment articleListFragment0) {
        this.a = articleListFragment0;
        super();
    }

    // 去混淆评级： 低(20)
    @Override  // androidx.recyclerview.widget.c0
    public int getSpanSize(int v) {
        return ArticleListFragment.access$isArticlePosition(this.a, v) ? 1 : 2;
    }
}

