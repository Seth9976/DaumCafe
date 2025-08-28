package Ib;

import K1.a;
import K1.b;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.kakao.adfit.ads.media.MediaAdView;
import net.daum.android.cafe.T0;
import net.daum.android.cafe.V0;

public final class m1 implements a {
    public final FrameLayout b;
    public final ImageView ivPlaceholder;
    public final MediaAdView mediaAdView;

    public m1(FrameLayout frameLayout0, ImageView imageView0, MediaAdView mediaAdView0) {
        super();
        this.b = frameLayout0;
        this.ivPlaceholder = imageView0;
        this.mediaAdView = mediaAdView0;
    }

    public static m1 bind(View view0) {
        int v = T0.iv_placeholder;
        ImageView imageView0 = (ImageView)b.findChildViewById(view0, v);
        if(imageView0 != null) {
            v = T0.media_ad_view;
            MediaAdView mediaAdView0 = (MediaAdView)b.findChildViewById(view0, v);
            if(mediaAdView0 != null) {
                return new m1(((FrameLayout)view0), imageView0, mediaAdView0);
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

    public static m1 inflate(LayoutInflater layoutInflater0) {
        return m1.inflate(layoutInflater0, null, false);
    }

    public static m1 inflate(LayoutInflater layoutInflater0, ViewGroup viewGroup0, boolean z) {
        View view0 = layoutInflater0.inflate(V0.item_cafe_home_entrance_advertisement, viewGroup0, false);
        if(z) {
            viewGroup0.addView(view0);
        }
        return m1.bind(view0);
    }
}

