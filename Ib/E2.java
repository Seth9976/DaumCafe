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

public final class e2 implements a {
    public final ConstraintLayout b;
    public final TextView btnUnblock;
    public final ImageView ivProfile;
    public final ConstraintLayout rootLayout;
    public final TextView tvNickname;

    public e2(ImageView imageView0, TextView textView0, TextView textView1, ConstraintLayout constraintLayout0, ConstraintLayout constraintLayout1) {
        super();
        this.b = constraintLayout0;
        this.btnUnblock = textView0;
        this.ivProfile = imageView0;
        this.rootLayout = constraintLayout1;
        this.tvNickname = textView1;
    }

    public static e2 bind(View view0) {
        int v = T0.btn_unblock;
        View view1 = b.findChildViewById(view0, v);
        if(((TextView)view1) != null) {
            v = T0.iv_profile;
            View view2 = b.findChildViewById(view0, v);
            if(((ImageView)view2) != null) {
                v = T0.tv_nickname;
                View view3 = b.findChildViewById(view0, v);
                if(((TextView)view3) != null) {
                    return new e2(((ImageView)view2), ((TextView)view1), ((TextView)view3), ((ConstraintLayout)view0), ((ConstraintLayout)view0));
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

    public static e2 inflate(LayoutInflater layoutInflater0) {
        return e2.inflate(layoutInflater0, null, false);
    }

    public static e2 inflate(LayoutInflater layoutInflater0, ViewGroup viewGroup0, boolean z) {
        View view0 = layoutInflater0.inflate(V0.item_profile_block, viewGroup0, false);
        if(z) {
            viewGroup0.addView(view0);
        }
        return e2.bind(view0);
    }
}

