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
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import androidx.constraintlayout.widget.Guideline;
import androidx.viewpager2.widget.ViewPager2;
import net.daum.android.cafe.T0;
import net.daum.android.cafe.V0;
import net.daum.android.cafe.activity.cafe.home.view.fancafe.CheerupWidgetView;
import net.daum.android.cafe.v5.presentation.screen.view.CafePagerIndicatorComposeView;

public final class h3 implements a {
    public final ConstraintLayout b;
    public final LinearLayoutCompat badgeOfficialFanCafe;
    public final LinearLayoutCompat badgeOfficialManaged;
    public final LinearLayoutCompat badgeStarJoin;
    public final FrameLayout banner;
    public final ViewPager2 bannerPager;
    public final LinearLayoutCompat cafeInfoLayer;
    public final CheerupWidgetView cheerupWidgetView;
    public final TextView dateText;
    public final FrameLayout foldNavigationBar;
    public final ImageView foldNavigationbarBackgroudBlurImage;
    public final Guideline guideLineBg;
    public final Guideline guideLineContentBottom;
    public final CafePagerIndicatorComposeView indicator;
    public final Guideline linkIconsGuideline;
    public final LinearLayoutCompat links;
    public final TextView memberCount;
    public final TextView monthText;
    public final LinearLayout rankingLink;
    public final TextView rankingText;
    public final LinearLayout scheduleLink;
    public final View singleItemIndicatorMargin;
    public final TextView unfoldCafeName;
    public final FrameLayout unfoldNavigationBar;
    public final ImageView unfoldWidgetBackground;
    public final Group unfoldWrapper;
    public final FrameLayout viewFanCafeHomeSubImageMaskLayer;

    public h3(ConstraintLayout constraintLayout0, LinearLayoutCompat linearLayoutCompat0, LinearLayoutCompat linearLayoutCompat1, LinearLayoutCompat linearLayoutCompat2, FrameLayout frameLayout0, ViewPager2 viewPager20, LinearLayoutCompat linearLayoutCompat3, CheerupWidgetView cheerupWidgetView0, TextView textView0, FrameLayout frameLayout1, ImageView imageView0, Guideline guideline0, Guideline guideline1, CafePagerIndicatorComposeView cafePagerIndicatorComposeView0, Guideline guideline2, LinearLayoutCompat linearLayoutCompat4, TextView textView1, TextView textView2, LinearLayout linearLayout0, TextView textView3, LinearLayout linearLayout1, View view0, TextView textView4, FrameLayout frameLayout2, ImageView imageView1, Group group0, FrameLayout frameLayout3) {
        super();
        this.b = constraintLayout0;
        this.badgeOfficialFanCafe = linearLayoutCompat0;
        this.badgeOfficialManaged = linearLayoutCompat1;
        this.badgeStarJoin = linearLayoutCompat2;
        this.banner = frameLayout0;
        this.bannerPager = viewPager20;
        this.cafeInfoLayer = linearLayoutCompat3;
        this.cheerupWidgetView = cheerupWidgetView0;
        this.dateText = textView0;
        this.foldNavigationBar = frameLayout1;
        this.foldNavigationbarBackgroudBlurImage = imageView0;
        this.guideLineBg = guideline0;
        this.guideLineContentBottom = guideline1;
        this.indicator = cafePagerIndicatorComposeView0;
        this.linkIconsGuideline = guideline2;
        this.links = linearLayoutCompat4;
        this.memberCount = textView1;
        this.monthText = textView2;
        this.rankingLink = linearLayout0;
        this.rankingText = textView3;
        this.scheduleLink = linearLayout1;
        this.singleItemIndicatorMargin = view0;
        this.unfoldCafeName = textView4;
        this.unfoldNavigationBar = frameLayout2;
        this.unfoldWidgetBackground = imageView1;
        this.unfoldWrapper = group0;
        this.viewFanCafeHomeSubImageMaskLayer = frameLayout3;
    }

    public static h3 bind(View view0) {
        int v = T0.badge_official_fan_cafe;
        View view1 = b.findChildViewById(view0, v);
        if(((LinearLayoutCompat)view1) != null) {
            v = T0.badge_official_managed;
            View view2 = b.findChildViewById(view0, v);
            if(((LinearLayoutCompat)view2) != null) {
                v = T0.badge_star_join;
                View view3 = b.findChildViewById(view0, v);
                if(((LinearLayoutCompat)view3) != null) {
                    v = T0.banner;
                    View view4 = b.findChildViewById(view0, v);
                    if(((FrameLayout)view4) != null) {
                        v = T0.banner_pager;
                        View view5 = b.findChildViewById(view0, v);
                        if(((ViewPager2)view5) != null) {
                            v = T0.cafe_info_layer;
                            View view6 = b.findChildViewById(view0, v);
                            if(((LinearLayoutCompat)view6) != null) {
                                v = T0.cheerup_widget_view;
                                View view7 = b.findChildViewById(view0, v);
                                if(((CheerupWidgetView)view7) != null) {
                                    v = T0.date_text;
                                    View view8 = b.findChildViewById(view0, v);
                                    if(((TextView)view8) != null) {
                                        v = T0.fold_navigation_bar;
                                        View view9 = b.findChildViewById(view0, v);
                                        if(((FrameLayout)view9) != null) {
                                            v = T0.fold_navigationbar_backgroud_blur_image;
                                            View view10 = b.findChildViewById(view0, v);
                                            if(((ImageView)view10) != null) {
                                                v = T0.guide_line_bg;
                                                View view11 = b.findChildViewById(view0, v);
                                                if(((Guideline)view11) != null) {
                                                    v = T0.guide_line_content_bottom;
                                                    View view12 = b.findChildViewById(view0, v);
                                                    if(((Guideline)view12) != null) {
                                                        v = T0.indicator;
                                                        View view13 = b.findChildViewById(view0, v);
                                                        if(((CafePagerIndicatorComposeView)view13) != null) {
                                                            v = T0.link_icons_guideline;
                                                            View view14 = b.findChildViewById(view0, v);
                                                            if(((Guideline)view14) != null) {
                                                                v = T0.links;
                                                                View view15 = b.findChildViewById(view0, v);
                                                                if(((LinearLayoutCompat)view15) != null) {
                                                                    v = T0.member_count;
                                                                    View view16 = b.findChildViewById(view0, v);
                                                                    if(((TextView)view16) != null) {
                                                                        v = T0.month_text;
                                                                        View view17 = b.findChildViewById(view0, v);
                                                                        if(((TextView)view17) != null) {
                                                                            v = T0.ranking_link;
                                                                            View view18 = b.findChildViewById(view0, v);
                                                                            if(((LinearLayout)view18) != null) {
                                                                                v = T0.ranking_text;
                                                                                View view19 = b.findChildViewById(view0, v);
                                                                                if(((TextView)view19) != null) {
                                                                                    v = T0.schedule_link;
                                                                                    View view20 = b.findChildViewById(view0, v);
                                                                                    if(((LinearLayout)view20) != null) {
                                                                                        v = T0.single_item_indicator_margin;
                                                                                        View view21 = b.findChildViewById(view0, v);
                                                                                        if(view21 != null) {
                                                                                            v = T0.unfold_cafe_name;
                                                                                            View view22 = b.findChildViewById(view0, v);
                                                                                            if(((TextView)view22) != null) {
                                                                                                v = T0.unfold_navigation_bar;
                                                                                                View view23 = b.findChildViewById(view0, v);
                                                                                                if(((FrameLayout)view23) != null) {
                                                                                                    v = T0.unfold_widget_background;
                                                                                                    View view24 = b.findChildViewById(view0, v);
                                                                                                    if(((ImageView)view24) != null) {
                                                                                                        v = T0.unfold_wrapper;
                                                                                                        View view25 = b.findChildViewById(view0, v);
                                                                                                        if(((Group)view25) != null) {
                                                                                                            v = T0.view_fan_cafe_home_sub_image_mask_layer;
                                                                                                            View view26 = b.findChildViewById(view0, v);
                                                                                                            if(((FrameLayout)view26) != null) {
                                                                                                                return new h3(((ConstraintLayout)view0), ((LinearLayoutCompat)view1), ((LinearLayoutCompat)view2), ((LinearLayoutCompat)view3), ((FrameLayout)view4), ((ViewPager2)view5), ((LinearLayoutCompat)view6), ((CheerupWidgetView)view7), ((TextView)view8), ((FrameLayout)view9), ((ImageView)view10), ((Guideline)view11), ((Guideline)view12), ((CafePagerIndicatorComposeView)view13), ((Guideline)view14), ((LinearLayoutCompat)view15), ((TextView)view16), ((TextView)view17), ((LinearLayout)view18), ((TextView)view19), ((LinearLayout)view20), view21, ((TextView)view22), ((FrameLayout)view23), ((ImageView)view24), ((Group)view25), ((FrameLayout)view26));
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

    public static h3 inflate(LayoutInflater layoutInflater0) {
        return h3.inflate(layoutInflater0, null, false);
    }

    public static h3 inflate(LayoutInflater layoutInflater0, ViewGroup viewGroup0, boolean z) {
        View view0 = layoutInflater0.inflate(V0.view_fan_cafe_home_sub, viewGroup0, false);
        if(z) {
            viewGroup0.addView(view0);
        }
        return h3.bind(view0);
    }
}

