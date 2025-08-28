package Ib;

import K1.a;
import K1.b;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import net.daum.android.cafe.T0;
import net.daum.android.cafe.V0;

public final class q2 implements a {
    public final FrameLayout b;
    public final ImageView ivIcon;
    public final LinearLayout llWrapper;
    public final TextView tvGrpname;
    public final View vMarginFirst;
    public final View vMarginLast;

    public q2(FrameLayout frameLayout0, ImageView imageView0, LinearLayout linearLayout0, TextView textView0, View view0, View view1) {
        super();
        this.b = frameLayout0;
        this.ivIcon = imageView0;
        this.llWrapper = linearLayout0;
        this.tvGrpname = textView0;
        this.vMarginFirst = view0;
        this.vMarginLast = view1;
    }

    public static q2 bind(View view0) {
        int v = T0.iv_icon;
        View view1 = b.findChildViewById(view0, v);
        if(((ImageView)view1) != null) {
            v = T0.ll_wrapper;
            View view2 = b.findChildViewById(view0, v);
            if(((LinearLayout)view2) != null) {
                v = T0.tv_grpname;
                View view3 = b.findChildViewById(view0, v);
                if(((TextView)view3) != null) {
                    v = T0.v_margin_first;
                    View view4 = b.findChildViewById(view0, v);
                    if(view4 != null) {
                        v = T0.v_margin_last;
                        View view5 = b.findChildViewById(view0, v);
                        if(view5 != null) {
                            return new q2(((FrameLayout)view0), ((ImageView)view1), ((LinearLayout)view2), ((TextView)view3), view4, view5);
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

    public static q2 inflate(LayoutInflater layoutInflater0) {
        return q2.inflate(layoutInflater0, null, false);
    }

    public static q2 inflate(LayoutInflater layoutInflater0, ViewGroup viewGroup0, boolean z) {
        View view0 = layoutInflater0.inflate(V0.item_select_cafe, viewGroup0, false);
        if(z) {
            viewGroup0.addView(view0);
        }
        return q2.bind(view0);
    }
}

