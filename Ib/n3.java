package Ib;

import K1.a;
import K1.b;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import net.daum.android.cafe.T0;
import net.daum.android.cafe.V0;

public final class n3 implements a {
    public final LinearLayout b;
    public final LinearLayout notificationButton;
    public final ImageView notificationIcon;
    public final TextView notificationText;
    public final LinearLayout subscriptionButton;
    public final ImageView subscriptionIcon;
    public final TextView subscriptionText;

    public n3(LinearLayout linearLayout0, LinearLayout linearLayout1, ImageView imageView0, TextView textView0, LinearLayout linearLayout2, ImageView imageView1, TextView textView1) {
        super();
        this.b = linearLayout0;
        this.notificationButton = linearLayout1;
        this.notificationIcon = imageView0;
        this.notificationText = textView0;
        this.subscriptionButton = linearLayout2;
        this.subscriptionIcon = imageView1;
        this.subscriptionText = textView1;
    }

    public static n3 bind(View view0) {
        int v = T0.notification_button;
        View view1 = b.findChildViewById(view0, v);
        if(((LinearLayout)view1) != null) {
            v = T0.notification_icon;
            View view2 = b.findChildViewById(view0, v);
            if(((ImageView)view2) != null) {
                v = T0.notification_text;
                View view3 = b.findChildViewById(view0, v);
                if(((TextView)view3) != null) {
                    v = T0.subscription_button;
                    View view4 = b.findChildViewById(view0, v);
                    if(((LinearLayout)view4) != null) {
                        v = T0.subscription_icon;
                        View view5 = b.findChildViewById(view0, v);
                        if(((ImageView)view5) != null) {
                            v = T0.subscription_text;
                            View view6 = b.findChildViewById(view0, v);
                            if(((TextView)view6) != null) {
                                return new n3(((LinearLayout)view0), ((LinearLayout)view1), ((ImageView)view2), ((TextView)view3), ((LinearLayout)view4), ((ImageView)view5), ((TextView)view6));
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

    public LinearLayout getRoot() {
        return this.b;
    }

    public static n3 inflate(LayoutInflater layoutInflater0) {
        return n3.inflate(layoutInflater0, null, false);
    }

    public static n3 inflate(LayoutInflater layoutInflater0, ViewGroup viewGroup0, boolean z) {
        View view0 = layoutInflater0.inflate(V0.view_keyword_noti_setting, viewGroup0, false);
        if(z) {
            viewGroup0.addView(view0);
        }
        return n3.bind(view0);
    }
}

