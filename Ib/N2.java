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

public final class n2 implements a {
    public final LinearLayout b;
    public final LinearLayout llRoot;
    public final TextView tvGrpname;
    public final View vTopLine;

    public n2(LinearLayout linearLayout0, LinearLayout linearLayout1, TextView textView0, View view0) {
        super();
        this.b = linearLayout0;
        this.llRoot = linearLayout1;
        this.tvGrpname = textView0;
        this.vTopLine = view0;
    }

    public static n2 bind(View view0) {
        int v = T0.tv_grpname;
        TextView textView0 = (TextView)b.findChildViewById(view0, v);
        if(textView0 != null) {
            v = T0.v_top_line;
            View view1 = b.findChildViewById(view0, v);
            if(view1 != null) {
                return new n2(((LinearLayout)view0), ((LinearLayout)view0), textView0, view1);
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

    public static n2 inflate(LayoutInflater layoutInflater0) {
        return n2.inflate(layoutInflater0, null, false);
    }

    public static n2 inflate(LayoutInflater layoutInflater0, ViewGroup viewGroup0, boolean z) {
        View view0 = layoutInflater0.inflate(V0.item_select_board_group_type, viewGroup0, false);
        if(z) {
            viewGroup0.addView(view0);
        }
        return n2.bind(view0);
    }
}

