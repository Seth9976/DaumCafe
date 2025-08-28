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

public final class j1 implements a {
    public final LinearLayout b;
    public final ImageView ivBadgeNew;
    public final TextView tvRegDate;
    public final TextView tvTitle;

    public j1(ImageView imageView0, LinearLayout linearLayout0, TextView textView0, TextView textView1) {
        super();
        this.b = linearLayout0;
        this.ivBadgeNew = imageView0;
        this.tvRegDate = textView0;
        this.tvTitle = textView1;
    }

    public static j1 bind(View view0) {
        int v = T0.iv_badge_new;
        ImageView imageView0 = (ImageView)b.findChildViewById(view0, v);
        if(imageView0 != null) {
            v = T0.tv_reg_date;
            TextView textView0 = (TextView)b.findChildViewById(view0, v);
            if(textView0 != null) {
                v = T0.tv_title;
                TextView textView1 = (TextView)b.findChildViewById(view0, v);
                if(textView1 != null) {
                    return new j1(imageView0, ((LinearLayout)view0), textView0, textView1);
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

    public static j1 inflate(LayoutInflater layoutInflater0) {
        return j1.inflate(layoutInflater0, null, false);
    }

    public static j1 inflate(LayoutInflater layoutInflater0, ViewGroup viewGroup0, boolean z) {
        View view0 = layoutInflater0.inflate(V0.item_apply_list, viewGroup0, false);
        if(z) {
            viewGroup0.addView(view0);
        }
        return j1.bind(view0);
    }
}

