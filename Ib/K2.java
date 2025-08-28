package Ib;

import K1.a;
import K1.b;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.kakao.emoticon.ui.widget.EmoticonView;
import net.daum.android.cafe.T0;
import net.daum.android.cafe.V0;

public final class k2 implements a {
    public final FrameLayout attachLayout;
    public final LinearLayout b;
    public final TextView contentText;
    public final EmoticonView emoticonView;
    public final TextView extraInfoText;
    public final TextView nickNameText;
    public final TextView originalText;
    public final ImageView playImage;
    public final ImageView thumbnailImage;

    public k2(LinearLayout linearLayout0, FrameLayout frameLayout0, TextView textView0, EmoticonView emoticonView0, TextView textView1, TextView textView2, TextView textView3, ImageView imageView0, ImageView imageView1) {
        super();
        this.b = linearLayout0;
        this.attachLayout = frameLayout0;
        this.contentText = textView0;
        this.emoticonView = emoticonView0;
        this.extraInfoText = textView1;
        this.nickNameText = textView2;
        this.originalText = textView3;
        this.playImage = imageView0;
        this.thumbnailImage = imageView1;
    }

    public static k2 bind(View view0) {
        int v = T0.attach_layout;
        View view1 = b.findChildViewById(view0, v);
        if(((FrameLayout)view1) != null) {
            v = T0.content_text;
            View view2 = b.findChildViewById(view0, v);
            if(((TextView)view2) != null) {
                v = T0.emoticon_view;
                View view3 = b.findChildViewById(view0, v);
                if(((EmoticonView)view3) != null) {
                    v = T0.extra_info_text;
                    View view4 = b.findChildViewById(view0, v);
                    if(((TextView)view4) != null) {
                        v = T0.nick_name_text;
                        View view5 = b.findChildViewById(view0, v);
                        if(((TextView)view5) != null) {
                            v = T0.original_text;
                            View view6 = b.findChildViewById(view0, v);
                            if(((TextView)view6) != null) {
                                v = T0.play_image;
                                View view7 = b.findChildViewById(view0, v);
                                if(((ImageView)view7) != null) {
                                    v = T0.thumbnail_image;
                                    View view8 = b.findChildViewById(view0, v);
                                    if(((ImageView)view8) != null) {
                                        return new k2(((LinearLayout)view0), ((FrameLayout)view1), ((TextView)view2), ((EmoticonView)view3), ((TextView)view4), ((TextView)view5), ((TextView)view6), ((ImageView)view7), ((ImageView)view8));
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

    public static k2 inflate(LayoutInflater layoutInflater0) {
        return k2.inflate(layoutInflater0, null, false);
    }

    public static k2 inflate(LayoutInflater layoutInflater0, ViewGroup viewGroup0, boolean z) {
        View view0 = layoutInflater0.inflate(V0.item_search_result_comment, viewGroup0, false);
        if(z) {
            viewGroup0.addView(view0);
        }
        return k2.bind(view0);
    }
}

