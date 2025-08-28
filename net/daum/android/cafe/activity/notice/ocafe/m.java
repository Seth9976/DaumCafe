package net.daum.android.cafe.activity.notice.ocafe;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.k1;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.widget.CafeSwipeRefreshLayout;

public final class m extends k1 {
    public final n a;
    public final LinearLayoutManager b;

    public m(n n0, LinearLayoutManager linearLayoutManager0) {
        this.a = n0;
        this.b = linearLayoutManager0;
        super();
    }

    @Override  // androidx.recyclerview.widget.k1
    public void onScrolled(RecyclerView recyclerView0, int v, int v1) {
        A.checkNotNullParameter(recyclerView0, "recyclerView");
        n n0 = this.a;
        boolean z = false;
        if(!n.access$isEdit$p(n0) && !n0.isErrorLayoutVisible()) {
            CafeSwipeRefreshLayout cafeSwipeRefreshLayout0 = n0.getBinding().noticeCafeActionRefreshList;
            if(this.b.findFirstCompletelyVisibleItemPosition() == 0) {
                z = true;
            }
            cafeSwipeRefreshLayout0.setEnabled(z);
            return;
        }
        n0.getBinding().noticeCafeActionRefreshList.setEnabled(false);
    }
}

