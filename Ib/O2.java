package Ib;

import K1.a;
import K1.b;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import net.daum.android.cafe.T0;
import net.daum.android.cafe.V0;

public final class o2 implements a {
    public final FrameLayout b;
    public final FrameLayout flRoot;
    public final View vLine;

    public o2(FrameLayout frameLayout0, FrameLayout frameLayout1, View view0) {
        super();
        this.b = frameLayout0;
        this.flRoot = frameLayout1;
        this.vLine = view0;
    }

    public static o2 bind(View view0) {
        int v = T0.v_line;
        View view1 = b.findChildViewById(view0, v);
        if(view1 == null) {
            throw new NullPointerException("Missing required view with ID: " + view0.getResources().getResourceName(v));
        }
        return new o2(((FrameLayout)view0), ((FrameLayout)view0), view1);
    }

    @Override  // K1.a
    public View getRoot() {
        return this.getRoot();
    }

    public FrameLayout getRoot() {
        return this.b;
    }

    public static o2 inflate(LayoutInflater layoutInflater0) {
        return o2.inflate(layoutInflater0, null, false);
    }

    public static o2 inflate(LayoutInflater layoutInflater0, ViewGroup viewGroup0, boolean z) {
        View view0 = layoutInflater0.inflate(V0.item_select_board_header_end, viewGroup0, false);
        if(z) {
            viewGroup0.addView(view0);
        }
        return o2.bind(view0);
    }
}

