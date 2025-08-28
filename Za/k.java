package za;

import Ib.f0;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.k1;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.widget.CafeSwipeRefreshLayout;

public final class k extends k1 {
    public final l a;

    public k(l l0) {
        this.a = l0;
        super();
    }

    @Override  // androidx.recyclerview.widget.k1
    public void onScrolled(RecyclerView recyclerView0, int v, int v1) {
        A.checkNotNullParameter(recyclerView0, "recyclerView");
        l l0 = this.a;
        f0 f00 = l.access$getBinding$p(l0);
        LinearLayoutManager linearLayoutManager0 = null;
        if(f00 == null) {
            A.throwUninitializedPropertyAccessException("binding");
            f00 = null;
        }
        CafeSwipeRefreshLayout cafeSwipeRefreshLayout0 = f00.myBoardLayoutRefreshList;
        LinearLayoutManager linearLayoutManager1 = l.access$getLayoutManager$p(l0);
        if(linearLayoutManager1 == null) {
            A.throwUninitializedPropertyAccessException("layoutManager");
        }
        else {
            linearLayoutManager0 = linearLayoutManager1;
        }
        cafeSwipeRefreshLayout0.setEnabled(linearLayoutManager0.findFirstCompletelyVisibleItemPosition() == 0);
    }
}

