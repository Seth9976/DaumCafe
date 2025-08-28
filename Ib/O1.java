package Ib;

import K1.a;
import K1.b;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.kakao.adfit.ads.ba.BannerAdView;
import net.daum.android.cafe.T0;
import net.daum.android.cafe.V0;

public final class o1 implements a {
    public final FrameLayout b;
    public final BannerAdView bannerAdView;
    public final FrameLayout flRoot;
    public final ImageView ivPlaceholder;

    public o1(FrameLayout frameLayout0, BannerAdView bannerAdView0, FrameLayout frameLayout1, ImageView imageView0) {
        super();
        this.b = frameLayout0;
        this.bannerAdView = bannerAdView0;
        this.flRoot = frameLayout1;
        this.ivPlaceholder = imageView0;
    }

    public static o1 bind(View view0) {
        int v = T0.banner_ad_view;
        BannerAdView bannerAdView0 = (BannerAdView)b.findChildViewById(view0, v);
        if(bannerAdView0 != null) {
            int v1 = T0.iv_placeholder;
            ImageView imageView0 = (ImageView)b.findChildViewById(view0, v1);
            if(imageView0 != null) {
                return new o1(((FrameLayout)view0), bannerAdView0, ((FrameLayout)view0), imageView0);
            }
            v = v1;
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

    public static o1 inflate(LayoutInflater layoutInflater0) {
        return o1.inflate(layoutInflater0, null, false);
    }

    public static o1 inflate(LayoutInflater layoutInflater0, ViewGroup viewGroup0, boolean z) {
        View view0 = layoutInflater0.inflate(V0.item_cafe_home_entrance_new_advertisement, viewGroup0, false);
        if(z) {
            viewGroup0.addView(view0);
        }
        return o1.bind(view0);
    }
}

