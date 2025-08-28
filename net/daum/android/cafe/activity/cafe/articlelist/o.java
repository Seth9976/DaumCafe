package net.daum.android.cafe.activity.cafe.articlelist;

import W8.b;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.model.Article;

public final class o extends b {
    public final ArticleListFragment a;
    public final Article b;

    public o(ArticleListFragment articleListFragment0, Article article0) {
        this.a = articleListFragment0;
        this.b = article0;
        super();
    }

    @Override  // W8.b
    public void onSpamProcessSuccessed(Article article0) {
        A.checkNotNullParameter(article0, "spamArticle");
        ((r)this.a.F).onRemove(this.b);
    }
}

