package Ib;

import K1.a;
import K1.b;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import net.daum.android.cafe.T0;
import net.daum.android.cafe.V0;

public final class r1 implements a {
    public final ConstraintLayout b;
    public final TextView btnUnblock;
    public final ConstraintLayout clBlock;
    public final ImageView ivReply;
    public final TextView tvTitle;
    public final View vHighlight;

    public r1(ConstraintLayout constraintLayout0, TextView textView0, ConstraintLayout constraintLayout1, ImageView imageView0, TextView textView1, View view0) {
        super();
        this.b = constraintLayout0;
        this.btnUnblock = textView0;
        this.clBlock = constraintLayout1;
        this.ivReply = imageView0;
        this.tvTitle = textView1;
        this.vHighlight = view0;
    }

    public static r1 bind(View view0) {
        int v = T0.btn_unblock;
        View view1 = b.findChildViewById(view0, v);
        if(((TextView)view1) != null) {
            v = T0.iv_reply;
            View view2 = b.findChildViewById(view0, v);
            if(((ImageView)view2) != null) {
                v = T0.tv_title;
                View view3 = b.findChildViewById(view0, v);
                if(((TextView)view3) != null) {
                    v = T0.v_highlight;
                    View view4 = b.findChildViewById(view0, v);
                    if(view4 != null) {
                        return new r1(((ConstraintLayout)view0), ((TextView)view1), ((ConstraintLayout)view0), ((ImageView)view2), ((TextView)view3), view4);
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

    public ConstraintLayout getRoot() {
        return this.b;
    }

    public static r1 inflate(LayoutInflater layoutInflater0) {
        return r1.inflate(layoutInflater0, null, false);
    }

    public static r1 inflate(LayoutInflater layoutInflater0, ViewGroup viewGroup0, boolean z) {
        View view0 = layoutInflater0.inflate(V0.item_comment_block, viewGroup0, false);
        if(z) {
            viewGroup0.addView(view0);
        }
        return r1.bind(view0);
    }
}

