package Ib;

import K1.a;
import K1.b;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import net.daum.android.cafe.T0;
import net.daum.android.cafe.V0;

public final class s2 implements a {
    public final LinearLayout b;
    public final RelativeLayout rlWrapper;
    public final TextView tvCount;
    public final TextView tvTitle;
    public final View vTopMargin;

    public s2(LinearLayout linearLayout0, RelativeLayout relativeLayout0, TextView textView0, TextView textView1, View view0) {
        super();
        this.b = linearLayout0;
        this.rlWrapper = relativeLayout0;
        this.tvCount = textView0;
        this.tvTitle = textView1;
        this.vTopMargin = view0;
    }

    public static s2 bind(View view0) {
        int v = T0.rl_wrapper;
        View view1 = b.findChildViewById(view0, v);
        if(((RelativeLayout)view1) != null) {
            v = T0.tv_count;
            View view2 = b.findChildViewById(view0, v);
            if(((TextView)view2) != null) {
                v = T0.tv_title;
                View view3 = b.findChildViewById(view0, v);
                if(((TextView)view3) != null) {
                    v = T0.v_top_margin;
                    View view4 = b.findChildViewById(view0, v);
                    if(view4 != null) {
                        return new s2(((LinearLayout)view0), ((RelativeLayout)view1), ((TextView)view2), ((TextView)view3), view4);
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

    public static s2 inflate(LayoutInflater layoutInflater0) {
        return s2.inflate(layoutInflater0, null, false);
    }

    public static s2 inflate(LayoutInflater layoutInflater0, ViewGroup viewGroup0, boolean z) {
        View view0 = layoutInflater0.inflate(V0.item_select_cafe_fav_cafes_end, viewGroup0, false);
        if(z) {
            viewGroup0.addView(view0);
        }
        return s2.bind(view0);
    }
}

