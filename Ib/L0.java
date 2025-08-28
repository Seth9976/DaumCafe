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
import net.daum.android.cafe.widget.cafelayout.CafeLayout;
import net.daum.android.cafe.widget.errorlayout.ErrorLayout;

public final class l0 implements a {
    public final CafeLayout b;
    public final CafeLayout cafeLayout;
    public final RelativeLayout cafeLayoutContent;
    public final ErrorLayout errorLayout;
    public final RecyclerView recyclerView;

    public l0(CafeLayout cafeLayout0, CafeLayout cafeLayout1, RelativeLayout relativeLayout0, ErrorLayout errorLayout0, RecyclerView recyclerView0) {
        super();
        this.b = cafeLayout0;
        this.cafeLayout = cafeLayout1;
        this.cafeLayoutContent = relativeLayout0;
        this.errorLayout = errorLayout0;
        this.recyclerView = recyclerView0;
    }

    public static l0 bind(View view0) {
        int v = T0.cafe_layout_content;
        View view1 = b.findChildViewById(view0, v);
        if(((RelativeLayout)view1) != null) {
            v = T0.error_layout;
            View view2 = b.findChildViewById(view0, v);
            if(((ErrorLayout)view2) != null) {
                v = T0.recycler_view;
                View view3 = b.findChildViewById(view0, v);
                if(((RecyclerView)view3) != null) {
                    return new l0(((CafeLayout)view0), ((CafeLayout)view0), ((RelativeLayout)view1), ((ErrorLayout)view2), ((RecyclerView)view3));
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

    public static l0 inflate(LayoutInflater layoutInflater0) {
        return l0.inflate(layoutInflater0, null, false);
    }

    public static l0 inflate(LayoutInflater layoutInflater0, ViewGroup viewGroup0, boolean z) {
        View view0 = layoutInflater0.inflate(V0.fragment_noti_hotply_setting, viewGroup0, false);
        if(z) {
            viewGroup0.addView(view0);
        }
        return l0.bind(view0);
    }
}

