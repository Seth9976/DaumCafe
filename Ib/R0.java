package Ib;

import K1.a;
import K1.b;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ProgressBar;
import androidx.recyclerview.widget.RecyclerView;
import net.daum.android.cafe.T0;
import net.daum.android.cafe.V0;
import net.daum.android.cafe.widget.CafeSwipeRefreshLayout;
import net.daum.android.cafe.widget.errorlayout.ErrorLayout;

public final class r0 implements a {
    public final FrameLayout b;
    public final ErrorLayout noticeCafeActionErrorLayout;
    public final RecyclerView noticeCafeActionList;
    public final ProgressBar noticeCafeActionProgressBar;
    public final CafeSwipeRefreshLayout noticeCafeActionRefreshList;

    public r0(FrameLayout frameLayout0, ErrorLayout errorLayout0, RecyclerView recyclerView0, ProgressBar progressBar0, CafeSwipeRefreshLayout cafeSwipeRefreshLayout0) {
        super();
        this.b = frameLayout0;
        this.noticeCafeActionErrorLayout = errorLayout0;
        this.noticeCafeActionList = recyclerView0;
        this.noticeCafeActionProgressBar = progressBar0;
        this.noticeCafeActionRefreshList = cafeSwipeRefreshLayout0;
    }

    public static r0 bind(View view0) {
        int v = T0.notice_cafe_action_error_layout;
        View view1 = b.findChildViewById(view0, v);
        if(((ErrorLayout)view1) != null) {
            v = T0.notice_cafe_action_list;
            View view2 = b.findChildViewById(view0, v);
            if(((RecyclerView)view2) != null) {
                v = T0.notice_cafe_action_progress_bar;
                View view3 = b.findChildViewById(view0, v);
                if(((ProgressBar)view3) != null) {
                    v = T0.notice_cafe_action_refresh_list;
                    View view4 = b.findChildViewById(view0, v);
                    if(((CafeSwipeRefreshLayout)view4) != null) {
                        return new r0(((FrameLayout)view0), ((ErrorLayout)view1), ((RecyclerView)view2), ((ProgressBar)view3), ((CafeSwipeRefreshLayout)view4));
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

    public static r0 inflate(LayoutInflater layoutInflater0) {
        return r0.inflate(layoutInflater0, null, false);
    }

    public static r0 inflate(LayoutInflater layoutInflater0, ViewGroup viewGroup0, boolean z) {
        View view0 = layoutInflater0.inflate(V0.fragment_notice_ocafe_action, viewGroup0, false);
        if(z) {
            viewGroup0.addView(view0);
        }
        return r0.bind(view0);
    }
}

