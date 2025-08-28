package Ib;

import K1.a;
import K1.b;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import net.daum.android.cafe.T0;
import net.daum.android.cafe.V0;
import net.daum.android.cafe.activity.image.ImageCommentView;
import net.daum.android.cafe.widget.cafelayout.CafeLayout;
import net.daum.android.cafe.widget.progressdialog.ProgressLayout;

public final class d0 implements a {
    public final CafeLayout b;
    public final CafeLayout cafeLayout;
    public final ImageCommentView imageCommentView;
    public final ProgressLayout progressLayout;
    public final RecyclerView rcvThumbnail;
    public final RelativeLayout rlThumbnail;
    public final ViewPager2 viewPager;

    public d0(CafeLayout cafeLayout0, CafeLayout cafeLayout1, ImageCommentView imageCommentView0, ProgressLayout progressLayout0, RecyclerView recyclerView0, RelativeLayout relativeLayout0, ViewPager2 viewPager20) {
        super();
        this.b = cafeLayout0;
        this.cafeLayout = cafeLayout1;
        this.imageCommentView = imageCommentView0;
        this.progressLayout = progressLayout0;
        this.rcvThumbnail = recyclerView0;
        this.rlThumbnail = relativeLayout0;
        this.viewPager = viewPager20;
    }

    public static d0 bind(View view0) {
        int v = T0.image_comment_view;
        View view1 = b.findChildViewById(view0, v);
        if(((ImageCommentView)view1) != null) {
            v = T0.progress_layout;
            View view2 = b.findChildViewById(view0, v);
            if(((ProgressLayout)view2) != null) {
                v = T0.rcv_thumbnail;
                View view3 = b.findChildViewById(view0, v);
                if(((RecyclerView)view3) != null) {
                    v = T0.rl_thumbnail;
                    View view4 = b.findChildViewById(view0, v);
                    if(((RelativeLayout)view4) != null) {
                        v = T0.view_pager;
                        View view5 = b.findChildViewById(view0, v);
                        if(((ViewPager2)view5) != null) {
                            return new d0(((CafeLayout)view0), ((CafeLayout)view0), ((ImageCommentView)view1), ((ProgressLayout)view2), ((RecyclerView)view3), ((RelativeLayout)view4), ((ViewPager2)view5));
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

    public CafeLayout getRoot() {
        return this.b;
    }

    public static d0 inflate(LayoutInflater layoutInflater0) {
        return d0.inflate(layoutInflater0, null, false);
    }

    public static d0 inflate(LayoutInflater layoutInflater0, ViewGroup viewGroup0, boolean z) {
        View view0 = layoutInflater0.inflate(V0.fragment_image_viewer, viewGroup0, false);
        if(z) {
            viewGroup0.addView(view0);
        }
        return d0.bind(view0);
    }
}

