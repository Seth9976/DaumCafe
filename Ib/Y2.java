package Ib;

import K1.a;
import K1.b;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.kakao.adfit.ads.media.MediaAdView;
import net.daum.android.cafe.T0;
import net.daum.android.cafe.V0;
import net.daum.android.cafe.activity.myfeed.subscribe.widget.AdCircleImageView;

public final class y2 implements a {
    public final TextView adText;
    public final RelativeLayout b;
    public final AdCircleImageView iconImage;
    public final MediaAdView mediaAdView;
    public final TextView nameText;
    public final RelativeLayout profileLayout;
    public final RelativeLayout rlRoot;
    public final TextView titleText;

    public y2(RelativeLayout relativeLayout0, TextView textView0, AdCircleImageView adCircleImageView0, MediaAdView mediaAdView0, TextView textView1, RelativeLayout relativeLayout1, RelativeLayout relativeLayout2, TextView textView2) {
        super();
        this.b = relativeLayout0;
        this.adText = textView0;
        this.iconImage = adCircleImageView0;
        this.mediaAdView = mediaAdView0;
        this.nameText = textView1;
        this.profileLayout = relativeLayout1;
        this.rlRoot = relativeLayout2;
        this.titleText = textView2;
    }

    public static y2 bind(View view0) {
        int v = T0.ad_text;
        View view1 = b.findChildViewById(view0, v);
        if(((TextView)view1) != null) {
            v = T0.icon_image;
            View view2 = b.findChildViewById(view0, v);
            if(((AdCircleImageView)view2) != null) {
                v = T0.media_ad_view;
                View view3 = b.findChildViewById(view0, v);
                if(((MediaAdView)view3) != null) {
                    v = T0.name_text;
                    View view4 = b.findChildViewById(view0, v);
                    if(((TextView)view4) != null) {
                        v = T0.profile_layout;
                        View view5 = b.findChildViewById(view0, v);
                        if(((RelativeLayout)view5) != null) {
                            v = T0.title_text;
                            View view6 = b.findChildViewById(view0, v);
                            if(((TextView)view6) != null) {
                                return new y2(((RelativeLayout)view0), ((TextView)view1), ((AdCircleImageView)view2), ((MediaAdView)view3), ((TextView)view4), ((RelativeLayout)view5), ((RelativeLayout)view0), ((TextView)view6));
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

    public static y2 inflate(LayoutInflater layoutInflater0) {
        return y2.inflate(layoutInflater0, null, false);
    }

    public static y2 inflate(LayoutInflater layoutInflater0, ViewGroup viewGroup0, boolean z) {
        View view0 = layoutInflater0.inflate(V0.item_subscribe_ad, viewGroup0, false);
        if(z) {
            viewGroup0.addView(view0);
        }
        return y2.bind(view0);
    }
}

