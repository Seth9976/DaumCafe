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

public final class q3 implements a {
    public final LinearLayout b;
    public final RelativeLayout deleteFromMyFeedButton;
    public final RelativeLayout unsubscribeFromAllBoardButton;
    public final TextView unsubscribeFromAllBoardEndText;
    public final TextView unsubscribeFromAllBoardStartText;
    public final TextView unsubscribeFromAllBoardText;
    public final RelativeLayout unsubscribeFromBoardButton;
    public final TextView unsubscribeFromBoardEndText;
    public final TextView unsubscribeFromBoardStartText;
    public final TextView unsubscribeFromBoardText;

    public q3(LinearLayout linearLayout0, RelativeLayout relativeLayout0, RelativeLayout relativeLayout1, TextView textView0, TextView textView1, TextView textView2, RelativeLayout relativeLayout2, TextView textView3, TextView textView4, TextView textView5) {
        super();
        this.b = linearLayout0;
        this.deleteFromMyFeedButton = relativeLayout0;
        this.unsubscribeFromAllBoardButton = relativeLayout1;
        this.unsubscribeFromAllBoardEndText = textView0;
        this.unsubscribeFromAllBoardStartText = textView1;
        this.unsubscribeFromAllBoardText = textView2;
        this.unsubscribeFromBoardButton = relativeLayout2;
        this.unsubscribeFromBoardEndText = textView3;
        this.unsubscribeFromBoardStartText = textView4;
        this.unsubscribeFromBoardText = textView5;
    }

    public static q3 bind(View view0) {
        int v = T0.delete_from_my_feed_button;
        View view1 = b.findChildViewById(view0, v);
        if(((RelativeLayout)view1) != null) {
            v = T0.unsubscribe_from_all_board_button;
            View view2 = b.findChildViewById(view0, v);
            if(((RelativeLayout)view2) != null) {
                v = T0.unsubscribe_from_all_board_end_text;
                View view3 = b.findChildViewById(view0, v);
                if(((TextView)view3) != null) {
                    v = T0.unsubscribe_from_all_board_start_text;
                    View view4 = b.findChildViewById(view0, v);
                    if(((TextView)view4) != null) {
                        v = T0.unsubscribe_from_all_board_text;
                        View view5 = b.findChildViewById(view0, v);
                        if(((TextView)view5) != null) {
                            v = T0.unsubscribe_from_board_button;
                            View view6 = b.findChildViewById(view0, v);
                            if(((RelativeLayout)view6) != null) {
                                v = T0.unsubscribe_from_board_end_text;
                                View view7 = b.findChildViewById(view0, v);
                                if(((TextView)view7) != null) {
                                    v = T0.unsubscribe_from_board_start_text;
                                    View view8 = b.findChildViewById(view0, v);
                                    if(((TextView)view8) != null) {
                                        v = T0.unsubscribe_from_board_text;
                                        View view9 = b.findChildViewById(view0, v);
                                        if(((TextView)view9) != null) {
                                            return new q3(((LinearLayout)view0), ((RelativeLayout)view1), ((RelativeLayout)view2), ((TextView)view3), ((TextView)view4), ((TextView)view5), ((RelativeLayout)view6), ((TextView)view7), ((TextView)view8), ((TextView)view9));
                                        }
                                    }
                                }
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

    public static q3 inflate(LayoutInflater layoutInflater0) {
        return q3.inflate(layoutInflater0, null, false);
    }

    public static q3 inflate(LayoutInflater layoutInflater0, ViewGroup viewGroup0, boolean z) {
        View view0 = layoutInflater0.inflate(V0.view_more_popup_for_keyword, viewGroup0, false);
        if(z) {
            viewGroup0.addView(view0);
        }
        return q3.bind(view0);
    }
}

