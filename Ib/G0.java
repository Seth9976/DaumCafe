package Ib;

import K1.a;
import K1.b;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import net.daum.android.cafe.T0;
import net.daum.android.cafe.V0;
import net.daum.android.cafe.widget.CafeSwipeRefreshLayout;
import net.daum.android.cafe.widget.errorlayout.ErrorLayout;
import net.daum.android.cafe.widget.progressdialog.ProgressLayout;

public final class g0 implements a {
    public final FrameLayout b;
    public final FrameLayout fragmentMyCafeLayout;
    public final ErrorLayout myCafeErrorLayout;
    public final ProgressLayout myCafeInitProgress;
    public final CafeSwipeRefreshLayout myCafeLayoutRefreshList;
    public final RecyclerView myCafeList;

    public g0(FrameLayout frameLayout0, FrameLayout frameLayout1, ErrorLayout errorLayout0, ProgressLayout progressLayout0, CafeSwipeRefreshLayout cafeSwipeRefreshLayout0, RecyclerView recyclerView0) {
        super();
        this.b = frameLayout0;
        this.fragmentMyCafeLayout = frameLayout1;
        this.myCafeErrorLayout = errorLayout0;
        this.myCafeInitProgress = progressLayout0;
        this.myCafeLayoutRefreshList = cafeSwipeRefreshLayout0;
        this.myCafeList = recyclerView0;
    }

    public static g0 bind(View view0) {
        int v = T0.my_cafe_error_layout;
        View view1 = b.findChildViewById(view0, v);
        if(((ErrorLayout)view1) != null) {
            v = T0.my_cafe_init_progress;
            View view2 = b.findChildViewById(view0, v);
            if(((ProgressLayout)view2) != null) {
                v = T0.my_cafe_layout_refresh_list;
                View view3 = b.findChildViewById(view0, v);
                if(((CafeSwipeRefreshLayout)view3) != null) {
                    v = T0.my_cafe_list;
                    View view4 = b.findChildViewById(view0, v);
                    if(((RecyclerView)view4) != null) {
                        return new g0(((FrameLayout)view0), ((FrameLayout)view0), ((ErrorLayout)view1), ((ProgressLayout)view2), ((CafeSwipeRefreshLayout)view3), ((RecyclerView)view4));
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

    public FrameLayout getRoot() {
        return this.b;
    }

    public static g0 inflate(LayoutInflater layoutInflater0) {
        return g0.inflate(layoutInflater0, null, false);
    }

    public static g0 inflate(LayoutInflater layoutInflater0, ViewGroup viewGroup0, boolean z) {
        View view0 = layoutInflater0.inflate(V0.fragment_my_cafe, viewGroup0, false);
        if(z) {
            viewGroup0.addView(view0);
        }
        return g0.bind(view0);
    }
}

