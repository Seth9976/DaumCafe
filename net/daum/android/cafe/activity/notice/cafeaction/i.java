package net.daum.android.cafe.activity.notice.cafeaction;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.k1;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.widget.CafeSwipeRefreshLayout;

public final class i extends k1 {
    public final NoticeCafeActionSubTabFragment a;
    public final LinearLayoutManager b;

    public i(NoticeCafeActionSubTabFragment noticeCafeActionSubTabFragment0, LinearLayoutManager linearLayoutManager0) {
        this.a = noticeCafeActionSubTabFragment0;
        this.b = linearLayoutManager0;
        super();
    }

    @Override  // androidx.recyclerview.widget.k1
    public void onScrolled(RecyclerView recyclerView0, int v, int v1) {
        A.checkNotNullParameter(recyclerView0, "recyclerView");
        NoticeCafeActionSubTabFragment noticeCafeActionSubTabFragment0 = this.a;
        boolean z = false;
        if(!noticeCafeActionSubTabFragment0.t && !noticeCafeActionSubTabFragment0.isErrorLayoutVisible()) {
            CafeSwipeRefreshLayout cafeSwipeRefreshLayout0 = noticeCafeActionSubTabFragment0.getBinding().noticeCafeActionRefreshList;
            if(this.b.findFirstCompletelyVisibleItemPosition() == 0) {
                z = true;
            }
            cafeSwipeRefreshLayout0.setEnabled(z);
            return;
        }
        noticeCafeActionSubTabFragment0.getBinding().noticeCafeActionRefreshList.setEnabled(false);
    }
}

