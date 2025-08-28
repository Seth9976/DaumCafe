package net.daum.android.cafe.activity.cafe.home.tabs.imagegrid;

import android.view.View;
import net.daum.android.cafe.T0;
import net.daum.android.cafe.external.tiara.Layer;
import net.daum.android.cafe.external.tiara.Page;
import net.daum.android.cafe.external.tiara.Section;
import net.daum.android.cafe.external.tiara.t;
import net.daum.android.cafe.model.Article;
import y9.a;

public final class d implements a {
    public final ImageGridArticleFragment a;

    public d(ImageGridArticleFragment imageGridArticleFragment0) {
        super();
        this.a = imageGridArticleFragment0;
    }

    @Override  // y9.a
    public void onClick(View view0, Article article0) {
        if(article0 == null) {
            return;
        }
        article0.setMode("S");
        Integer integer0 = view0 == null ? null : view0.getId();
        ImageGridArticleFragment imageGridArticleFragment0 = this.a;
        if(integer0 != null && ((int)integer0) == T0.item_image_grid_article_comment_count) {
            ImageGridArticleFragment.access$getActivityViewModel(imageGridArticleFragment0).onRequestGoComment(article0);
            t.click$default(Section.cafe, Page.img_article, Layer.comment_view_btn_4, null, null, null, 56, null);
            return;
        }
        ImageGridArticleFragment.access$getActivityViewModel(imageGridArticleFragment0).onRequestGoArticle(article0);
        t.click$default(Section.cafe, Page.img_article, Layer.article_title_2, null, null, null, 56, null);
    }
}

