package ta;

import androidx.recyclerview.widget.I0;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.k1;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.activity.myfeed.subscribe.widget.PopularPagerRecyclerView;

public final class j extends k1 {
    public final PopularPagerRecyclerView a;
    public final I0 b;

    public j(PopularPagerRecyclerView popularPagerRecyclerView0, I0 i00) {
        this.a = popularPagerRecyclerView0;
        this.b = i00;
        super();
    }

    @Override  // androidx.recyclerview.widget.k1
    public void onScrolled(RecyclerView recyclerView0, int v, int v1) {
        A.checkNotNullParameter(recyclerView0, "recyclerView");
        int v2 = PopularPagerRecyclerView.access$getSnapPosition(this.a, this.b);
        this.a.c = v2;
    }
}

