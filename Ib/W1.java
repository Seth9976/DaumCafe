package Ib;

import K1.a;
import K1.b;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.kakao.adfit.ads.media.MediaAdView;
import net.daum.android.cafe.T0;
import net.daum.android.cafe.V0;

public final class w1 implements a {
    public final LinearLayout b;
    public final LinearLayout itemPopularCardTouchArea;
    public final MediaAdView mediaAdView;

    public w1(LinearLayout linearLayout0, LinearLayout linearLayout1, MediaAdView mediaAdView0) {
        super();
        this.b = linearLayout0;
        this.itemPopularCardTouchArea = linearLayout1;
        this.mediaAdView = mediaAdView0;
    }

    public static w1 bind(View view0) {
        int v = T0.media_ad_view;
        MediaAdView mediaAdView0 = (MediaAdView)b.findChildViewById(view0, v);
        if(mediaAdView0 == null) {
            throw new NullPointerException("Missing required view with ID: " + view0.getResources().getResourceName(v));
        }
        return new w1(((LinearLayout)view0), ((LinearLayout)view0), mediaAdView0);
    }

    @Override  // K1.a
    public View getRoot() {
        return this.getRoot();
    }

    public LinearLayout getRoot() {
        return this.b;
    }

    public static w1 inflate(LayoutInflater layoutInflater0) {
        return w1.inflate(layoutInflater0, null, false);
    }

    public static w1 inflate(LayoutInflater layoutInflater0, ViewGroup viewGroup0, boolean z) {
        View view0 = layoutInflater0.inflate(V0.item_home_native_compose_ad, viewGroup0, false);
        if(z) {
            viewGroup0.addView(view0);
        }
        return w1.bind(view0);
    }
}

