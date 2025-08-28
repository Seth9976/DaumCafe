package net.daum.android.cafe.activity.articleview.article.common;

import L1.n;
import net.daum.android.cafe.external.tiara.Layer;
import net.daum.android.cafe.external.tiara.Page;
import net.daum.android.cafe.external.tiara.Section;
import net.daum.android.cafe.external.tiara.t;
import net.daum.android.cafe.model.Board;

public final class l extends n {
    public final CafeArticleViewFragment b;

    public l(CafeArticleViewFragment cafeArticleViewFragment0) {
        this.b = cafeArticleViewFragment0;
        super();
    }

    @Override  // L1.n
    public void onPageSelected(int v) {
        CafeArticleViewFragment cafeArticleViewFragment0 = this.b;
        if(v != 1) {
            Board board0 = cafeArticleViewFragment0.n();
            t.click$default(Section.Companion.getSectionByBoard(board0), Page.article_view, Layer.swipe, null, null, null, 56, null);
        }
        CafeArticleViewFragment.access$getContentViewController(cafeArticleViewFragment0).clearContentView(v);
        cafeArticleViewFragment0.resetWhenPageChange();
        cafeArticleViewFragment0.o().loadArticleAt(v);
    }
}

