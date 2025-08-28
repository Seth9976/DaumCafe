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

public final class u1 implements a {
    public final ConstraintLayout b;
    public final ConstraintLayout clOcafeProfileList;
    public final TextView tvReadUpToHere;

    public u1(ConstraintLayout constraintLayout0, ConstraintLayout constraintLayout1, TextView textView0) {
        super();
        this.b = constraintLayout0;
        this.clOcafeProfileList = constraintLayout1;
        this.tvReadUpToHere = textView0;
    }

    public static u1 bind(View view0) {
        int v = T0.tv_read_up_to_here;
        TextView textView0 = (TextView)b.findChildViewById(view0, v);
        if(textView0 == null) {
            throw new NullPointerException("Missing required view with ID: " + view0.getResources().getResourceName(v));
        }
        return new u1(((ConstraintLayout)view0), ((ConstraintLayout)view0), textView0);
    }

    @Override  // K1.a
    public View getRoot() {
        return this.getRoot();
    }

    public ConstraintLayout getRoot() {
        return this.b;
    }

    public static u1 inflate(LayoutInflater layoutInflater0) {
        return u1.inflate(layoutInflater0, null, false);
    }

    public static u1 inflate(LayoutInflater layoutInflater0, ViewGroup viewGroup0, boolean z) {
        View view0 = layoutInflater0.inflate(V0.item_comment_read_up_to_here, viewGroup0, false);
        if(z) {
            viewGroup0.addView(view0);
        }
        return u1.bind(view0);
    }
}

