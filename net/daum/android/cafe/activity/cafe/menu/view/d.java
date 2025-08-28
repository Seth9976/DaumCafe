package net.daum.android.cafe.activity.cafe.menu.view;

import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.k1;
import kotlin.jvm.internal.A;

public final class d extends k1 {
    public final CafeMenuLayout a;

    public d(CafeMenuLayout cafeMenuLayout0) {
        this.a = cafeMenuLayout0;
        super();
    }

    @Override  // androidx.recyclerview.widget.k1
    public void onScrolled(RecyclerView recyclerView0, int v, int v1) {
        A.checkNotNullParameter(recyclerView0, "recyclerView");
        boolean z = recyclerView0.canScrollVertically(-1);
        this.a.c.profileLayout.setSelected(z);
    }
}

