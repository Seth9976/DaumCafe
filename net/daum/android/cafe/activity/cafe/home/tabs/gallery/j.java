package net.daum.android.cafe.activity.cafe.home.tabs.gallery;

import android.view.View;
import net.daum.android.cafe.external.tiara.Layer;
import net.daum.android.cafe.external.tiara.Page;
import net.daum.android.cafe.external.tiara.Section;
import net.daum.android.cafe.external.tiara.t;
import net.daum.android.cafe.model.Article;
import y9.a;

public final class j implements a {
    public final PhotoGalleryFragment a;

    public j(PhotoGalleryFragment photoGalleryFragment0) {
        super();
        this.a = photoGalleryFragment0;
    }

    @Override  // y9.a
    public void onClick(View view0, Article article0) {
        if(article0 == null) {
            return;
        }
        article0.setMode("S");
        PhotoGalleryFragment.access$getActivityViewModel(this.a).onRequestGoArticle(article0);
        t.click$default(Section.cafe, Page.img_article, Layer.article_title_2, null, null, null, 56, null);
    }
}

