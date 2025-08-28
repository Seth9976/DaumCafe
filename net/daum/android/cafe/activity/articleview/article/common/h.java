package net.daum.android.cafe.activity.articleview.article.common;

import Id.b;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.activity.articleview.article.common.entity.ArticleBottomSheetMenuType;

public final class h implements b {
    public final CafeArticleViewFragment a;

    public h(CafeArticleViewFragment cafeArticleViewFragment0) {
        super();
        this.a = cafeArticleViewFragment0;
    }

    @Override  // Id.b
    public void onClickMenu(ArticleBottomSheetMenuType articleBottomSheetMenuType0) {
        A.checkNotNullParameter(articleBottomSheetMenuType0, "type");
        this.a.p().onArticleBottomSheetMenuClick(articleBottomSheetMenuType0);
    }
}

