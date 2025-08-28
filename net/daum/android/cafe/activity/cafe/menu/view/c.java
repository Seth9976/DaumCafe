package net.daum.android.cafe.activity.cafe.menu.view;

import androidx.recyclerview.widget.S0;
import net.daum.android.cafe.model.FolderType;

public final class c extends S0 {
    public final CafeMenuLayout a;

    public c(CafeMenuLayout cafeMenuLayout0) {
        this.a = cafeMenuLayout0;
        super();
    }

    @Override  // androidx.recyclerview.widget.S0
    public void onItemRangeInserted(int v, int v1) {
        CafeMenuLayout cafeMenuLayout0 = this.a;
        if(v == 0 && cafeMenuLayout0.d.getFirstItemType() == FolderType.RECENT) {
            CafeMenuLayout.access$scrollTop(cafeMenuLayout0);
            return;
        }
        if(cafeMenuLayout0.d.getItemCount() == v1 + v) {
            cafeMenuLayout0.c.recyclerView.scrollToPosition(v);
        }
    }
}

