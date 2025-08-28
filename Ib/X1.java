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

public final class x1 implements a {
    public final LinearLayout b;
    public final TextView btnUnsubscribe;
    public final ImageView ivIcon;
    public final LinearLayout llRoot;
    public final TextView tvCount;
    public final TextView tvFldname;
    public final TextView tvGrpname;

    public x1(LinearLayout linearLayout0, TextView textView0, ImageView imageView0, LinearLayout linearLayout1, TextView textView1, TextView textView2, TextView textView3) {
        super();
        this.b = linearLayout0;
        this.btnUnsubscribe = textView0;
        this.ivIcon = imageView0;
        this.llRoot = linearLayout1;
        this.tvCount = textView1;
        this.tvFldname = textView2;
        this.tvGrpname = textView3;
    }

    public static x1 bind(View view0) {
        int v = T0.btn_unsubscribe;
        View view1 = b.findChildViewById(view0, v);
        if(((TextView)view1) != null) {
            v = T0.iv_icon;
            View view2 = b.findChildViewById(view0, v);
            if(((ImageView)view2) != null) {
                v = T0.tv_count;
                View view3 = b.findChildViewById(view0, v);
                if(((TextView)view3) != null) {
                    v = T0.tv_fldname;
                    View view4 = b.findChildViewById(view0, v);
                    if(((TextView)view4) != null) {
                        v = T0.tv_grpname;
                        View view5 = b.findChildViewById(view0, v);
                        if(((TextView)view5) != null) {
                            return new x1(((LinearLayout)view0), ((TextView)view1), ((ImageView)view2), ((LinearLayout)view0), ((TextView)view3), ((TextView)view4), ((TextView)view5));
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

    public static x1 inflate(LayoutInflater layoutInflater0) {
        return x1.inflate(layoutInflater0, null, false);
    }

    public static x1 inflate(LayoutInflater layoutInflater0, ViewGroup viewGroup0, boolean z) {
        View view0 = layoutInflater0.inflate(V0.item_hotply_board, viewGroup0, false);
        if(z) {
            viewGroup0.addView(view0);
        }
        return x1.bind(view0);
    }
}

