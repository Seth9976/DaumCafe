package Ib;

import K1.a;
import K1.b;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import net.daum.android.cafe.T0;
import net.daum.android.cafe.V0;

public final class m3 implements a {
    public final RelativeLayout b;
    public final ImageView ivCommentWriterPic;
    public final LinearLayout llCommentArea;
    public final LinearLayout llCommentWriter;
    public final LinearLayout llLandingArea;
    public final LinearLayout llLandingBtn;
    public final LinearLayout llMore;
    public final LinearLayout llMoreBtn;
    public final RelativeLayout rlCommentLayout;
    public final ScrollView svCommentText;
    public final TextView tvCommentText;
    public final TextView tvCommentWriterText;

    public m3(RelativeLayout relativeLayout0, ImageView imageView0, LinearLayout linearLayout0, LinearLayout linearLayout1, LinearLayout linearLayout2, LinearLayout linearLayout3, LinearLayout linearLayout4, LinearLayout linearLayout5, RelativeLayout relativeLayout1, ScrollView scrollView0, TextView textView0, TextView textView1) {
        super();
        this.b = relativeLayout0;
        this.ivCommentWriterPic = imageView0;
        this.llCommentArea = linearLayout0;
        this.llCommentWriter = linearLayout1;
        this.llLandingArea = linearLayout2;
        this.llLandingBtn = linearLayout3;
        this.llMore = linearLayout4;
        this.llMoreBtn = linearLayout5;
        this.rlCommentLayout = relativeLayout1;
        this.svCommentText = scrollView0;
        this.tvCommentText = textView0;
        this.tvCommentWriterText = textView1;
    }

    public static m3 bind(View view0) {
        int v = T0.iv_comment_writer_pic;
        View view1 = b.findChildViewById(view0, v);
        if(((ImageView)view1) != null) {
            v = T0.ll_comment_area;
            View view2 = b.findChildViewById(view0, v);
            if(((LinearLayout)view2) != null) {
                v = T0.ll_comment_writer;
                View view3 = b.findChildViewById(view0, v);
                if(((LinearLayout)view3) != null) {
                    v = T0.ll_landing_area;
                    View view4 = b.findChildViewById(view0, v);
                    if(((LinearLayout)view4) != null) {
                        v = T0.ll_landing_btn;
                        View view5 = b.findChildViewById(view0, v);
                        if(((LinearLayout)view5) != null) {
                            v = T0.ll_more;
                            View view6 = b.findChildViewById(view0, v);
                            if(((LinearLayout)view6) != null) {
                                v = T0.ll_more_btn;
                                View view7 = b.findChildViewById(view0, v);
                                if(((LinearLayout)view7) != null) {
                                    v = T0.sv_comment_text;
                                    View view8 = b.findChildViewById(view0, v);
                                    if(((ScrollView)view8) != null) {
                                        v = T0.tv_comment_text;
                                        View view9 = b.findChildViewById(view0, v);
                                        if(((TextView)view9) != null) {
                                            v = T0.tv_comment_writer_text;
                                            View view10 = b.findChildViewById(view0, v);
                                            if(((TextView)view10) != null) {
                                                return new m3(((RelativeLayout)view0), ((ImageView)view1), ((LinearLayout)view2), ((LinearLayout)view3), ((LinearLayout)view4), ((LinearLayout)view5), ((LinearLayout)view6), ((LinearLayout)view7), ((RelativeLayout)view0), ((ScrollView)view8), ((TextView)view9), ((TextView)view10));
                                            }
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

    public RelativeLayout getRoot() {
        return this.b;
    }

    public static m3 inflate(LayoutInflater layoutInflater0) {
        return m3.inflate(layoutInflater0, null, false);
    }

    public static m3 inflate(LayoutInflater layoutInflater0, ViewGroup viewGroup0, boolean z) {
        View view0 = layoutInflater0.inflate(V0.view_image_viewer_comment, viewGroup0, false);
        if(z) {
            viewGroup0.addView(view0);
        }
        return m3.bind(view0);
    }
}

