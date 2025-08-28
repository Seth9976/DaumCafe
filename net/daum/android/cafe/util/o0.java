package net.daum.android.cafe.util;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import androidx.recyclerview.widget.f1;

public final class o0 {
    public o0() {
        super();
    }

    public static void jumpScroll(RecyclerView recyclerView0) {
        int v;
        f1 f10 = recyclerView0.getLayoutManager();
        try {
            if(f10 instanceof LinearLayoutManager) {
                v = ((LinearLayoutManager)f10).findFirstVisibleItemPosition();
                goto label_8;
            label_7:
                v = 0;
            }
            else if(f10 instanceof StaggeredGridLayoutManager) {
                v = ((StaggeredGridLayoutManager)f10).findFirstVisibleItemPositions(new int[((StaggeredGridLayoutManager)f10).getSpanCount()])[0];
            }
            else {
                goto label_7;
            }
        }
        catch(Exception unused_ex) {
            goto label_7;
        }
    label_8:
        if(v == 0) {
            recyclerView0.scrollToPosition(0);
            return;
        }
        recyclerView0.scrollToPosition(5);
        recyclerView0.smoothScrollToPosition(0);
    }
}

