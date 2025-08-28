package h9;

import android.view.View;
import kotlin.jvm.internal.A;
import l9.a;
import net.daum.android.cafe.model.Article;

public final class d extends o {
    public static final int $stable = 8;

    public d(View view0) {
        A.checkNotNullParameter(view0, "view");
        super(view0);
    }

    @Override  // net.daum.android.cafe.activity.cafe.articlelist.read.d
    public void bind(Article article0, int v) {
        A.checkNotNullParameter(article0, "article");
        a a0 = this.itemView instanceof a ? ((a)this.itemView) : null;
        if(a0 != null) {
            a0.bind(article0);
        }
    }
}

