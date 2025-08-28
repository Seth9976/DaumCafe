package Ib;

import K1.a;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import net.daum.android.cafe.V0;

public final class n1 implements a {
    public final ImageView b;
    public final ImageView bannerImage;

    public n1(ImageView imageView0, ImageView imageView1) {
        super();
        this.b = imageView0;
        this.bannerImage = imageView1;
    }

    public static n1 bind(View view0) {
        if(view0 == null) {
            throw new NullPointerException("rootView");
        }
        return new n1(((ImageView)view0), ((ImageView)view0));
    }

    @Override  // K1.a
    public View getRoot() {
        return this.getRoot();
    }

    public ImageView getRoot() {
        return this.b;
    }

    public static n1 inflate(LayoutInflater layoutInflater0) {
        return n1.inflate(layoutInflater0, null, false);
    }

    public static n1 inflate(LayoutInflater layoutInflater0, ViewGroup viewGroup0, boolean z) {
        View view0 = layoutInflater0.inflate(V0.item_cafe_home_entrance_image, viewGroup0, false);
        if(z) {
            viewGroup0.addView(view0);
        }
        return n1.bind(view0);
    }
}

