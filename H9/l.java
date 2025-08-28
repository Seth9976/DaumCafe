package h9;

import android.view.View;
import kotlin.jvm.internal.A;
import l9.m;
import net.daum.android.cafe.activity.cafe.articlelist.read.d;
import net.daum.android.cafe.model.Article;

public final class l extends d {
    public final boolean c;

    public l(View view0, boolean z) {
        A.checkNotNullParameter(view0, "view");
        super(view0);
        this.c = z;
    }

    @Override  // net.daum.android.cafe.activity.cafe.articlelist.read.d
    public void bind(Article article0, int v) {
        A.checkNotNullParameter(article0, "article");
        super.bind(article0, v);
        m m0 = this.itemView instanceof m ? ((m)this.itemView) : null;
        if(m0 != null) {
            m0.setBoardInfo(this.c);
            m0.bind(article0);
        }
    }
}

