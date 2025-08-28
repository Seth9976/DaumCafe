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

public final class f0 implements a {
    public final FrameLayout b;
    public final ErrorLayout myBoardErrorLayout;
    public final ProgressLayout myBoardInitProgress;
    public final r3 myBoardLayoutEmpty;
    public final CafeSwipeRefreshLayout myBoardLayoutRefreshList;
    public final RecyclerView myBoardList;

    public f0(FrameLayout frameLayout0, ErrorLayout errorLayout0, ProgressLayout progressLayout0, r3 r30, CafeSwipeRefreshLayout cafeSwipeRefreshLayout0, RecyclerView recyclerView0) {
        super();
        this.b = frameLayout0;
        this.myBoardErrorLayout = errorLayout0;
        this.myBoardInitProgress = progressLayout0;
        this.myBoardLayoutEmpty = r30;
        this.myBoardLayoutRefreshList = cafeSwipeRefreshLayout0;
        this.myBoardList = recyclerView0;
    }

    public static f0 bind(View view0) {
        int v = T0.my_board_error_layout;
        View view1 = b.findChildViewById(view0, v);
        if(((ErrorLayout)view1) != null) {
            v = T0.my_board_init_progress;
            View view2 = b.findChildViewById(view0, v);
            if(((ProgressLayout)view2) != null) {
                v = T0.my_board_layout_empty;
                View view3 = b.findChildViewById(view0, v);
                if(view3 != null) {
                    r3 r30 = r3.bind(view3);
                    v = T0.my_board_layout_refresh_list;
                    View view4 = b.findChildViewById(view0, v);
                    if(((CafeSwipeRefreshLayout)view4) != null) {
                        v = T0.my_board_list;
                        View view5 = b.findChildViewById(view0, v);
                        if(((RecyclerView)view5) != null) {
                            return new f0(((FrameLayout)view0), ((ErrorLayout)view1), ((ProgressLayout)view2), r30, ((CafeSwipeRefreshLayout)view4), ((RecyclerView)view5));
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

    public static f0 inflate(LayoutInflater layoutInflater0) {
        return f0.inflate(layoutInflater0, null, false);
    }

    public static f0 inflate(LayoutInflater layoutInflater0, ViewGroup viewGroup0, boolean z) {
        View view0 = layoutInflater0.inflate(V0.fragment_my_board, viewGroup0, false);
        if(z) {
            viewGroup0.addView(view0);
        }
        return f0.bind(view0);
    }
}

