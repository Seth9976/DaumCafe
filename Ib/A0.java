package Ib;

import K1.a;
import K1.b;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.Guideline;
import net.daum.android.cafe.T0;
import net.daum.android.cafe.V0;
import net.daum.android.cafe.activity.cafe.home.view.CafeHomeImageView;
import net.daum.android.cafe.widget.cafelayout.CafeLayout;

public final class a0 implements a {
    public final CafeLayout b;
    public final ImageView backgroundEditButtonImageView;
    public final FrameLayout banner;
    public final ImageView bannerImageView;
    public final View cafeHomeSubViewBgGradation;
    public final CafeLayout cafeLayout;
    public final Guideline guideInfoLayerBottom;
    public final CafeHomeImageView homeImageBackground;
    public final ImageView iconEditButtonImageView;
    public final ImageView imageIconImageView;
    public final FrameLayout imageIconWrapper;
    public final LinearLayout infoLayer;

    public a0(CafeLayout cafeLayout0, ImageView imageView0, FrameLayout frameLayout0, ImageView imageView1, View view0, CafeLayout cafeLayout1, Guideline guideline0, CafeHomeImageView cafeHomeImageView0, ImageView imageView2, ImageView imageView3, FrameLayout frameLayout1, LinearLayout linearLayout0) {
        super();
        this.b = cafeLayout0;
        this.backgroundEditButtonImageView = imageView0;
        this.banner = frameLayout0;
        this.bannerImageView = imageView1;
        this.cafeHomeSubViewBgGradation = view0;
        this.cafeLayout = cafeLayout1;
        this.guideInfoLayerBottom = guideline0;
        this.homeImageBackground = cafeHomeImageView0;
        this.iconEditButtonImageView = imageView2;
        this.imageIconImageView = imageView3;
        this.imageIconWrapper = frameLayout1;
        this.infoLayer = linearLayout0;
    }

    public static a0 bind(View view0) {
        int v = T0.background_edit_button_image_view;
        View view1 = b.findChildViewById(view0, v);
        if(((ImageView)view1) != null) {
            v = T0.banner;
            View view2 = b.findChildViewById(view0, v);
            if(((FrameLayout)view2) != null) {
                v = T0.banner_image_view;
                View view3 = b.findChildViewById(view0, v);
                if(((ImageView)view3) != null) {
                    v = T0.cafe_home_sub_view_bg_gradation;
                    View view4 = b.findChildViewById(view0, v);
                    if(view4 != null) {
                        v = T0.guide_info_layer_bottom;
                        View view5 = b.findChildViewById(view0, v);
                        if(((Guideline)view5) != null) {
                            v = T0.home_image_background;
                            View view6 = b.findChildViewById(view0, v);
                            if(((CafeHomeImageView)view6) != null) {
                                v = T0.icon_edit_button_image_view;
                                View view7 = b.findChildViewById(view0, v);
                                if(((ImageView)view7) != null) {
                                    v = T0.image_icon_image_view;
                                    View view8 = b.findChildViewById(view0, v);
                                    if(((ImageView)view8) != null) {
                                        v = T0.image_icon_wrapper;
                                        View view9 = b.findChildViewById(view0, v);
                                        if(((FrameLayout)view9) != null) {
                                            v = T0.info_layer;
                                            View view10 = b.findChildViewById(view0, v);
                                            if(((LinearLayout)view10) != null) {
                                                return new a0(((CafeLayout)view0), ((ImageView)view1), ((FrameLayout)view2), ((ImageView)view3), view4, ((CafeLayout)view0), ((Guideline)view5), ((CafeHomeImageView)view6), ((ImageView)view7), ((ImageView)view8), ((FrameLayout)view9), ((LinearLayout)view10));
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

    public CafeLayout getRoot() {
        return this.b;
    }

    public static a0 inflate(LayoutInflater layoutInflater0) {
        return a0.inflate(layoutInflater0, null, false);
    }

    public static a0 inflate(LayoutInflater layoutInflater0, ViewGroup viewGroup0, boolean z) {
        View view0 = layoutInflater0.inflate(V0.fragment_edit_cafe_home, viewGroup0, false);
        if(z) {
            viewGroup0.addView(view0);
        }
        return a0.bind(view0);
    }
}

