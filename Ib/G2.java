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

public final class g2 implements a {
    public final ConstraintLayout b;
    public final ImageView btnDelete;
    public final ImageView ivProfile;
    public final ConstraintLayout rootLayout;
    public final TextView tvNickname;
    public final TextView tvRolename;

    public g2(ConstraintLayout constraintLayout0, ImageView imageView0, ImageView imageView1, ConstraintLayout constraintLayout1, TextView textView0, TextView textView1) {
        super();
        this.b = constraintLayout0;
        this.btnDelete = imageView0;
        this.ivProfile = imageView1;
        this.rootLayout = constraintLayout1;
        this.tvNickname = textView0;
        this.tvRolename = textView1;
    }

    public static g2 bind(View view0) {
        int v = T0.btn_delete;
        View view1 = b.findChildViewById(view0, v);
        if(((ImageView)view1) != null) {
            v = T0.iv_profile;
            View view2 = b.findChildViewById(view0, v);
            if(((ImageView)view2) != null) {
                v = T0.tv_nickname;
                View view3 = b.findChildViewById(view0, v);
                if(((TextView)view3) != null) {
                    v = T0.tv_rolename;
                    View view4 = b.findChildViewById(view0, v);
                    if(((TextView)view4) != null) {
                        return new g2(((ConstraintLayout)view0), ((ImageView)view1), ((ImageView)view2), ((ConstraintLayout)view0), ((TextView)view3), ((TextView)view4));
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

    public static g2 inflate(LayoutInflater layoutInflater0) {
        return g2.inflate(layoutInflater0, null, false);
    }

    public static g2 inflate(LayoutInflater layoutInflater0, ViewGroup viewGroup0, boolean z) {
        View view0 = layoutInflater0.inflate(V0.item_profile_follower, viewGroup0, false);
        if(z) {
            viewGroup0.addView(view0);
        }
        return g2.bind(view0);
    }
}

