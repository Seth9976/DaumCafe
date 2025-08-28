package Ib;

import K1.a;
import K1.b;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.TextView;
import net.daum.android.cafe.T0;
import net.daum.android.cafe.V0;

public final class x3 implements a {
    public final View b;
    public final ImageButton closeButton;
    public final TextView homeVisitCntText;
    public final TextView lastcntdtText;
    public final TextView regdtText;
    public final LinearLayout saLayout;
    public final TextView saText;
    public final TextView totArticleCntText;
    public final TextView totCommentCntText;
    public final TextView userIdText;

    public x3(View view0, ImageButton imageButton0, TextView textView0, TextView textView1, TextView textView2, LinearLayout linearLayout0, TextView textView3, TextView textView4, TextView textView5, TextView textView6) {
        super();
        this.b = view0;
        this.closeButton = imageButton0;
        this.homeVisitCntText = textView0;
        this.lastcntdtText = textView1;
        this.regdtText = textView2;
        this.saLayout = linearLayout0;
        this.saText = textView3;
        this.totArticleCntText = textView4;
        this.totCommentCntText = textView5;
        this.userIdText = textView6;
    }

    public static x3 bind(View view0) {
        int v = T0.close_button;
        View view1 = b.findChildViewById(view0, v);
        if(((ImageButton)view1) != null) {
            v = T0.home_visit_cnt_text;
            View view2 = b.findChildViewById(view0, v);
            if(((TextView)view2) != null) {
                v = T0.lastcntdt_text;
                View view3 = b.findChildViewById(view0, v);
                if(((TextView)view3) != null) {
                    v = T0.regdt_text;
                    View view4 = b.findChildViewById(view0, v);
                    if(((TextView)view4) != null) {
                        v = T0.sa_layout;
                        View view5 = b.findChildViewById(view0, v);
                        if(((LinearLayout)view5) != null) {
                            v = T0.sa_text;
                            View view6 = b.findChildViewById(view0, v);
                            if(((TextView)view6) != null) {
                                v = T0.tot_article_cnt_text;
                                View view7 = b.findChildViewById(view0, v);
                                if(((TextView)view7) != null) {
                                    v = T0.tot_comment_cnt_text;
                                    View view8 = b.findChildViewById(view0, v);
                                    if(((TextView)view8) != null) {
                                        v = T0.user_id_text;
                                        View view9 = b.findChildViewById(view0, v);
                                        if(((TextView)view9) != null) {
                                            return new x3(view0, ((ImageButton)view1), ((TextView)view2), ((TextView)view3), ((TextView)view4), ((LinearLayout)view5), ((TextView)view6), ((TextView)view7), ((TextView)view8), ((TextView)view9));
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
        return this.b;
    }

    public static x3 inflate(LayoutInflater layoutInflater0, ViewGroup viewGroup0) {
        if(viewGroup0 == null) {
            throw new NullPointerException("parent");
        }
        layoutInflater0.inflate(V0.view_profile_user_info, viewGroup0);
        return x3.bind(viewGroup0);
    }
}

