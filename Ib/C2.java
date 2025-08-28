package Ib;

import K1.a;
import K1.b;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import com.kakao.adfit.ads.media.MediaAdView;
import net.daum.android.cafe.T0;
import net.daum.android.cafe.V0;

public final class c2 implements a {
    public final LinearLayout b;
    public final LinearLayout itemPopularCardTouchArea;
    public final MediaAdView mediaAdView;
    public final CardView mediaCardView;
    public final TextView textAd;
    public final TextView textProfile;
    public final TextView textTitle;

    public c2(LinearLayout linearLayout0, LinearLayout linearLayout1, MediaAdView mediaAdView0, CardView cardView0, TextView textView0, TextView textView1, TextView textView2) {
        super();
        this.b = linearLayout0;
        this.itemPopularCardTouchArea = linearLayout1;
        this.mediaAdView = mediaAdView0;
        this.mediaCardView = cardView0;
        this.textAd = textView0;
        this.textProfile = textView1;
        this.textTitle = textView2;
    }

    public static c2 bind(View view0) {
        int v = T0.media_ad_view;
        View view1 = b.findChildViewById(view0, v);
        if(((MediaAdView)view1) != null) {
            v = T0.media_cardView;
            View view2 = b.findChildViewById(view0, v);
            if(((CardView)view2) != null) {
                v = T0.text_ad;
                View view3 = b.findChildViewById(view0, v);
                if(((TextView)view3) != null) {
                    v = T0.text_profile;
                    View view4 = b.findChildViewById(view0, v);
                    if(((TextView)view4) != null) {
                        v = T0.text_title;
                        View view5 = b.findChildViewById(view0, v);
                        if(((TextView)view5) != null) {
                            return new c2(((LinearLayout)view0), ((LinearLayout)view0), ((MediaAdView)view1), ((CardView)view2), ((TextView)view3), ((TextView)view4), ((TextView)view5));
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

    public LinearLayout getRoot() {
        return this.b;
    }

    public static c2 inflate(LayoutInflater layoutInflater0) {
        return c2.inflate(layoutInflater0, null, false);
    }

    public static c2 inflate(LayoutInflater layoutInflater0, ViewGroup viewGroup0, boolean z) {
        View view0 = layoutInflater0.inflate(V0.item_popular_native_compose_ad, viewGroup0, false);
        if(z) {
            viewGroup0.addView(view0);
        }
        return c2.bind(view0);
    }
}

