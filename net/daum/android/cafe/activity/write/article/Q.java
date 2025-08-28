package net.daum.android.cafe.activity.write.article;

import android.view.View.OnClickListener;
import android.view.View;

public final class q implements View.OnClickListener {
    public final int b;
    public final CafeWriteArticleActivity c;

    public q(CafeWriteArticleActivity cafeWriteArticleActivity0, int v) {
        this.b = v;
        this.c = cafeWriteArticleActivity0;
        super();
    }

    @Override  // android.view.View$OnClickListener
    public final void onClick(View view0) {
        CafeWriteArticleActivity cafeWriteArticleActivity0 = this.c;
        if(this.b != 0) {
            cafeWriteArticleActivity0.r();
            return;
        }
        cafeWriteArticleActivity0.l().setSubjectBold(!view0.isSelected());
    }
}

