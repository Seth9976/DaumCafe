package net.daum.android.cafe.activity.cafe.home.adapter;

import android.view.View;
import h9.o;
import kotlin.jvm.internal.A;
import l9.b;
import net.daum.android.cafe.model.Article;

public final class a extends o {
    public a(View view0) {
        A.checkNotNullParameter(view0, "view");
        super(view0);
    }

    @Override  // net.daum.android.cafe.activity.cafe.articlelist.read.d
    public void bind(Article article0, int v) {
        A.checkNotNullParameter(article0, "article");
        super.bind(article0, v);
        b b0 = this.itemView instanceof b ? ((b)this.itemView) : null;
        if(b0 != null) {
            b0.bind(article0);
        }
    }
}

