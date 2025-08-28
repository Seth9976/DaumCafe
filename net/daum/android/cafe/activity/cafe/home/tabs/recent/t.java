package net.daum.android.cafe.activity.cafe.home.tabs.recent;

import U7.l;
import android.view.View;
import androidx.recyclerview.widget.z1;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.model.Article;

public final class t extends z1 {
    public l b;

    public t(View view0, l l0) {
        A.checkNotNullParameter(view0, "view");
        A.checkNotNullParameter(l0, "onChangeExpanded");
        super(view0);
        this.b = l0;
    }

    public final void bind(Article article0, boolean z) {
        A.checkNotNullParameter(article0, "article");
        n n0 = this.itemView instanceof n ? ((n)this.itemView) : null;
        if(n0 != null) {
            n0.setExpanded(z);
            n0.bind(article0, new s(n0, z, this));
        }
    }

    public final l getOnChangeExpanded() {
        return this.b;
    }

    public final void setOnChangeExpanded(l l0) {
        A.checkNotNullParameter(l0, "<set-?>");
        this.b = l0;
    }
}

