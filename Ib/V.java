package Ib;

import K1.a;
import K1.b;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import net.daum.android.cafe.T0;
import net.daum.android.cafe.V0;
import net.daum.android.cafe.widget.SmoothProgressBar;
import net.daum.android.cafe.widget.cafelayout.CafeLayout;

public final class v implements a {
    public final CafeLayout b;
    public final CafeLayout cafeLayout;
    public final RecyclerView recyclerView;
    public final SmoothProgressBar smoothProgressBar;

    public v(CafeLayout cafeLayout0, CafeLayout cafeLayout1, RecyclerView recyclerView0, SmoothProgressBar smoothProgressBar0) {
        super();
        this.b = cafeLayout0;
        this.cafeLayout = cafeLayout1;
        this.recyclerView = recyclerView0;
        this.smoothProgressBar = smoothProgressBar0;
    }

    public static v bind(View view0) {
        int v = T0.recycler_view;
        RecyclerView recyclerView0 = (RecyclerView)b.findChildViewById(view0, v);
        if(recyclerView0 != null) {
            v = T0.smooth_progress_bar;
            SmoothProgressBar smoothProgressBar0 = (SmoothProgressBar)b.findChildViewById(view0, v);
            if(smoothProgressBar0 != null) {
                return new v(((CafeLayout)view0), ((CafeLayout)view0), recyclerView0, smoothProgressBar0);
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

    public static v inflate(LayoutInflater layoutInflater0) {
        return v.inflate(layoutInflater0, null, false);
    }

    public static v inflate(LayoutInflater layoutInflater0, ViewGroup viewGroup0, boolean z) {
        View view0 = layoutInflater0.inflate(V0.activity_schedule_detail, viewGroup0, false);
        if(z) {
            viewGroup0.addView(view0);
        }
        return v.bind(view0);
    }
}

