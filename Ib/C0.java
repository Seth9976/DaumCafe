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
import net.daum.android.cafe.widget.cafelayout.CafeLayout;

public final class c0 implements a {
    public final CafeLayout b;
    public final CafeLayout cafeLayout;
    public final FrameLayout frameLayout;
    public final RecyclerView recyclerView;

    public c0(CafeLayout cafeLayout0, CafeLayout cafeLayout1, FrameLayout frameLayout0, RecyclerView recyclerView0) {
        super();
        this.b = cafeLayout0;
        this.cafeLayout = cafeLayout1;
        this.frameLayout = frameLayout0;
        this.recyclerView = recyclerView0;
    }

    public static c0 bind(View view0) {
        int v = T0.frame_layout;
        FrameLayout frameLayout0 = (FrameLayout)b.findChildViewById(view0, v);
        if(frameLayout0 != null) {
            v = T0.recycler_view;
            RecyclerView recyclerView0 = (RecyclerView)b.findChildViewById(view0, v);
            if(recyclerView0 != null) {
                return new c0(((CafeLayout)view0), ((CafeLayout)view0), frameLayout0, recyclerView0);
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

    public static c0 inflate(LayoutInflater layoutInflater0) {
        return c0.inflate(layoutInflater0, null, false);
    }

    public static c0 inflate(LayoutInflater layoutInflater0, ViewGroup viewGroup0, boolean z) {
        View view0 = layoutInflater0.inflate(V0.fragment_history_article, viewGroup0, false);
        if(z) {
            viewGroup0.addView(view0);
        }
        return c0.bind(view0);
    }
}

