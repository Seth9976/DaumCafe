package Ib;

import K1.a;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ProgressBar;
import net.daum.android.cafe.V0;

public final class s1 implements a {
    public final ProgressBar b;

    public s1(ProgressBar progressBar0) {
        super();
        this.b = progressBar0;
    }

    public static s1 bind(View view0) {
        if(view0 == null) {
            throw new NullPointerException("rootView");
        }
        return new s1(((ProgressBar)view0));
    }

    @Override  // K1.a
    public View getRoot() {
        return this.getRoot();
    }

    public ProgressBar getRoot() {
        return this.b;
    }

    public static s1 inflate(LayoutInflater layoutInflater0) {
        return s1.inflate(layoutInflater0, null, false);
    }

    public static s1 inflate(LayoutInflater layoutInflater0, ViewGroup viewGroup0, boolean z) {
        View view0 = layoutInflater0.inflate(V0.item_comment_loading, viewGroup0, false);
        if(z) {
            viewGroup0.addView(view0);
        }
        return s1.bind(view0);
    }
}

