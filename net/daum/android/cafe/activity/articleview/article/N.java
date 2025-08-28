package net.daum.android.cafe.activity.articleview.article;

import net.daum.android.cafe.activity.CafeBaseFragment;
import net.daum.android.cafe.external.tiara.Layer;

public final class n extends L1.n {
    public final ArticleViewFragment b;

    public n(ArticleViewFragment articleViewFragment0) {
        this.b = articleViewFragment0;
        super();
    }

    @Override  // L1.n
    public void onPageSelected(int v) {
        if(v != 1) {
            CafeBaseFragment.clickCode$default(this.b, Layer.swipe, null, null, null, 14, null);
        }
        this.b.o().clearContentView(v);
        this.b.n().loadArticleAt(v);
    }
}

