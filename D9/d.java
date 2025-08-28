package D9;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.k1;

public final class d extends k1 {
    public final LinearLayoutManager a;
    public final e b;

    public d(e e0, LinearLayoutManager linearLayoutManager0) {
        this.b = e0;
        this.a = linearLayoutManager0;
        super();
    }

    @Override  // androidx.recyclerview.widget.k1
    public void onScrollStateChanged(RecyclerView recyclerView0, int v) {
        super.onScrollStateChanged(recyclerView0, v);
    }

    @Override  // androidx.recyclerview.widget.k1
    public void onScrolled(RecyclerView recyclerView0, int v, int v1) {
        super.onScrolled(recyclerView0, v, v1);
        if(this.a.getItemCount() - 1 == this.a.findLastVisibleItemPosition()) {
            this.b.h.loadLastestMoreList();
        }
    }
}

