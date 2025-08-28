package Ib;

import K1.a;
import K1.b;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import net.daum.android.cafe.T0;
import net.daum.android.cafe.V0;

public final class z1 implements a {
    public final ConstraintLayout b;
    public final TextView btnHeaderUnblock;
    public final TextView btnUnblock;
    public final ConstraintLayout clBlock;
    public final Group groupBlock;
    public final Group groupHeaderBlock;
    public final View itemImageGridArticleImageBorderLeft;
    public final View itemImageGridArticleImageBorderRight;
    public final ImageView ivLogo;
    public final TextView tvHeaderTitle;
    public final TextView tvTitle;
    public final View view;

    public z1(ConstraintLayout constraintLayout0, TextView textView0, TextView textView1, ConstraintLayout constraintLayout1, Group group0, Group group1, View view0, View view1, ImageView imageView0, TextView textView2, TextView textView3, View view2) {
        super();
        this.b = constraintLayout0;
        this.btnHeaderUnblock = textView0;
        this.btnUnblock = textView1;
        this.clBlock = constraintLayout1;
        this.groupBlock = group0;
        this.groupHeaderBlock = group1;
        this.itemImageGridArticleImageBorderLeft = view0;
        this.itemImageGridArticleImageBorderRight = view1;
        this.ivLogo = imageView0;
        this.tvHeaderTitle = textView2;
        this.tvTitle = textView3;
        this.view = view2;
    }

    public static z1 bind(View view0) {
        int v = T0.btn_header_unblock;
        View view1 = b.findChildViewById(view0, v);
        if(((TextView)view1) != null) {
            v = T0.btn_unblock;
            View view2 = b.findChildViewById(view0, v);
            if(((TextView)view2) != null) {
                v = T0.group_block;
                View view3 = b.findChildViewById(view0, v);
                if(((Group)view3) != null) {
                    v = T0.group_header_block;
                    View view4 = b.findChildViewById(view0, v);
                    if(((Group)view4) != null) {
                        v = T0.item_image_grid_article_image_border_left;
                        View view5 = b.findChildViewById(view0, v);
                        if(view5 != null) {
                            v = T0.item_image_grid_article_image_border_right;
                            View view6 = b.findChildViewById(view0, v);
                            if(view6 != null) {
                                v = T0.iv_logo;
                                View view7 = b.findChildViewById(view0, v);
                                if(((ImageView)view7) != null) {
                                    v = T0.tv_header_title;
                                    View view8 = b.findChildViewById(view0, v);
                                    if(((TextView)view8) != null) {
                                        v = T0.tv_title;
                                        View view9 = b.findChildViewById(view0, v);
                                        if(((TextView)view9) != null) {
                                            v = T0.view;
                                            View view10 = b.findChildViewById(view0, v);
                                            if(view10 != null) {
                                                return new z1(((ConstraintLayout)view0), ((TextView)view1), ((TextView)view2), ((ConstraintLayout)view0), ((Group)view3), ((Group)view4), view5, view6, ((ImageView)view7), ((TextView)view8), ((TextView)view9), view10);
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

    public static z1 inflate(LayoutInflater layoutInflater0) {
        return z1.inflate(layoutInflater0, null, false);
    }

    public static z1 inflate(LayoutInflater layoutInflater0, ViewGroup viewGroup0, boolean z) {
        View view0 = layoutInflater0.inflate(V0.item_image_grid_block, viewGroup0, false);
        if(z) {
            viewGroup0.addView(view0);
        }
        return z1.bind(view0);
    }
}

