package h9;

import android.view.View;
import androidx.recyclerview.widget.z1;
import kotlin.jvm.internal.A;
import l9.i;
import net.daum.android.cafe.model.Article;

public final class k extends z1 {
    public k(View view0) {
        A.checkNotNullParameter(view0, "view");
        super(view0);
    }

    public final void bind(Article article0) {
        A.checkNotNullParameter(article0, "article");
        i i0 = this.itemView instanceof i ? ((i)this.itemView) : null;
        if(i0 != null) {
            i0.bind(article0);
        }
    }
}

