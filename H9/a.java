package h9;

import android.view.View;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.model.Article;

public final class a extends o {
    public static final int $stable = 8;

    public a(View view0) {
        A.checkNotNullParameter(view0, "view");
        super(view0);
    }

    @Override  // net.daum.android.cafe.activity.cafe.articlelist.read.d
    public void bind(Article article0, int v) {
        A.checkNotNullParameter(article0, "article");
        Hd.a a0 = this.itemView instanceof Hd.a ? ((Hd.a)this.itemView) : null;
        if(a0 != null) {
            a0.setBorder(v);
        }
    }
}

