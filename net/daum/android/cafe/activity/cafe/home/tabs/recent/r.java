package net.daum.android.cafe.activity.cafe.home.tabs.recent;

import android.view.View;
import kotlin.jvm.internal.A;
import l9.c;
import net.daum.android.cafe.activity.cafe.articlelist.read.d;
import net.daum.android.cafe.model.Article;

public final class r extends d {
    public r(View view0) {
        A.checkNotNullParameter(view0, "view");
        super(view0);
    }

    @Override  // net.daum.android.cafe.activity.cafe.articlelist.read.d
    public void bind(Article article0, int v) {
        A.checkNotNullParameter(article0, "article");
        c c0 = this.itemView instanceof c ? ((c)this.itemView) : null;
        if(c0 != null) {
            super.bind(article0, v);
            c0.bind(article0);
        }
    }
}

