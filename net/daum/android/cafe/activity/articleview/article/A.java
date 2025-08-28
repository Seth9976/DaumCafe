package net.daum.android.cafe.activity.articleview.article;

import android.content.Context;
import android.content.Intent;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import net.daum.android.cafe.model.article.ArticleMeta;

public final class a {
    public a(s s0) {
        super();
    }

    public final Intent newIntent(Context context0, ArticleMeta articleMeta0, ArticleViewType articleViewType0) {
        A.checkNotNullParameter(context0, "context");
        A.checkNotNullParameter(articleMeta0, "articleMeta");
        A.checkNotNullParameter(articleViewType0, "viewType");
        Intent intent0 = new Intent(context0, ArticleViewActivity.class);
        intent0.putExtra("ARTICLE_META", articleMeta0.setCurrentBoardType(articleViewType0.getBoardType()));
        intent0.putExtra("VIEW_TYPE", articleViewType0);
        return intent0;
    }

    public final Intent newIntentForCafeFavoriteArticle(Context context0, ArticleMeta articleMeta0) {
        A.checkNotNullParameter(context0, "context");
        A.checkNotNullParameter(articleMeta0, "articleMeta");
        return this.newIntent(context0, articleMeta0, ArticleViewType.CAFE_FAVORITE_ARTICLE);
    }

    public final Intent newIntentForOldSearch(Context context0, ArticleMeta articleMeta0, String s) {
        A.checkNotNullParameter(context0, "context");
        A.checkNotNullParameter(articleMeta0, "articleMeta");
        A.checkNotNullParameter(s, "grpId");
        Intent intent0 = this.newIntent(context0, articleMeta0, ArticleViewType.OPEN_SEARCH);
        intent0.putExtra("GRPID", s);
        return intent0;
    }

    public final Intent newIntentForPopular(Context context0, ArticleMeta articleMeta0) {
        A.checkNotNullParameter(context0, "context");
        A.checkNotNullParameter(articleMeta0, "articleMeta");
        return this.newIntent(context0, articleMeta0, ArticleViewType.POPULAR);
    }

    public final Intent newIntentForSearch(Context context0, ArticleMeta articleMeta0) {
        A.checkNotNullParameter(context0, "context");
        A.checkNotNullParameter(articleMeta0, "articleMeta");
        return this.newIntent(context0, articleMeta0, ArticleViewType.OPEN_SEARCH);
    }
}

