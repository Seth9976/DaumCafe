package h9;

import android.view.View;
import kotlin.jvm.internal.A;
import l9.k;
import net.daum.android.cafe.activity.cafe.articlelist.read.d;
import net.daum.android.cafe.model.Article;

public final class j extends d {
    public final boolean c;

    public j(View view0, boolean z) {
        A.checkNotNullParameter(view0, "view");
        super(view0);
        this.c = z;
    }

    @Override  // net.daum.android.cafe.activity.cafe.articlelist.read.d
    public void bind(Article article0, int v) {
        A.checkNotNullParameter(article0, "article");
        super.bind(article0, v);
        k k0 = this.itemView instanceof k ? ((k)this.itemView) : null;
        if(k0 != null) {
            k0.setBoardInfo(this.c);
            k0.bind(article0);
        }
    }
}

