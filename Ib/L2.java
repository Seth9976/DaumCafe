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

public final class l2 implements a {
    public final LinearLayout b;
    public final TextView commentButton;
    public final TextView extraInfoText;
    public final TextView nickNameText;
    public final ImageView thumbnailImage;
    public final TextView titleText;

    public l2(LinearLayout linearLayout0, TextView textView0, TextView textView1, TextView textView2, ImageView imageView0, TextView textView3) {
        super();
        this.b = linearLayout0;
        this.commentButton = textView0;
        this.extraInfoText = textView1;
        this.nickNameText = textView2;
        this.thumbnailImage = imageView0;
        this.titleText = textView3;
    }

    public static l2 bind(View view0) {
        int v = T0.comment_button;
        View view1 = b.findChildViewById(view0, v);
        if(((TextView)view1) != null) {
            v = T0.extra_info_text;
            View view2 = b.findChildViewById(view0, v);
            if(((TextView)view2) != null) {
                v = T0.nick_name_text;
                View view3 = b.findChildViewById(view0, v);
                if(((TextView)view3) != null) {
                    v = T0.thumbnail_image;
                    View view4 = b.findChildViewById(view0, v);
                    if(((ImageView)view4) != null) {
                        v = T0.title_text;
                        View view5 = b.findChildViewById(view0, v);
                        if(((TextView)view5) != null) {
                            return new l2(((LinearLayout)view0), ((TextView)view1), ((TextView)view2), ((TextView)view3), ((ImageView)view4), ((TextView)view5));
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

    public static l2 inflate(LayoutInflater layoutInflater0) {
        return l2.inflate(layoutInflater0, null, false);
    }

    public static l2 inflate(LayoutInflater layoutInflater0, ViewGroup viewGroup0, boolean z) {
        View view0 = layoutInflater0.inflate(V0.item_search_result_memo_article, viewGroup0, false);
        if(z) {
            viewGroup0.addView(view0);
        }
        return l2.bind(view0);
    }
}

