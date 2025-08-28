package h9;

import android.view.View;
import kotlin.jvm.internal.A;
import l9.h;
import net.daum.android.cafe.model.Article;
import net.daum.android.cafe.model.Member;

public final class s extends o {
    public static final int $stable = 8;
    public final Member c;
    public final boolean d;

    public s(View view0, Member member0, boolean z) {
        A.checkNotNullParameter(view0, "view");
        super(view0);
        this.c = member0;
        this.d = z;
    }

    @Override  // net.daum.android.cafe.activity.cafe.articlelist.read.d
    public void bind(Article article0, int v) {
        A.checkNotNullParameter(article0, "article");
        super.bind(article0, v);
        h h0 = this.itemView instanceof h ? ((h)this.itemView) : null;
        if(h0 != null) {
            h0.setArticleInfo(this.c, this.d, article0.getUserid(), article0.getHidden());
            h0.bind(article0);
        }
    }
}

