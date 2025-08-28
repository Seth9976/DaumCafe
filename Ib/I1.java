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

public final class i1 implements a {
    public final ConstraintLayout b;
    public final ConstraintLayout clLayout;
    public final ImageView ivIcon;
    public final TextView tvDescription;

    public i1(ImageView imageView0, TextView textView0, ConstraintLayout constraintLayout0, ConstraintLayout constraintLayout1) {
        super();
        this.b = constraintLayout0;
        this.clLayout = constraintLayout1;
        this.ivIcon = imageView0;
        this.tvDescription = textView0;
    }

    public static i1 bind(View view0) {
        int v = T0.iv_icon;
        ImageView imageView0 = (ImageView)b.findChildViewById(view0, v);
        if(imageView0 != null) {
            v = T0.tv_description;
            TextView textView0 = (TextView)b.findChildViewById(view0, v);
            if(textView0 != null) {
                return new i1(imageView0, textView0, ((ConstraintLayout)view0), ((ConstraintLayout)view0));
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

    public static i1 inflate(LayoutInflater layoutInflater0) {
        return i1.inflate(layoutInflater0, null, false);
    }

    public static i1 inflate(LayoutInflater layoutInflater0, ViewGroup viewGroup0, boolean z) {
        View view0 = layoutInflater0.inflate(V0.image_item_view_load_failure, viewGroup0, false);
        if(z) {
            viewGroup0.addView(view0);
        }
        return i1.bind(view0);
    }
}

