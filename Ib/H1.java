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
import net.daum.android.cafe.widget.NewArticleButton;
import net.daum.android.cafe.widget.errorlayout.ErrorLayout;
import net.daum.android.cafe.widget.progressdialog.ProgressLayout;

public final class h1 implements a {
    public final FrameLayout b;
    public final ErrorLayout errorLayout;
    public final NewArticleButton newArticleButton;
    public final ProgressLayout progressLayout;
    public final RecyclerView recyclerView;
    public final CafeSwipeRefreshLayout swipeRefreshLayout;

    public h1(FrameLayout frameLayout0, ErrorLayout errorLayout0, NewArticleButton newArticleButton0, ProgressLayout progressLayout0, RecyclerView recyclerView0, CafeSwipeRefreshLayout cafeSwipeRefreshLayout0) {
        super();
        this.b = frameLayout0;
        this.errorLayout = errorLayout0;
        this.newArticleButton = newArticleButton0;
        this.progressLayout = progressLayout0;
        this.recyclerView = recyclerView0;
        this.swipeRefreshLayout = cafeSwipeRefreshLayout0;
    }

    public static h1 bind(View view0) {
        int v = T0.error_layout;
        View view1 = b.findChildViewById(view0, v);
        if(((ErrorLayout)view1) != null) {
            v = T0.new_article_button;
            View view2 = b.findChildViewById(view0, v);
            if(((NewArticleButton)view2) != null) {
                v = T0.progress_layout;
                View view3 = b.findChildViewById(view0, v);
                if(((ProgressLayout)view3) != null) {
                    v = T0.recycler_view;
                    View view4 = b.findChildViewById(view0, v);
                    if(((RecyclerView)view4) != null) {
                        v = T0.swipe_refresh_layout;
                        View view5 = b.findChildViewById(view0, v);
                        if(((CafeSwipeRefreshLayout)view5) != null) {
                            return new h1(((FrameLayout)view0), ((ErrorLayout)view1), ((NewArticleButton)view2), ((ProgressLayout)view3), ((RecyclerView)view4), ((CafeSwipeRefreshLayout)view5));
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

    public FrameLayout getRoot() {
        return this.b;
    }

    public static h1 inflate(LayoutInflater layoutInflater0) {
        return h1.inflate(layoutInflater0, null, false);
    }

    public static h1 inflate(LayoutInflater layoutInflater0, ViewGroup viewGroup0, boolean z) {
        View view0 = layoutInflater0.inflate(V0.fragment_subscribe, viewGroup0, false);
        if(z) {
            viewGroup0.addView(view0);
        }
        return h1.bind(view0);
    }
}

