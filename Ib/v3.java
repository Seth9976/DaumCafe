package Ib;

import K1.a;
import K1.b;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import net.daum.android.cafe.T0;
import net.daum.android.cafe.V0;

public final class v3 implements a {
    public final FrameLayout b;
    public final ImageView ivImage;
    public final ImageView ivRemove;
    public final FrameLayout progress;
    public final View vMarkBlackImage;

    public v3(FrameLayout frameLayout0, ImageView imageView0, ImageView imageView1, FrameLayout frameLayout1, View view0) {
        super();
        this.b = frameLayout0;
        this.ivImage = imageView0;
        this.ivRemove = imageView1;
        this.progress = frameLayout1;
        this.vMarkBlackImage = view0;
    }

    public static v3 bind(View view0) {
        int v = T0.iv_image;
        View view1 = b.findChildViewById(view0, v);
        if(((ImageView)view1) != null) {
            v = T0.iv_remove;
            View view2 = b.findChildViewById(view0, v);
            if(((ImageView)view2) != null) {
                v = T0.v_mark_black_image;
                View view3 = b.findChildViewById(view0, v);
                if(view3 != null) {
                    return new v3(((FrameLayout)view0), ((ImageView)view1), ((ImageView)view2), ((FrameLayout)view0), view3);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: " + view0.getResources().getResourceName(v));
    }

    @Override  // K1.a
    public View getRoot() {
        return this.getRoot();
    }

    public FrameLayout getRoot() {
        return this.b;
    }

    public static v3 inflate(LayoutInflater layoutInflater0) {
        return v3.inflate(layoutInflater0, null, false);
    }

    public static v3 inflate(LayoutInflater layoutInflater0, ViewGroup viewGroup0, boolean z) {
        View view0 = layoutInflater0.inflate(V0.view_otable_comment_writer_attach_photo_item, viewGroup0, false);
        if(z) {
            viewGroup0.addView(view0);
        }
        return v3.bind(view0);
    }
}

