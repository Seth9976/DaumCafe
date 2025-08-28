package t9;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.f1;
import androidx.recyclerview.widget.k1;

public final class e extends k1 {
    public final f a;

    public e(f f0) {
        this.a = f0;
        super();
    }

    @Override  // androidx.recyclerview.widget.k1
    public void onScrolled(RecyclerView recyclerView0, int v, int v1) {
        f1 f10 = recyclerView0.getLayoutManager();
        if(!(f10 instanceof LinearLayoutManager)) {
            return;
        }
        int v2 = ((LinearLayoutManager)f10).findFirstCompletelyVisibleItemPosition();
        f f0 = this.a;
        if(v2 == 0) {
            f0.c.hideView();
            return;
        }
        f0.c.showViewWhenNotVisible();
    }
}

