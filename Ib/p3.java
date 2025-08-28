package Ib;

import K1.a;
import K1.b;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import net.daum.android.cafe.T0;
import net.daum.android.cafe.V0;

public final class p3 implements a {
    public final LinearLayout b;
    public final RelativeLayout deleteFromMyFeedButton;
    public final RelativeLayout unsubscribeButton;
    public final TextView unsubscribeText;

    public p3(LinearLayout linearLayout0, RelativeLayout relativeLayout0, RelativeLayout relativeLayout1, TextView textView0) {
        super();
        this.b = linearLayout0;
        this.deleteFromMyFeedButton = relativeLayout0;
        this.unsubscribeButton = relativeLayout1;
        this.unsubscribeText = textView0;
    }

    public static p3 bind(View view0) {
        int v = T0.delete_from_my_feed_button;
        RelativeLayout relativeLayout0 = (RelativeLayout)b.findChildViewById(view0, v);
        if(relativeLayout0 != null) {
            v = T0.unsubscribe_button;
            RelativeLayout relativeLayout1 = (RelativeLayout)b.findChildViewById(view0, v);
            if(relativeLayout1 != null) {
                v = T0.unsubscribe_text;
                TextView textView0 = (TextView)b.findChildViewById(view0, v);
                if(textView0 != null) {
                    return new p3(((LinearLayout)view0), relativeLayout0, relativeLayout1, textView0);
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

    public static p3 inflate(LayoutInflater layoutInflater0) {
        return p3.inflate(layoutInflater0, null, false);
    }

    public static p3 inflate(LayoutInflater layoutInflater0, ViewGroup viewGroup0, boolean z) {
        View view0 = layoutInflater0.inflate(V0.view_more_popup, viewGroup0, false);
        if(z) {
            viewGroup0.addView(view0);
        }
        return p3.bind(view0);
    }
}

