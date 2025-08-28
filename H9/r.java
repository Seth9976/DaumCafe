package h9;

import android.view.View;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.activity.cafe.home.tabs.imagegrid.m;
import net.daum.android.cafe.model.Article;

public final class r extends o {
    public static final int $stable = 8;

    public r(View view0) {
        A.checkNotNullParameter(view0, "view");
        super(view0);
    }

    @Override  // net.daum.android.cafe.activity.cafe.articlelist.read.d
    public void bind(Article article0, int v) {
        A.checkNotNullParameter(article0, "article");
        super.bind(article0, v);
        m m0 = this.itemView instanceof m ? ((m)this.itemView) : null;
        if(m0 != null) {
            m0.bind(v, article0);
        }
    }

    @Override  // h9.o
    public void clear() {
        m m0 = this.itemView instanceof m ? ((m)this.itemView) : null;
        if(m0 != null) {
            m0.bindClear();
        }
    }
}

