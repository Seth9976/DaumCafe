package net.daum.android.cafe.activity.cafe.articlelist;

import Q8.c;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.model.Article;

public final class p implements c {
    public final ArticleListFragment b;

    public p(ArticleListFragment articleListFragment0) {
        super();
        this.b = articleListFragment0;
    }

    @Override  // Q8.c
    public void onDeleteSuccess(Article article0) {
        A.checkNotNullParameter(article0, "article");
        this.b.m().refreshWhenArticleRemove(article0);
    }
}

