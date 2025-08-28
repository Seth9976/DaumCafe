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

public final class i0 implements a {
    public final FrameLayout b;
    public final ErrorLayout myFriendErrorLayout;
    public final ProgressLayout myFriendInitProgress;
    public final s3 myFriendLayoutEmpty;
    public final CafeSwipeRefreshLayout myFriendLayoutRefreshList;
    public final RecyclerView myFriendList;

    public i0(FrameLayout frameLayout0, ErrorLayout errorLayout0, ProgressLayout progressLayout0, s3 s30, CafeSwipeRefreshLayout cafeSwipeRefreshLayout0, RecyclerView recyclerView0) {
        super();
        this.b = frameLayout0;
        this.myFriendErrorLayout = errorLayout0;
        this.myFriendInitProgress = progressLayout0;
        this.myFriendLayoutEmpty = s30;
        this.myFriendLayoutRefreshList = cafeSwipeRefreshLayout0;
        this.myFriendList = recyclerView0;
    }

    public static i0 bind(View view0) {
        int v = T0.my_friend_error_layout;
        View view1 = b.findChildViewById(view0, v);
        if(((ErrorLayout)view1) != null) {
            v = T0.my_friend_init_progress;
            View view2 = b.findChildViewById(view0, v);
            if(((ProgressLayout)view2) != null) {
                v = T0.my_friend_layout_empty;
                View view3 = b.findChildViewById(view0, v);
                if(view3 != null) {
                    s3 s30 = s3.bind(view3);
                    v = T0.my_friend_layout_refresh_list;
                    View view4 = b.findChildViewById(view0, v);
                    if(((CafeSwipeRefreshLayout)view4) != null) {
                        v = T0.my_friend_list;
                        View view5 = b.findChildViewById(view0, v);
                        if(((RecyclerView)view5) != null) {
                            return new i0(((FrameLayout)view0), ((ErrorLayout)view1), ((ProgressLayout)view2), s30, ((CafeSwipeRefreshLayout)view4), ((RecyclerView)view5));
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

    public static i0 inflate(LayoutInflater layoutInflater0) {
        return i0.inflate(layoutInflater0, null, false);
    }

    public static i0 inflate(LayoutInflater layoutInflater0, ViewGroup viewGroup0, boolean z) {
        View view0 = layoutInflater0.inflate(V0.fragment_my_friend, viewGroup0, false);
        if(z) {
            viewGroup0.addView(view0);
        }
        return i0.bind(view0);
    }
}

