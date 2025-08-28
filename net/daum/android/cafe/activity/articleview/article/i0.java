package net.daum.android.cafe.activity.articleview.article;

import android.content.Context;
import androidx.activity.contextaware.d;
import net.daum.android.cafe.k;

public final class i0 implements d {
    public final ArticleViewActivity a;

    public i0(ArticleViewActivity articleViewActivity0) {
        super();
        this.a = articleViewActivity0;
    }

    @Override  // androidx.activity.contextaware.d
    public void onContextAvailable(Context context0) {
        ArticleViewActivity articleViewActivity0 = this.a;
        if(!articleViewActivity0.w) {
            articleViewActivity0.w = true;
            ((k)(((b)articleViewActivity0.generatedComponent()))).injectArticleViewActivity(articleViewActivity0);
        }
    }
}

