package net.daum.android.cafe.activity.articleview.article.common;

import Bd.c;
import androidx.activity.G;
import kotlin.jvm.internal.A;

public final class k extends G {
    public final CafeArticleViewFragment a;

    public k(CafeArticleViewFragment cafeArticleViewFragment0) {
        this.a = cafeArticleViewFragment0;
        super(true);
    }

    @Override  // androidx.activity.G
    public void handleOnBackPressed() {
        CafeArticleViewFragment cafeArticleViewFragment0 = this.a;
        c c0 = cafeArticleViewFragment0.y;
        if(c0 == null) {
            A.throwUninitializedPropertyAccessException("commentWriter");
            c0 = null;
        }
        c0.hideKeyboard();
        if(!CafeArticleViewFragment.access$checkDismissForOnBackPressed(cafeArticleViewFragment0)) {
            cafeArticleViewFragment0.k();
        }
    }
}

