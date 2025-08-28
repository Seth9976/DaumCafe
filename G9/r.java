package g9;

import net.daum.android.cafe.activity.cafe.apply.ApplyListFragment;
import q9.b;

public final class r implements b {
    public final ApplyListFragment a;

    public r(ApplyListFragment applyListFragment0) {
        super();
        this.a = applyListFragment0;
    }

    @Override  // q9.b
    public void loadNextPage() {
        ++this.a.F;
        this.a.o();
    }

    @Override  // q9.b
    public void stateNoMoreLoading(boolean z) {
    }
}

