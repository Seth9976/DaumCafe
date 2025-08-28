package s9;

import android.content.Context;
import android.view.View.OnClickListener;
import android.view.View;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.model.Article;

public final class a implements View.OnClickListener {
    public final int b;
    public final c c;
    public final Article d;

    public a(c c0, Article article0, int v) {
        this.b = v;
        this.c = c0;
        this.d = article0;
        super();
    }

    @Override  // android.view.View$OnClickListener
    public final void onClick(View view0) {
        if(this.b != 0) {
            Context context0 = this.c.itemView.getContext();
            A.checkNotNullExpressionValue(context0, "getContext(...)");
            sc.c.showUnblockDialog(context0, new com.kakao.keditor.widget.extention.a(22, this.c, this.d));
            return;
        }
        Context context1 = this.c.itemView.getContext();
        A.checkNotNullExpressionValue(context1, "getContext(...)");
        sc.c.showUnblockDialog(context1, new com.kakao.keditor.widget.extention.a(22, this.c, this.d));
    }
}

