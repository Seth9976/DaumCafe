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
import net.daum.android.cafe.widget.FavoriteButton;

public final class h2 implements a {
    public final ConstraintLayout b;
    public final FavoriteButton btnFavorite;
    public final ImageView ivProfile;
    public final ConstraintLayout rootLayout;
    public final TextView tvNickname;
    public final TextView tvRolename;

    public h2(ConstraintLayout constraintLayout0, FavoriteButton favoriteButton0, ImageView imageView0, ConstraintLayout constraintLayout1, TextView textView0, TextView textView1) {
        super();
        this.b = constraintLayout0;
        this.btnFavorite = favoriteButton0;
        this.ivProfile = imageView0;
        this.rootLayout = constraintLayout1;
        this.tvNickname = textView0;
        this.tvRolename = textView1;
    }

    public static h2 bind(View view0) {
        int v = T0.btn_favorite;
        View view1 = b.findChildViewById(view0, v);
        if(((FavoriteButton)view1) != null) {
            v = T0.iv_profile;
            View view2 = b.findChildViewById(view0, v);
            if(((ImageView)view2) != null) {
                v = T0.tv_nickname;
                View view3 = b.findChildViewById(view0, v);
                if(((TextView)view3) != null) {
                    v = T0.tv_rolename;
                    View view4 = b.findChildViewById(view0, v);
                    if(((TextView)view4) != null) {
                        return new h2(((ConstraintLayout)view0), ((FavoriteButton)view1), ((ImageView)view2), ((ConstraintLayout)view0), ((TextView)view3), ((TextView)view4));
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

    public static h2 inflate(LayoutInflater layoutInflater0) {
        return h2.inflate(layoutInflater0, null, false);
    }

    public static h2 inflate(LayoutInflater layoutInflater0, ViewGroup viewGroup0, boolean z) {
        View view0 = layoutInflater0.inflate(V0.item_profile_following, viewGroup0, false);
        if(z) {
            viewGroup0.addView(view0);
        }
        return h2.bind(view0);
    }
}

