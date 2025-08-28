package Ib;

import K1.a;
import K1.b;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import androidx.viewpager2.widget.ViewPager2;
import net.daum.android.cafe.T0;
import net.daum.android.cafe.V0;
import net.daum.android.cafe.activity.cafe.home.view.CafeHomeImageView;
import net.daum.android.cafe.v5.presentation.screen.view.CafePagerIndicatorComposeView;

public final class k3 implements a {
    public final ConstraintLayout b;
    public final FrameLayout banner;
    public final ViewPager2 bannerPager;
    public final CafeHomeImageView bgImage;
    public final ConstraintLayout cafeHomeHeader;
    public final View cafeHomeSubViewBgGradation;
    public final ImageView cafeHomeSubViewCafeIcon;
    public final ImageView cafeHomeSubViewCafeIconEmblem;
    public final FrameLayout cafeHomeSubViewCafeIconWrapper;
    public final TextView cafeHomeSubViewFoldTitle;
    public final View cafeHomeSubViewProfileBgManageBtn;
    public final TextView cafeHomeSubViewUnfoldSubtitleMember;
    public final TextView cafeHomeSubViewUnfoldSubtitleVisit;
    public final RelativeLayout cafeIcon;
    public final Guideline guideInfoLayerBottom;
    public final CafePagerIndicatorComposeView indicator;
    public final LinearLayout infoLayer;
    public final View singleItemIndicatorMargin;

    public k3(ConstraintLayout constraintLayout0, FrameLayout frameLayout0, ViewPager2 viewPager20, CafeHomeImageView cafeHomeImageView0, ConstraintLayout constraintLayout1, View view0, ImageView imageView0, ImageView imageView1, FrameLayout frameLayout1, TextView textView0, View view1, TextView textView1, TextView textView2, RelativeLayout relativeLayout0, Guideline guideline0, CafePagerIndicatorComposeView cafePagerIndicatorComposeView0, LinearLayout linearLayout0, View view2) {
        super();
        this.b = constraintLayout0;
        this.banner = frameLayout0;
        this.bannerPager = viewPager20;
        this.bgImage = cafeHomeImageView0;
        this.cafeHomeHeader = constraintLayout1;
        this.cafeHomeSubViewBgGradation = view0;
        this.cafeHomeSubViewCafeIcon = imageView0;
        this.cafeHomeSubViewCafeIconEmblem = imageView1;
        this.cafeHomeSubViewCafeIconWrapper = frameLayout1;
        this.cafeHomeSubViewFoldTitle = textView0;
        this.cafeHomeSubViewProfileBgManageBtn = view1;
        this.cafeHomeSubViewUnfoldSubtitleMember = textView1;
        this.cafeHomeSubViewUnfoldSubtitleVisit = textView2;
        this.cafeIcon = relativeLayout0;
        this.guideInfoLayerBottom = guideline0;
        this.indicator = cafePagerIndicatorComposeView0;
        this.infoLayer = linearLayout0;
        this.singleItemIndicatorMargin = view2;
    }

    public static k3 bind(View view0) {
        int v = T0.banner;
        View view1 = b.findChildViewById(view0, v);
        if(((FrameLayout)view1) != null) {
            v = T0.banner_pager;
            View view2 = b.findChildViewById(view0, v);
            if(((ViewPager2)view2) != null) {
                v = T0.bg_image;
                View view3 = b.findChildViewById(view0, v);
                if(((CafeHomeImageView)view3) != null) {
                    v = T0.cafe_home_sub_view_bg_gradation;
                    View view4 = b.findChildViewById(view0, v);
                    if(view4 != null) {
                        v = T0.cafe_home_sub_view_cafe_icon;
                        View view5 = b.findChildViewById(view0, v);
                        if(((ImageView)view5) != null) {
                            v = T0.cafe_home_sub_view_cafe_icon_emblem;
                            View view6 = b.findChildViewById(view0, v);
                            if(((ImageView)view6) != null) {
                                v = T0.cafe_home_sub_view_cafe_icon_wrapper;
                                View view7 = b.findChildViewById(view0, v);
                                if(((FrameLayout)view7) != null) {
                                    v = T0.cafe_home_sub_view_fold_title;
                                    View view8 = b.findChildViewById(view0, v);
                                    if(((TextView)view8) != null) {
                                        v = T0.cafe_home_sub_view_profile_bg_manage_btn;
                                        View view9 = b.findChildViewById(view0, v);
                                        if(view9 != null) {
                                            v = T0.cafe_home_sub_view_unfold_subtitle_member;
                                            View view10 = b.findChildViewById(view0, v);
                                            if(((TextView)view10) != null) {
                                                v = T0.cafe_home_sub_view_unfold_subtitle_visit;
                                                View view11 = b.findChildViewById(view0, v);
                                                if(((TextView)view11) != null) {
                                                    v = T0.cafeIcon;
                                                    View view12 = b.findChildViewById(view0, v);
                                                    if(((RelativeLayout)view12) != null) {
                                                        v = T0.guide_info_layer_bottom;
                                                        View view13 = b.findChildViewById(view0, v);
                                                        if(((Guideline)view13) != null) {
                                                            v = T0.indicator;
                                                            View view14 = b.findChildViewById(view0, v);
                                                            if(((CafePagerIndicatorComposeView)view14) != null) {
                                                                v = T0.info_layer;
                                                                View view15 = b.findChildViewById(view0, v);
                                                                if(((LinearLayout)view15) != null) {
                                                                    v = T0.single_item_indicator_margin;
                                                                    View view16 = b.findChildViewById(view0, v);
                                                                    if(view16 != null) {
                                                                        return new k3(((ConstraintLayout)view0), ((FrameLayout)view1), ((ViewPager2)view2), ((CafeHomeImageView)view3), ((ConstraintLayout)view0), view4, ((ImageView)view5), ((ImageView)view6), ((FrameLayout)view7), ((TextView)view8), view9, ((TextView)view10), ((TextView)view11), ((RelativeLayout)view12), ((Guideline)view13), ((CafePagerIndicatorComposeView)view14), ((LinearLayout)view15), view16);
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

    public static k3 inflate(LayoutInflater layoutInflater0) {
        return k3.inflate(layoutInflater0, null, false);
    }

    public static k3 inflate(LayoutInflater layoutInflater0, ViewGroup viewGroup0, boolean z) {
        View view0 = layoutInflater0.inflate(V0.view_gen_cafe_home_header, viewGroup0, false);
        if(z) {
            viewGroup0.addView(view0);
        }
        return k3.bind(view0);
    }
}

