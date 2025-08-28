package Ib;

import K1.a;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import net.daum.android.cafe.V0;

public final class r3 implements a {
    public final LinearLayout b;

    public r3(LinearLayout linearLayout0) {
        super();
        this.b = linearLayout0;
    }

    public static r3 bind(View view0) {
        if(view0 == null) {
            throw new NullPointerException("rootView");
        }
        return new r3(((LinearLayout)view0));
    }

    @Override  // K1.a
    public View getRoot() {
        return this.getRoot();
    }

    public LinearLayout getRoot() {
        return this.b;
    }

    public static r3 inflate(LayoutInflater layoutInflater0) {
        return r3.inflate(layoutInflater0, null, false);
    }

    public static r3 inflate(LayoutInflater layoutInflater0, ViewGroup viewGroup0, boolean z) {
        View view0 = layoutInflater0.inflate(V0.view_my_board_empty, viewGroup0, false);
        if(z) {
            viewGroup0.addView(view0);
        }
        return r3.bind(view0);
    }
}

