package net.daum.android.cafe.activity.cafe.home.tabs.gallery;

import android.view.View;
import androidx.recyclerview.widget.z1;
import java.util.List;
import kotlin.jvm.internal.A;

public final class c extends z1 {
    public c(View view0) {
        A.checkNotNullParameter(view0, "view");
        super(view0);
    }

    public final void bind(int v, List list0) {
        A.checkNotNullParameter(list0, "articles");
        p p0 = this.itemView instanceof p ? ((p)this.itemView) : null;
        if(p0 != null) {
            p0.bind(list0, v);
        }
    }
}

