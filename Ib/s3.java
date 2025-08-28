package Ib;

import K1.a;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import net.daum.android.cafe.V0;

public final class s3 implements a {
    public final LinearLayout b;

    public s3(LinearLayout linearLayout0) {
        super();
        this.b = linearLayout0;
    }

    public static s3 bind(View view0) {
        if(view0 == null) {
            throw new NullPointerException("rootView");
        }
        return new s3(((LinearLayout)view0));
    }

    @Override  // K1.a
    public View getRoot() {
        return this.getRoot();
    }

    public LinearLayout getRoot() {
        return this.b;
    }

    public static s3 inflate(LayoutInflater layoutInflater0) {
        return s3.inflate(layoutInflater0, null, false);
    }

    public static s3 inflate(LayoutInflater layoutInflater0, ViewGroup viewGroup0, boolean z) {
        View view0 = layoutInflater0.inflate(V0.view_my_friend_empty, viewGroup0, false);
        if(z) {
            viewGroup0.addView(view0);
        }
        return s3.bind(view0);
    }
}

