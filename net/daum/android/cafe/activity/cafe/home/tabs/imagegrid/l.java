package net.daum.android.cafe.activity.cafe.home.tabs.imagegrid;

import U7.a;
import kotlin.L;

public final class l implements a {
    public final int b;
    public final A9.a c;
    public final m d;

    public l(A9.a a0, m m0, int v) {
        this.b = v;
        this.c = a0;
        this.d = m0;
        super();
    }

    @Override  // U7.a
    public final Object invoke() {
        if(this.b != 0) {
            this.c.onClick(this.d.b.itemImageGridArticle);
            return L.INSTANCE;
        }
        this.c.onClick(this.d.b.itemImageGridArticleCommentCount);
        return L.INSTANCE;
    }
}

