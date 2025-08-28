package net.daum.android.cafe.activity.articleview.article;

import android.os.Bundle;
import androidx.core.os.f;
import kotlin.Pair;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import kotlin.t;
import net.daum.android.cafe.model.article.ArticleMeta;

public final class j {
    public j(s s0) {
        super();
    }

    public final Bundle bundle(ArticleMeta articleMeta0, ArticleViewType articleViewType0) {
        A.checkNotNullParameter(articleMeta0, "articleMeta");
        A.checkNotNullParameter(articleViewType0, "viewType");
        return f.bundleOf(new Pair[]{t.to("ARTICLE_META", articleMeta0.setCurrentBoardType(articleViewType0.getBoardType())), t.to("VIEW_TYPE", articleViewType0)});
    }

    public final Bundle bundleForPopular(ArticleMeta articleMeta0) {
        A.checkNotNullParameter(articleMeta0, "articleMeta");
        return this.bundle(articleMeta0, ArticleViewType.POPULAR);
    }
}

