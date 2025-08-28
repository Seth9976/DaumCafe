package Ib;

import K1.a;
import K1.b;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import net.daum.android.cafe.T0;
import net.daum.android.cafe.V0;

public final class i3 implements a {
    public final LinearLayout b;
    public final LinearLayout favoriteLayout;
    public final ImageView subscribeIcon;
    public final LinearLayout subscribeLayout;

    public i3(LinearLayout linearLayout0, LinearLayout linearLayout1, ImageView imageView0, LinearLayout linearLayout2) {
        super();
        this.b = linearLayout0;
        this.favoriteLayout = linearLayout1;
        this.subscribeIcon = imageView0;
        this.subscribeLayout = linearLayout2;
    }

    public static i3 bind(View view0) {
        int v = T0.favorite_layout;
        LinearLayout linearLayout0 = (LinearLayout)b.findChildViewById(view0, v);
        if(linearLayout0 != null) {
            v = T0.subscribe_icon;
            ImageView imageView0 = (ImageView)b.findChildViewById(view0, v);
            if(imageView0 != null) {
                v = T0.subscribe_layout;
                LinearLayout linearLayout1 = (LinearLayout)b.findChildViewById(view0, v);
                if(linearLayout1 != null) {
                    return new i3(((LinearLayout)view0), linearLayout0, imageView0, linearLayout1);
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

    public static i3 inflate(LayoutInflater layoutInflater0) {
        return i3.inflate(layoutInflater0, null, false);
    }

    public static i3 inflate(LayoutInflater layoutInflater0, ViewGroup viewGroup0, boolean z) {
        View view0 = layoutInflater0.inflate(V0.view_favorite_menu, viewGroup0, false);
        if(z) {
            viewGroup0.addView(view0);
        }
        return i3.bind(view0);
    }
}

