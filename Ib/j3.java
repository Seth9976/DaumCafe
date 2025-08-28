package Ib;

import K1.a;
import K1.b;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import net.daum.android.cafe.T0;
import net.daum.android.cafe.V0;

public final class j3 implements a {
    public final LinearLayout b;
    public final RelativeLayout favoriteButton;
    public final ImageView favoriteIcon;
    public final RelativeLayout notificationButton;
    public final ImageView notificationIcon;

    public j3(LinearLayout linearLayout0, RelativeLayout relativeLayout0, ImageView imageView0, RelativeLayout relativeLayout1, ImageView imageView1) {
        super();
        this.b = linearLayout0;
        this.favoriteButton = relativeLayout0;
        this.favoriteIcon = imageView0;
        this.notificationButton = relativeLayout1;
        this.notificationIcon = imageView1;
    }

    public static j3 bind(View view0) {
        int v = T0.favorite_button;
        View view1 = b.findChildViewById(view0, v);
        if(((RelativeLayout)view1) != null) {
            v = T0.favorite_icon;
            View view2 = b.findChildViewById(view0, v);
            if(((ImageView)view2) != null) {
                v = T0.notification_button;
                View view3 = b.findChildViewById(view0, v);
                if(((RelativeLayout)view3) != null) {
                    v = T0.notification_icon;
                    View view4 = b.findChildViewById(view0, v);
                    if(((ImageView)view4) != null) {
                        return new j3(((LinearLayout)view0), ((RelativeLayout)view1), ((ImageView)view2), ((RelativeLayout)view3), ((ImageView)view4));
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

    public LinearLayout getRoot() {
        return this.b;
    }

    public static j3 inflate(LayoutInflater layoutInflater0) {
        return j3.inflate(layoutInflater0, null, false);
    }

    public static j3 inflate(LayoutInflater layoutInflater0, ViewGroup viewGroup0, boolean z) {
        View view0 = layoutInflater0.inflate(V0.view_favorite_popup, viewGroup0, false);
        if(z) {
            viewGroup0.addView(view0);
        }
        return j3.bind(view0);
    }
}

