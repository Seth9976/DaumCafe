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
import net.daum.android.cafe.widget.CommentButton;

public final class f2 implements a {
    public final LinearLayout b;
    public final CommentButton commentButton;
    public final TextView fldnameText;
    public final LinearLayout rootLayout;
    public final TextView subTitleText;
    public final ImageView thumbnailImage;
    public final TextView titleText;

    public f2(LinearLayout linearLayout0, CommentButton commentButton0, TextView textView0, LinearLayout linearLayout1, TextView textView1, ImageView imageView0, TextView textView2) {
        super();
        this.b = linearLayout0;
        this.commentButton = commentButton0;
        this.fldnameText = textView0;
        this.rootLayout = linearLayout1;
        this.subTitleText = textView1;
        this.thumbnailImage = imageView0;
        this.titleText = textView2;
    }

    public static f2 bind(View view0) {
        int v = T0.comment_button;
        View view1 = b.findChildViewById(view0, v);
        if(((CommentButton)view1) != null) {
            v = T0.fldname_text;
            View view2 = b.findChildViewById(view0, v);
            if(((TextView)view2) != null) {
                v = T0.sub_title_text;
                View view3 = b.findChildViewById(view0, v);
                if(((TextView)view3) != null) {
                    v = T0.thumbnail_image;
                    View view4 = b.findChildViewById(view0, v);
                    if(((ImageView)view4) != null) {
                        v = T0.title_text;
                        View view5 = b.findChildViewById(view0, v);
                        if(((TextView)view5) != null) {
                            return new f2(((LinearLayout)view0), ((CommentButton)view1), ((TextView)view2), ((LinearLayout)view0), ((TextView)view3), ((ImageView)view4), ((TextView)view5));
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

    public static f2 inflate(LayoutInflater layoutInflater0) {
        return f2.inflate(layoutInflater0, null, false);
    }

    public static f2 inflate(LayoutInflater layoutInflater0, ViewGroup viewGroup0, boolean z) {
        View view0 = layoutInflater0.inflate(V0.item_profile_comment_article, viewGroup0, false);
        if(z) {
            viewGroup0.addView(view0);
        }
        return f2.bind(view0);
    }
}

