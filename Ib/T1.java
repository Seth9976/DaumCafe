package Ib;

import K1.a;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import net.daum.android.cafe.V0;

public final class t1 implements a {
    public final TextView b;

    public t1(TextView textView0) {
        super();
        this.b = textView0;
    }

    public static t1 bind(View view0) {
        if(view0 == null) {
            throw new NullPointerException("rootView");
        }
        return new t1(((TextView)view0));
    }

    @Override  // K1.a
    public View getRoot() {
        return this.getRoot();
    }

    public TextView getRoot() {
        return this.b;
    }

    public static t1 inflate(LayoutInflater layoutInflater0) {
        return t1.inflate(layoutInflater0, null, false);
    }

    public static t1 inflate(LayoutInflater layoutInflater0, ViewGroup viewGroup0, boolean z) {
        View view0 = layoutInflater0.inflate(V0.item_comment_over_count, viewGroup0, false);
        if(z) {
            viewGroup0.addView(view0);
        }
        return t1.bind(view0);
    }
}

