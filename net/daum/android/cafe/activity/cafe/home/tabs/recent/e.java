package net.daum.android.cafe.activity.cafe.home.tabs.recent;

import android.view.View;
import net.daum.android.cafe.T0;
import net.daum.android.cafe.external.tiara.Layer;
import net.daum.android.cafe.external.tiara.Page;
import net.daum.android.cafe.external.tiara.Section;
import net.daum.android.cafe.external.tiara.t;
import net.daum.android.cafe.model.Article;
import y9.a;

public final class e implements a {
    public final RecentArticleFragment a;

    public e(RecentArticleFragment recentArticleFragment0) {
        super();
        this.a = recentArticleFragment0;
    }

    @Override  // y9.a
    public void onClick(View view0, Article article0) {
        if(article0 == null) {
            return;
        }
        Integer integer0 = view0 == null ? null : view0.getId();
        RecentArticleFragment recentArticleFragment0 = this.a;
        if(integer0 != null && ((int)integer0) == T0.item_article_commentbutton) {
            RecentArticleFragment.access$getActivityViewModel(recentArticleFragment0).onRequestGoComment(article0);
            t.click$default(Section.cafe, Page.all_article, Layer.comment_view_btn_4, null, null, null, 56, null);
            return;
        }
        RecentArticleFragment.access$getActivityViewModel(recentArticleFragment0).onRequestGoArticle(article0);
        t.click$default(Section.cafe, Page.all_article, Layer.all_article_title, null, null, null, 56, null);
    }
}

