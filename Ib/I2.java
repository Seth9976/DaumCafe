package Ib;

import K1.a;
import K1.b;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import net.daum.android.cafe.T0;
import net.daum.android.cafe.V0;

public final class i2 implements a {
    public final RelativeLayout b;
    public final ImageView btnSearchHistoryRemove;
    public final TextView tvSearchHistoryDate;
    public final TextView tvSearchHistoryTitle;

    public i2(RelativeLayout relativeLayout0, ImageView imageView0, TextView textView0, TextView textView1) {
        super();
        this.b = relativeLayout0;
        this.btnSearchHistoryRemove = imageView0;
        this.tvSearchHistoryDate = textView0;
        this.tvSearchHistoryTitle = textView1;
    }

    public static i2 bind(View view0) {
        int v = T0.btn_search_history_remove;
        ImageView imageView0 = (ImageView)b.findChildViewById(view0, v);
        if(imageView0 != null) {
            v = T0.tv_search_history_date;
            TextView textView0 = (TextView)b.findChildViewById(view0, v);
            if(textView0 != null) {
                v = T0.tv_search_history_title;
                TextView textView1 = (TextView)b.findChildViewById(view0, v);
                if(textView1 != null) {
                    return new i2(((RelativeLayout)view0), imageView0, textView0, textView1);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: " + view0.getResources().getResourceName(v));
    }

    @Override  // K1.a
    public View getRoot() {
        return this.getRoot();
    }

    public RelativeLayout getRoot() {
        return this.b;
    }

    public static i2 inflate(LayoutInflater layoutInflater0) {
        return i2.inflate(layoutInflater0, null, false);
    }

    public static i2 inflate(LayoutInflater layoutInflater0, ViewGroup viewGroup0, boolean z) {
        View view0 = layoutInflater0.inflate(V0.item_search_history, viewGroup0, false);
        if(z) {
            viewGroup0.addView(view0);
        }
        return i2.bind(view0);
    }
}

