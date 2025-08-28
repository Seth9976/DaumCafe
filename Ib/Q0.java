package Ib;

import K1.a;
import K1.b;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import androidx.recyclerview.widget.RecyclerView;
import net.daum.android.cafe.T0;
import net.daum.android.cafe.V0;
import net.daum.android.cafe.widget.CafeSwipeRefreshLayout;
import net.daum.android.cafe.widget.errorlayout.ErrorLayout;

public final class q0 implements a {
    public final LinearLayout b;
    public final ErrorLayout noticeChatErrorLayout;
    public final RecyclerView noticeChatList;
    public final ProgressBar noticeChatProgressBar;
    public final CafeSwipeRefreshLayout noticeChatRefreshList;

    public q0(LinearLayout linearLayout0, ErrorLayout errorLayout0, RecyclerView recyclerView0, ProgressBar progressBar0, CafeSwipeRefreshLayout cafeSwipeRefreshLayout0) {
        super();
        this.b = linearLayout0;
        this.noticeChatErrorLayout = errorLayout0;
        this.noticeChatList = recyclerView0;
        this.noticeChatProgressBar = progressBar0;
        this.noticeChatRefreshList = cafeSwipeRefreshLayout0;
    }

    public static q0 bind(View view0) {
        int v = T0.notice_chat_error_layout;
        View view1 = b.findChildViewById(view0, v);
        if(((ErrorLayout)view1) != null) {
            v = T0.notice_chat_list;
            View view2 = b.findChildViewById(view0, v);
            if(((RecyclerView)view2) != null) {
                v = T0.notice_chat_progress_bar;
                View view3 = b.findChildViewById(view0, v);
                if(((ProgressBar)view3) != null) {
                    v = T0.notice_chat_refresh_list;
                    View view4 = b.findChildViewById(view0, v);
                    if(((CafeSwipeRefreshLayout)view4) != null) {
                        return new q0(((LinearLayout)view0), ((ErrorLayout)view1), ((RecyclerView)view2), ((ProgressBar)view3), ((CafeSwipeRefreshLayout)view4));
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

    public static q0 inflate(LayoutInflater layoutInflater0) {
        return q0.inflate(layoutInflater0, null, false);
    }

    public static q0 inflate(LayoutInflater layoutInflater0, ViewGroup viewGroup0, boolean z) {
        View view0 = layoutInflater0.inflate(V0.fragment_notice_chat_subtab, viewGroup0, false);
        if(z) {
            viewGroup0.addView(view0);
        }
        return q0.bind(view0);
    }
}

