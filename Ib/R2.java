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

public final class r2 implements a {
    public final LinearLayout b;
    public final LinearLayout llWrapper;
    public final TextView tvCount;
    public final TextView tvTitle;

    public r2(LinearLayout linearLayout0, LinearLayout linearLayout1, TextView textView0, TextView textView1) {
        super();
        this.b = linearLayout0;
        this.llWrapper = linearLayout1;
        this.tvCount = textView0;
        this.tvTitle = textView1;
    }

    public static r2 bind(View view0) {
        int v = T0.ll_wrapper;
        LinearLayout linearLayout0 = (LinearLayout)b.findChildViewById(view0, v);
        if(linearLayout0 != null) {
            v = T0.tv_count;
            TextView textView0 = (TextView)b.findChildViewById(view0, v);
            if(textView0 != null) {
                v = T0.tv_title;
                TextView textView1 = (TextView)b.findChildViewById(view0, v);
                if(textView1 != null) {
                    return new r2(((LinearLayout)view0), linearLayout0, textView0, textView1);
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

    public static r2 inflate(LayoutInflater layoutInflater0) {
        return r2.inflate(layoutInflater0, null, false);
    }

    public static r2 inflate(LayoutInflater layoutInflater0, ViewGroup viewGroup0, boolean z) {
        View view0 = layoutInflater0.inflate(V0.item_select_cafe_fav_cafes, viewGroup0, false);
        if(z) {
            viewGroup0.addView(view0);
        }
        return r2.bind(view0);
    }
}

