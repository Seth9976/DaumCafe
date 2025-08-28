package net.daum.android.cafe.util;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import androidx.recyclerview.widget.f1;

public final class n0 {
    public n0() {
        super();
    }

    public static int invoke(RecyclerView recyclerView0) {
        if(recyclerView0 != null) {
            f1 f10 = recyclerView0.getLayoutManager();
            if(f10 != null) {
                if(f10 instanceof LinearLayoutManager) {
                    return ((LinearLayoutManager)f10).findFirstCompletelyVisibleItemPosition();
                }
                if(f10 instanceof StaggeredGridLayoutManager) {
                    int[] arr_v = ((StaggeredGridLayoutManager)f10).findFirstCompletelyVisibleItemPositions(null);
                    return arr_v.length <= 0 ? -1 : arr_v[0];
                }
            }
        }
        return -1;
    }
}

