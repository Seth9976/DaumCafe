package Ib;

import K1.a;
import K1.b;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import net.daum.android.cafe.T0;
import net.daum.android.cafe.V0;

public final class k1 implements a {
    public final ConstraintLayout b;
    public final TextView btnUnblock;
    public final ConstraintLayout clBlock;
    public final TextView tvTitle;

    public k1(ConstraintLayout constraintLayout0, TextView textView0, ConstraintLayout constraintLayout1, TextView textView1) {
        super();
        this.b = constraintLayout0;
        this.btnUnblock = textView0;
        this.clBlock = constraintLayout1;
        this.tvTitle = textView1;
    }

    public static k1 bind(View view0) {
        int v = T0.btn_unblock;
        TextView textView0 = (TextView)b.findChildViewById(view0, v);
        if(textView0 != null) {
            int v1 = T0.tv_title;
            TextView textView1 = (TextView)b.findChildViewById(view0, v1);
            if(textView1 != null) {
                return new k1(((ConstraintLayout)view0), textView0, ((ConstraintLayout)view0), textView1);
            }
            v = v1;
        }
        throw new NullPointerException("Missing required view with ID: " + view0.getResources().getResourceName(v));
    }

    @Override  // K1.a
    public View getRoot() {
        return this.getRoot();
    }

    public ConstraintLayout getRoot() {
        return this.b;
    }

    public static k1 inflate(LayoutInflater layoutInflater0) {
        return k1.inflate(layoutInflater0, null, false);
    }

    public static k1 inflate(LayoutInflater layoutInflater0, ViewGroup viewGroup0, boolean z) {
        View view0 = layoutInflater0.inflate(V0.item_article_block, viewGroup0, false);
        if(z) {
            viewGroup0.addView(view0);
        }
        return k1.bind(view0);
    }
}

