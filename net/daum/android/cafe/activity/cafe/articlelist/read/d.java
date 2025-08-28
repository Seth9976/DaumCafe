package net.daum.android.cafe.activity.cafe.articlelist.read;

import android.view.View;
import androidx.recyclerview.widget.z1;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.model.Article;
import net.daum.android.cafe.model.history.ReadUnreadCheckable;

public class d extends z1 {
    public static final int $stable = 8;
    public n b;

    public d(View view0) {
        A.checkNotNullParameter(view0, "view");
        super(view0);
    }

    public void bind(Article article0, int v) {
        A.checkNotNullParameter(article0, "item");
        a a0 = this.itemView instanceof a ? ((a)this.itemView) : null;
        if(a0 != null) {
            n n0 = this.b;
            if(n0 != null) {
                ReadUnreadCheckable readUnreadCheckable0 = article0.getReadUnreadCheckable();
                n0.applyReadState(a0.getReadStateViewTarget(), readUnreadCheckable0);
            }
            n n1 = this.b;
            if(n1 != null) {
                ReadUnreadCheckable readUnreadCheckable1 = article0.getReadUnreadCheckable();
                n1.applyLastIdState(a0.getReadStateComment(), readUnreadCheckable1, article0.getLatestCmtdataid());
            }
        }
    }

    public final n getReadUnreadExecutorManager() {
        return this.b;
    }

    public final void setReadUnreadExecutorManager(n n0) {
        this.b = n0;
    }
}

