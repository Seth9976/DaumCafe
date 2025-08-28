package Ib;

import K1.a;
import K1.b;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import net.daum.android.cafe.T0;
import net.daum.android.cafe.V0;

public final class p2 implements a {
    public final FrameLayout b;
    public final LinearLayout llWrapper;

    public p2(FrameLayout frameLayout0, LinearLayout linearLayout0) {
        super();
        this.b = frameLayout0;
        this.llWrapper = linearLayout0;
    }

    public static p2 bind(View view0) {
        int v = T0.ll_wrapper;
        LinearLayout linearLayout0 = (LinearLayout)b.findChildViewById(view0, v);
        if(linearLayout0 == null) {
            throw new NullPointerException("Missing required view with ID: " + view0.getResources().getResourceName(v));
        }
        return new p2(((FrameLayout)view0), linearLayout0);
    }

    @Override  // K1.a
    public View getRoot() {
        return this.getRoot();
    }

    public FrameLayout getRoot() {
        return this.b;
    }

    public static p2 inflate(LayoutInflater layoutInflater0) {
        return p2.inflate(layoutInflater0, null, false);
    }

    public static p2 inflate(LayoutInflater layoutInflater0, ViewGroup viewGroup0, boolean z) {
        View view0 = layoutInflater0.inflate(V0.item_select_board_header_start, viewGroup0, false);
        if(z) {
            viewGroup0.addView(view0);
        }
        return p2.bind(view0);
    }
}

