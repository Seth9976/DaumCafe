package net.daum.android.cafe.activity.articleview.article;

import androidx.activity.G;

public final class p extends G {
    public final ArticleViewFragment a;

    public p(ArticleViewFragment articleViewFragment0) {
        this.a = articleViewFragment0;
        super(true);
    }

    @Override  // androidx.activity.G
    public void handleOnBackPressed() {
        ArticleViewFragment articleViewFragment0 = this.a;
        articleViewFragment0.m().hideKeyboard();
        if(articleViewFragment0.m().ifShowingThenHide()) {
            ArticleViewFragment.access$toggleWriteForm(articleViewFragment0, false);
            return;
        }
        articleViewFragment0.n().handleOnBackPressed();
    }
}

