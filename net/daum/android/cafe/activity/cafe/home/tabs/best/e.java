package net.daum.android.cafe.activity.cafe.home.tabs.best;

import android.view.View;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.T0;
import net.daum.android.cafe.external.tiara.Layer;
import net.daum.android.cafe.external.tiara.Page;
import net.daum.android.cafe.external.tiara.Section;
import net.daum.android.cafe.external.tiara.t;
import net.daum.android.cafe.model.Article;
import y9.a;

public final class e implements a {
    public final BestArticleFragment a;

    public e(BestArticleFragment bestArticleFragment0) {
        super();
        this.a = bestArticleFragment0;
    }

    @Override  // y9.a
    public void onClick(View view0, Article article0) {
        if(article0 == null) {
            return;
        }
        A.checkNotNull(view0);
        int v = view0.getId();
        BestArticleFragment bestArticleFragment0 = this.a;
        if(v == T0.item_article_commentbutton) {
            BestArticleFragment.access$getActivityViewModel(bestArticleFragment0).onRequestGoComment(article0);
            t.click$default(Section.cafe, Page.hot_article_2, Layer.comment_view_btn_4, null, null, null, 56, null);
            return;
        }
        BestArticleFragment.access$getActivityViewModel(bestArticleFragment0).onRequestGoArticle(article0);
        t.click$default(Section.cafe, Page.hot_article_2, Layer.hot_article_title, null, null, null, 56, null);
    }
}

