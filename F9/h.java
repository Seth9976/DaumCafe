package F9;

import android.view.View.OnClickListener;
import android.view.View;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.model.Article;

public final class h extends m {
    public static final int $stable = 8;

    public h(View view0) {
        A.checkNotNullParameter(view0, "view");
        super(view0);
    }

    @Override  // F9.m
    public void bind(Article article0, String s, boolean z, View.OnClickListener view$OnClickListener0) {
        A.checkNotNullParameter(article0, "article");
        A.checkNotNullParameter(s, "searchCondition");
        A.checkNotNullParameter(view$OnClickListener0, "clickListener");
        e e0 = this.itemView instanceof e ? ((e)this.itemView) : null;
        if(e0 != null) {
            e0.setBoardComment(false);
            e0.setSearchCondition(s);
            e0.bind(article0, view$OnClickListener0);
        }
    }
}

