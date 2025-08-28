package Ib;

import K1.a;
import K1.b;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import net.daum.android.cafe.T0;
import net.daum.android.cafe.V0;

public final class y1 implements a {
    public final ConstraintLayout b;
    public final ConstraintLayout itemImageGridArticle;
    public final TextView itemImageGridArticleCommentCount;
    public final TextView itemImageGridArticleDate;
    public final ImageView itemImageGridArticleGifImage;
    public final ImageView itemImageGridArticleImage;
    public final View itemImageGridArticleImageBorderLeft;
    public final View itemImageGridArticleImageBorderRight;
    public final ImageView itemImageGridArticleTextHolder;
    public final TextView itemImageGridArticleTextTitle;
    public final TextView itemImageGridArticleWriter;
    public final ImageView ivLogo;
    public final View view;

    public y1(ConstraintLayout constraintLayout0, ConstraintLayout constraintLayout1, TextView textView0, TextView textView1, ImageView imageView0, ImageView imageView1, View view0, View view1, ImageView imageView2, TextView textView2, TextView textView3, ImageView imageView3, View view2) {
        super();
        this.b = constraintLayout0;
        this.itemImageGridArticle = constraintLayout1;
        this.itemImageGridArticleCommentCount = textView0;
        this.itemImageGridArticleDate = textView1;
        this.itemImageGridArticleGifImage = imageView0;
        this.itemImageGridArticleImage = imageView1;
        this.itemImageGridArticleImageBorderLeft = view0;
        this.itemImageGridArticleImageBorderRight = view1;
        this.itemImageGridArticleTextHolder = imageView2;
        this.itemImageGridArticleTextTitle = textView2;
        this.itemImageGridArticleWriter = textView3;
        this.ivLogo = imageView3;
        this.view = view2;
    }

    public static y1 bind(View view0) {
        int v = T0.item_image_grid_article_comment_count;
        View view1 = b.findChildViewById(view0, v);
        if(((TextView)view1) != null) {
            v = T0.item_image_grid_article_date;
            View view2 = b.findChildViewById(view0, v);
            if(((TextView)view2) != null) {
                v = T0.item_image_grid_article_gif_image;
                View view3 = b.findChildViewById(view0, v);
                if(((ImageView)view3) != null) {
                    v = T0.item_image_grid_article_image;
                    View view4 = b.findChildViewById(view0, v);
                    if(((ImageView)view4) != null) {
                        v = T0.item_image_grid_article_image_border_left;
                        View view5 = b.findChildViewById(view0, v);
                        if(view5 != null) {
                            v = T0.item_image_grid_article_image_border_right;
                            View view6 = b.findChildViewById(view0, v);
                            if(view6 != null) {
                                v = T0.item_image_grid_article_text_holder;
                                View view7 = b.findChildViewById(view0, v);
                                if(((ImageView)view7) != null) {
                                    v = T0.item_image_grid_article_text_title;
                                    View view8 = b.findChildViewById(view0, v);
                                    if(((TextView)view8) != null) {
                                        v = T0.item_image_grid_article_writer;
                                        View view9 = b.findChildViewById(view0, v);
                                        if(((TextView)view9) != null) {
                                            v = T0.iv_logo;
                                            View view10 = b.findChildViewById(view0, v);
                                            if(((ImageView)view10) != null) {
                                                v = T0.view;
                                                View view11 = b.findChildViewById(view0, v);
                                                if(view11 != null) {
                                                    return new y1(((ConstraintLayout)view0), ((ConstraintLayout)view0), ((TextView)view1), ((TextView)view2), ((ImageView)view3), ((ImageView)view4), view5, view6, ((ImageView)view7), ((TextView)view8), ((TextView)view9), ((ImageView)view10), view11);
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

    public static y1 inflate(LayoutInflater layoutInflater0) {
        return y1.inflate(layoutInflater0, null, false);
    }

    public static y1 inflate(LayoutInflater layoutInflater0, ViewGroup viewGroup0, boolean z) {
        View view0 = layoutInflater0.inflate(V0.item_image_grid_article, viewGroup0, false);
        if(z) {
            viewGroup0.addView(view0);
        }
        return y1.bind(view0);
    }
}

