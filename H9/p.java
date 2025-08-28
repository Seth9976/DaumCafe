package h9;

import android.view.View;
import kotlin.jvm.internal.A;
import l9.e;
import net.daum.android.cafe.model.Article;

public final class p extends o {
    public static final int $stable = 8;
    public final boolean c;

    public p(View view0, boolean z) {
        A.checkNotNullParameter(view0, "view");
        super(view0);
        this.c = z;
    }

    @Override  // net.daum.android.cafe.activity.cafe.articlelist.read.d
    public void bind(Article article0, int v) {
        A.checkNotNullParameter(article0, "article");
        super.bind(article0, v);
        e e0 = this.itemView instanceof e ? ((e)this.itemView) : null;
        if(e0 != null) {
            e0.setBoardInfo(this.c);
            e0.bind(article0);
        }
    }
}

