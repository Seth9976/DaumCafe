package Ib;

import K1.a;
import K1.b;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import net.daum.android.cafe.T0;
import net.daum.android.cafe.V0;

public final class m2 implements a {
    public final LinearLayout b;
    public final LinearLayout llWrapper;
    public final TextView tvBoardCount;
    public final TextView tvBoardName;
    public final View vMarginFirst;
    public final View vMarginLast;

    public m2(LinearLayout linearLayout0, LinearLayout linearLayout1, TextView textView0, TextView textView1, View view0, View view1) {
        super();
        this.b = linearLayout0;
        this.llWrapper = linearLayout1;
        this.tvBoardCount = textView0;
        this.tvBoardName = textView1;
        this.vMarginFirst = view0;
        this.vMarginLast = view1;
    }

    public static m2 bind(View view0) {
        int v = T0.ll_wrapper;
        View view1 = b.findChildViewById(view0, v);
        if(((LinearLayout)view1) != null) {
            v = T0.tv_board_count;
            View view2 = b.findChildViewById(view0, v);
            if(((TextView)view2) != null) {
                v = T0.tv_board_name;
                View view3 = b.findChildViewById(view0, v);
                if(((TextView)view3) != null) {
                    v = T0.v_margin_first;
                    View view4 = b.findChildViewById(view0, v);
                    if(view4 != null) {
                        v = T0.v_margin_last;
                        View view5 = b.findChildViewById(view0, v);
                        if(view5 != null) {
                            return new m2(((LinearLayout)view0), ((LinearLayout)view1), ((TextView)view2), ((TextView)view3), view4, view5);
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

    public LinearLayout getRoot() {
        return this.b;
    }

    public static m2 inflate(LayoutInflater layoutInflater0) {
        return m2.inflate(layoutInflater0, null, false);
    }

    public static m2 inflate(LayoutInflater layoutInflater0, ViewGroup viewGroup0, boolean z) {
        View view0 = layoutInflater0.inflate(V0.item_select_board, viewGroup0, false);
        if(z) {
            viewGroup0.addView(view0);
        }
        return m2.bind(view0);
    }
}

