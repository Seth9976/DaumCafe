package Ib;

import K1.a;
import K1.b;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import net.daum.android.cafe.T0;
import net.daum.android.cafe.V0;
import net.daum.android.cafe.activity.myfeed.subscribe.widget.AdCircleImageView;
import net.daum.android.cafe.activity.myfeed.subscribe.widget.ThumbnailImageView;

public final class z2 implements a {
    public final View adView;
    public final RelativeLayout b;
    public final AdCircleImageView iconView;
    public final ThumbnailImageView mediaAdView;
    public final View nameView;
    public final RelativeLayout profileLayout;
    public final View titleView;

    public z2(RelativeLayout relativeLayout0, View view0, AdCircleImageView adCircleImageView0, ThumbnailImageView thumbnailImageView0, View view1, RelativeLayout relativeLayout1, View view2) {
        super();
        this.b = relativeLayout0;
        this.adView = view0;
        this.iconView = adCircleImageView0;
        this.mediaAdView = thumbnailImageView0;
        this.nameView = view1;
        this.profileLayout = relativeLayout1;
        this.titleView = view2;
    }

    public static z2 bind(View view0) {
        int v = T0.ad_view;
        View view1 = b.findChildViewById(view0, v);
        if(view1 != null) {
            v = T0.icon_view;
            View view2 = b.findChildViewById(view0, v);
            if(((AdCircleImageView)view2) != null) {
                v = T0.media_ad_view;
                View view3 = b.findChildViewById(view0, v);
                if(((ThumbnailImageView)view3) != null) {
                    v = T0.name_view;
                    View view4 = b.findChildViewById(view0, v);
                    if(view4 != null) {
                        v = T0.profile_layout;
                        View view5 = b.findChildViewById(view0, v);
                        if(((RelativeLayout)view5) != null) {
                            v = T0.title_view;
                            View view6 = b.findChildViewById(view0, v);
                            if(view6 != null) {
                                return new z2(((RelativeLayout)view0), view1, ((AdCircleImageView)view2), ((ThumbnailImageView)view3), view4, ((RelativeLayout)view5), view6);
                            }
                        }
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

    public RelativeLayout getRoot() {
        return this.b;
    }

    public static z2 inflate(LayoutInflater layoutInflater0) {
        return z2.inflate(layoutInflater0, null, false);
    }

    public static z2 inflate(LayoutInflater layoutInflater0, ViewGroup viewGroup0, boolean z) {
        View view0 = layoutInflater0.inflate(V0.item_subscribe_ad_placeholder, viewGroup0, false);
        if(z) {
            viewGroup0.addView(view0);
        }
        return z2.bind(view0);
    }
}

