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
import net.daum.android.cafe.widget.CircleView;

public final class p1 implements a {
    public final LinearLayout b;
    public final CircleView cvColor;
    public final LinearLayout llRoot;
    public final TextView tvName;
    public final View vCheck;

    public p1(LinearLayout linearLayout0, CircleView circleView0, LinearLayout linearLayout1, TextView textView0, View view0) {
        super();
        this.b = linearLayout0;
        this.cvColor = circleView0;
        this.llRoot = linearLayout1;
        this.tvName = textView0;
        this.vCheck = view0;
    }

    public static p1 bind(View view0) {
        int v = T0.cv_color;
        View view1 = b.findChildViewById(view0, v);
        if(((CircleView)view1) != null) {
            v = T0.tv_name;
            View view2 = b.findChildViewById(view0, v);
            if(((TextView)view2) != null) {
                v = T0.v_check;
                View view3 = b.findChildViewById(view0, v);
                if(view3 != null) {
                    return new p1(((LinearLayout)view0), ((CircleView)view1), ((LinearLayout)view0), ((TextView)view2), view3);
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

    public static p1 inflate(LayoutInflater layoutInflater0) {
        return p1.inflate(layoutInflater0, null, false);
    }

    public static p1 inflate(LayoutInflater layoutInflater0, ViewGroup viewGroup0, boolean z) {
        View view0 = layoutInflater0.inflate(V0.item_category, viewGroup0, false);
        if(z) {
            viewGroup0.addView(view0);
        }
        return p1.bind(view0);
    }
}

