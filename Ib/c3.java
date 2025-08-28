package Ib;

import K1.a;
import K1.b;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import androidx.recyclerview.widget.RecyclerView;
import net.daum.android.cafe.T0;
import net.daum.android.cafe.V0;
import net.daum.android.cafe.activity.cafe.menu.view.CafeMenuProfile;
import net.daum.android.cafe.activity.cafe.menu.view.CafeMenuTitleBar;
import net.daum.android.cafe.widget.CafeSwipeRefreshLayout;
import net.daum.android.cafe.widget.errorlayout.ErrorLayout;

public final class c3 implements a {
    public final RelativeLayout b;
    public final RelativeLayout emptyLayout;
    public final ErrorLayout errorLayout;
    public final CafeMenuProfile profileLayout;
    public final RecyclerView recyclerView;
    public final CafeSwipeRefreshLayout swipeRefreshLayout;
    public final CafeMenuTitleBar titleBarLayout;

    public c3(RelativeLayout relativeLayout0, RelativeLayout relativeLayout1, ErrorLayout errorLayout0, CafeMenuProfile cafeMenuProfile0, RecyclerView recyclerView0, CafeSwipeRefreshLayout cafeSwipeRefreshLayout0, CafeMenuTitleBar cafeMenuTitleBar0) {
        super();
        this.b = relativeLayout0;
        this.emptyLayout = relativeLayout1;
        this.errorLayout = errorLayout0;
        this.profileLayout = cafeMenuProfile0;
        this.recyclerView = recyclerView0;
        this.swipeRefreshLayout = cafeSwipeRefreshLayout0;
        this.titleBarLayout = cafeMenuTitleBar0;
    }

    public static c3 bind(View view0) {
        int v = T0.empty_layout;
        View view1 = b.findChildViewById(view0, v);
        if(((RelativeLayout)view1) != null) {
            v = T0.error_layout;
            View view2 = b.findChildViewById(view0, v);
            if(((ErrorLayout)view2) != null) {
                v = T0.profile_layout;
                View view3 = b.findChildViewById(view0, v);
                if(((CafeMenuProfile)view3) != null) {
                    v = T0.recycler_view;
                    View view4 = b.findChildViewById(view0, v);
                    if(((RecyclerView)view4) != null) {
                        v = T0.swipe_refresh_layout;
                        View view5 = b.findChildViewById(view0, v);
                        if(((CafeSwipeRefreshLayout)view5) != null) {
                            v = T0.title_bar_layout;
                            View view6 = b.findChildViewById(view0, v);
                            if(((CafeMenuTitleBar)view6) != null) {
                                return new c3(((RelativeLayout)view0), ((RelativeLayout)view1), ((ErrorLayout)view2), ((CafeMenuProfile)view3), ((RecyclerView)view4), ((CafeSwipeRefreshLayout)view5), ((CafeMenuTitleBar)view6));
                            }
                        }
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

    public RelativeLayout getRoot() {
        return this.b;
    }

    public static c3 inflate(LayoutInflater layoutInflater0) {
        return c3.inflate(layoutInflater0, null, false);
    }

    public static c3 inflate(LayoutInflater layoutInflater0, ViewGroup viewGroup0, boolean z) {
        View view0 = layoutInflater0.inflate(V0.view_cafe_menu, viewGroup0, false);
        if(z) {
            viewGroup0.addView(view0);
        }
        return c3.bind(view0);
    }
}

