package Ib;

import K1.a;
import K1.b;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import net.daum.android.cafe.T0;
import net.daum.android.cafe.V0;

public final class t2 implements a {
    public final LinearLayout b;
    public final ImageView ivCountNumberCheck;
    public final LinearLayout llWrapper;
    public final TextView tvCountNumber;
    public final View vBottomMargin;
    public final View vTopMargin;

    public t2(LinearLayout linearLayout0, ImageView imageView0, LinearLayout linearLayout1, TextView textView0, View view0, View view1) {
        super();
        this.b = linearLayout0;
        this.ivCountNumberCheck = imageView0;
        this.llWrapper = linearLayout1;
        this.tvCountNumber = textView0;
        this.vBottomMargin = view0;
        this.vTopMargin = view1;
    }

    public static t2 bind(View view0) {
        int v = T0.iv_count_number_check;
        View view1 = b.findChildViewById(view0, v);
        if(((ImageView)view1) != null) {
            v = T0.ll_wrapper;
            View view2 = b.findChildViewById(view0, v);
            if(((LinearLayout)view2) != null) {
                v = T0.tv_count_number;
                View view3 = b.findChildViewById(view0, v);
                if(((TextView)view3) != null) {
                    v = T0.v_bottom_margin;
                    View view4 = b.findChildViewById(view0, v);
                    if(view4 != null) {
                        v = T0.v_top_margin;
                        View view5 = b.findChildViewById(view0, v);
                        if(view5 != null) {
                            return new t2(((LinearLayout)view0), ((ImageView)view1), ((LinearLayout)view2), ((TextView)view3), view4, view5);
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

    public static t2 inflate(LayoutInflater layoutInflater0) {
        return t2.inflate(layoutInflater0, null, false);
    }

    public static t2 inflate(LayoutInflater layoutInflater0, ViewGroup viewGroup0, boolean z) {
        View view0 = layoutInflater0.inflate(V0.item_select_count, viewGroup0, false);
        if(z) {
            viewGroup0.addView(view0);
        }
        return t2.bind(view0);
    }
}

