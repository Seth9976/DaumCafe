package net.daum.android.cafe.activity.write.article;

import android.view.View.OnFocusChangeListener;
import android.view.View;

public final class p implements View.OnFocusChangeListener {
    public final CafeWriteArticleActivity b;

    public p(CafeWriteArticleActivity cafeWriteArticleActivity0) {
        super();
        this.b = cafeWriteArticleActivity0;
    }

    @Override  // android.view.View$OnFocusChangeListener
    public final void onFocusChange(View view0, boolean z) {
        this.b.n(z);
    }
}

