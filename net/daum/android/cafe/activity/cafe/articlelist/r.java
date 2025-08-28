package net.daum.android.cafe.activity.cafe.articlelist;

import kotlin.jvm.internal.A;
import net.daum.android.cafe.model.Article;
import y9.c;

public final class r implements c {
    public final ArticleListFragment a;

    public r(ArticleListFragment articleListFragment0) {
        super();
        this.a = articleListFragment0;
    }

    @Override  // y9.c
    public void onRemove(Article article0) {
        A.checkNotNullParameter(article0, "article");
        ArticleListFragment articleListFragment0 = this.a;
        if(article0.getNotice()) {
            articleListFragment0.n().loadInit();
            return;
        }
        articleListFragment0.n().removeItem(article0);
    }
}

