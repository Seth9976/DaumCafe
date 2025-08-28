package za;

import Ib.g0;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.k1;
import kotlin.jvm.internal.A;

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
        g0 g00 = n.access$getBinding$p(this.a);
        if(g00 == null) {
            A.throwUninitializedPropertyAccessException("binding");
            g00 = null;
        }
        boolean z = this.b.findFirstCompletelyVisibleItemPosition() == 0;
        g00.myCafeLayoutRefreshList.setEnabled(z);
    }
}

