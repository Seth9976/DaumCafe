package F9;

import net.daum.android.cafe.activity.cafe.search.j;
import net.daum.android.cafe.util.z0;
import q9.a;

public final class s extends a {
    public final t a;

    public s(t t0) {
        this.a = t0;
        super();
    }

    @Override  // q9.a
    public void loadNextPage() {
        ((j)t.access$getBridge$p(this.a)).requestResultViewInnerSearch();
    }

    @Override  // q9.a
    public void stateNoMoreLoading(boolean z) {
        t.access$getListView$p(this.a).setPadding(0, 0, 0, (z ? 0 : z0.dp2px(74)));
    }
}

