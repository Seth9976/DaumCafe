package za;

import Ib.i0;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.k1;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.widget.CafeSwipeRefreshLayout;

public final class p extends k1 {
    public final q a;

    public p(q q0) {
        this.a = q0;
        super();
    }

    @Override  // androidx.recyclerview.widget.k1
    public void onScrolled(RecyclerView recyclerView0, int v, int v1) {
        A.checkNotNullParameter(recyclerView0, "recyclerView");
        q q0 = this.a;
        i0 i00 = q.access$getBinding$p(q0);
        LinearLayoutManager linearLayoutManager0 = null;
        if(i00 == null) {
            A.throwUninitializedPropertyAccessException("binding");
            i00 = null;
        }
        CafeSwipeRefreshLayout cafeSwipeRefreshLayout0 = i00.myFriendLayoutRefreshList;
        LinearLayoutManager linearLayoutManager1 = q.access$getLayoutManager$p(q0);
        if(linearLayoutManager1 == null) {
            A.throwUninitializedPropertyAccessException("layoutManager");
        }
        else {
            linearLayoutManager0 = linearLayoutManager1;
        }
        cafeSwipeRefreshLayout0.setEnabled(linearLayoutManager0.findFirstCompletelyVisibleItemPosition() == 0);
    }
}

