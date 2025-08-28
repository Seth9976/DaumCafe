package net.daum.android.cafe.activity.articleview.article;

import androidx.fragment.app.O;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.activity.share.ShareType;
import net.daum.android.cafe.model.Article;
import net.daum.android.cafe.model.article.ArticleMeta;
import pb.c;
import qb.a;

public final class t implements c {
    public final ArticleViewFragment a;
    public final Article b;
    public final ArticleViewType c;
    public final ArticleMeta d;

    public t(ArticleViewFragment articleViewFragment0, ArticleMeta articleMeta0, ArticleViewType articleViewType0, Article article0) {
        super();
        this.a = articleViewFragment0;
        this.b = article0;
        this.c = articleViewType0;
        this.d = articleMeta0;
    }

    @Override  // pb.c
    public void shareArticleTo(ShareType shareType0) {
        A.checkNotNullParameter(shareType0, "shareType");
        O o0 = this.a.requireActivity();
        A.checkNotNullExpressionValue(o0, "requireActivity(...)");
        String s = this.d.getCategoryType();
        String s1 = this.d.getCategoryId();
        new a(o0, this.b, this.c, s, s1).selectPlatform(shareType0);
    }
}

