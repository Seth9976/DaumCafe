package net.daum.android.cafe.activity.articleview.article;

import android.view.View.OnClickListener;
import android.view.View;
import net.daum.android.cafe.T0;

public final class g implements View.OnClickListener {
    public final ArticleViewFragment b;

    public g(ArticleViewFragment articleViewFragment0) {
        super();
        this.b = articleViewFragment0;
    }

    @Override  // android.view.View$OnClickListener
    public final void onClick(View view0) {
        int v = view0.getId();
        ArticleViewFragment articleViewFragment0 = this.b;
        if(v == T0.error_layout_button_retry) {
            ArticleViewModel.loadArticle$default(articleViewFragment0.n(), false, 1, null);
            return;
        }
        if(v == T0.error_layout_button_back) {
            articleViewFragment0.j();
        }
    }
}

