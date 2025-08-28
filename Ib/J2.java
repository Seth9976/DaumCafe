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

public final class j2 implements a {
    public final LinearLayout b;
    public final TextView boardNameText;
    public final TextView commentButton;
    public final TextView contentText;
    public final TextView extraInfoText;
    public final TextView nickNameText;
    public final ImageView thumbnailImage;
    public final TextView titleText;

    public j2(LinearLayout linearLayout0, TextView textView0, TextView textView1, TextView textView2, TextView textView3, TextView textView4, ImageView imageView0, TextView textView5) {
        super();
        this.b = linearLayout0;
        this.boardNameText = textView0;
        this.commentButton = textView1;
        this.contentText = textView2;
        this.extraInfoText = textView3;
        this.nickNameText = textView4;
        this.thumbnailImage = imageView0;
        this.titleText = textView5;
    }

    public static j2 bind(View view0) {
        int v = T0.board_name_text;
        View view1 = b.findChildViewById(view0, v);
        if(((TextView)view1) != null) {
            v = T0.comment_button;
            View view2 = b.findChildViewById(view0, v);
            if(((TextView)view2) != null) {
                v = T0.content_text;
                View view3 = b.findChildViewById(view0, v);
                if(((TextView)view3) != null) {
                    v = T0.extra_info_text;
                    View view4 = b.findChildViewById(view0, v);
                    if(((TextView)view4) != null) {
                        v = T0.nick_name_text;
                        View view5 = b.findChildViewById(view0, v);
                        if(((TextView)view5) != null) {
                            v = T0.thumbnail_image;
                            View view6 = b.findChildViewById(view0, v);
                            if(((ImageView)view6) != null) {
                                v = T0.title_text;
                                View view7 = b.findChildViewById(view0, v);
                                if(((TextView)view7) != null) {
                                    return new j2(((LinearLayout)view0), ((TextView)view1), ((TextView)view2), ((TextView)view3), ((TextView)view4), ((TextView)view5), ((ImageView)view6), ((TextView)view7));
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

    public static j2 inflate(LayoutInflater layoutInflater0) {
        return j2.inflate(layoutInflater0, null, false);
    }

    public static j2 inflate(LayoutInflater layoutInflater0, ViewGroup viewGroup0, boolean z) {
        View view0 = layoutInflater0.inflate(V0.item_search_result_board_article, viewGroup0, false);
        if(z) {
            viewGroup0.addView(view0);
        }
        return j2.bind(view0);
    }
}

