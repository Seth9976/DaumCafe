package Ib;

import K1.a;
import K1.b;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.kakao.emoticon.ui.widget.EmoticonView;
import net.daum.android.cafe.T0;
import net.daum.android.cafe.V0;

public final class a2 implements a {
    public final ConstraintLayout b;
    public final EmoticonView emoticonView;
    public final FrameLayout flRepresentImage;
    public final ImageView ivBadgeNew;
    public final ImageView ivBadgeOriginal;
    public final ImageView ivThumbnail;
    public final TextView tvArticleTitle;
    public final TextView tvComment;
    public final TextView tvDate;
    public final TextView tvDot;
    public final TextView tvTableName;

    public a2(ConstraintLayout constraintLayout0, EmoticonView emoticonView0, FrameLayout frameLayout0, ImageView imageView0, ImageView imageView1, ImageView imageView2, TextView textView0, TextView textView1, TextView textView2, TextView textView3, TextView textView4) {
        super();
        this.b = constraintLayout0;
        this.emoticonView = emoticonView0;
        this.flRepresentImage = frameLayout0;
        this.ivBadgeNew = imageView0;
        this.ivBadgeOriginal = imageView1;
        this.ivThumbnail = imageView2;
        this.tvArticleTitle = textView0;
        this.tvComment = textView1;
        this.tvDate = textView2;
        this.tvDot = textView3;
        this.tvTableName = textView4;
    }

    public static a2 bind(View view0) {
        int v = T0.emoticon_view;
        View view1 = b.findChildViewById(view0, v);
        if(((EmoticonView)view1) != null) {
            v = T0.fl_represent_image;
            View view2 = b.findChildViewById(view0, v);
            if(((FrameLayout)view2) != null) {
                v = T0.iv_badge_new;
                View view3 = b.findChildViewById(view0, v);
                if(((ImageView)view3) != null) {
                    v = T0.iv_badge_original;
                    View view4 = b.findChildViewById(view0, v);
                    if(((ImageView)view4) != null) {
                        v = T0.iv_thumbnail;
                        View view5 = b.findChildViewById(view0, v);
                        if(((ImageView)view5) != null) {
                            v = T0.tv_article_title;
                            View view6 = b.findChildViewById(view0, v);
                            if(((TextView)view6) != null) {
                                v = T0.tv_comment;
                                View view7 = b.findChildViewById(view0, v);
                                if(((TextView)view7) != null) {
                                    v = T0.tv_date;
                                    View view8 = b.findChildViewById(view0, v);
                                    if(((TextView)view8) != null) {
                                        v = T0.tv_dot;
                                        View view9 = b.findChildViewById(view0, v);
                                        if(((TextView)view9) != null) {
                                            v = T0.tv_table_name;
                                            View view10 = b.findChildViewById(view0, v);
                                            if(((TextView)view10) != null) {
                                                return new a2(((ConstraintLayout)view0), ((EmoticonView)view1), ((FrameLayout)view2), ((ImageView)view3), ((ImageView)view4), ((ImageView)view5), ((TextView)view6), ((TextView)view7), ((TextView)view8), ((TextView)view9), ((TextView)view10));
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

    public ConstraintLayout getRoot() {
        return this.b;
    }

    public static a2 inflate(LayoutInflater layoutInflater0) {
        return a2.inflate(layoutInflater0, null, false);
    }

    public static a2 inflate(LayoutInflater layoutInflater0, ViewGroup viewGroup0, boolean z) {
        View view0 = layoutInflater0.inflate(V0.item_otable_searched_comment, viewGroup0, false);
        if(z) {
            viewGroup0.addView(view0);
        }
        return a2.bind(view0);
    }
}

