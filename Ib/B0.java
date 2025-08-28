package Ib;

import K1.a;
import K1.b;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.core.widget.NestedScrollView;
import androidx.recyclerview.widget.RecyclerView;
import net.daum.android.cafe.T0;
import net.daum.android.cafe.V0;
import net.daum.android.cafe.widget.CafeSwipeRefreshLayout;
import net.daum.android.cafe.widget.errorlayout.ErrorLayout;

public final class b0 implements a {
    public final LinearLayout b;
    public final ErrorLayout fragmentFanmagazineErrorLayout;
    public final NestedScrollView fragmentFanmagazineErrorLayoutWrapper;
    public final CafeSwipeRefreshLayout fragmentFanmagazineLayoutRefresh;
    public final RecyclerView fragmentFanmagazineList;

    public b0(LinearLayout linearLayout0, ErrorLayout errorLayout0, NestedScrollView nestedScrollView0, CafeSwipeRefreshLayout cafeSwipeRefreshLayout0, RecyclerView recyclerView0) {
        super();
        this.b = linearLayout0;
        this.fragmentFanmagazineErrorLayout = errorLayout0;
        this.fragmentFanmagazineErrorLayoutWrapper = nestedScrollView0;
        this.fragmentFanmagazineLayoutRefresh = cafeSwipeRefreshLayout0;
        this.fragmentFanmagazineList = recyclerView0;
    }

    public static b0 bind(View view0) {
        int v = T0.fragment_fanmagazine_error_layout;
        View view1 = b.findChildViewById(view0, v);
        if(((ErrorLayout)view1) != null) {
            v = T0.fragment_fanmagazine_error_layout_wrapper;
            View view2 = b.findChildViewById(view0, v);
            if(((NestedScrollView)view2) != null) {
                v = T0.fragment_fanmagazine_layout_refresh;
                View view3 = b.findChildViewById(view0, v);
                if(((CafeSwipeRefreshLayout)view3) != null) {
                    v = T0.fragment_fanmagazine_list;
                    View view4 = b.findChildViewById(view0, v);
                    if(((RecyclerView)view4) != null) {
                        return new b0(((LinearLayout)view0), ((ErrorLayout)view1), ((NestedScrollView)view2), ((CafeSwipeRefreshLayout)view3), ((RecyclerView)view4));
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: " + view0.getResources().getResourceName(v));
    }

    @Override  // K1.a
    public View getRoot() {
        return this.getRoot();
    }

    public LinearLayout getRoot() {
        return this.b;
    }

    public static b0 inflate(LayoutInflater layoutInflater0) {
        return b0.inflate(layoutInflater0, null, false);
    }

    public static b0 inflate(LayoutInflater layoutInflater0, ViewGroup viewGroup0, boolean z) {
        View view0 = layoutInflater0.inflate(V0.fragment_fanmagazine, viewGroup0, false);
        if(z) {
            viewGroup0.addView(view0);
        }
        return b0.bind(view0);
    }
}

