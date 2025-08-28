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
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewpager2.widget.ViewPager2;
import com.google.android.material.tabs.TabLayout;
import net.daum.android.cafe.T0;
import net.daum.android.cafe.V0;
import net.daum.android.cafe.v5.presentation.screen.view.CafeMotionLayout;
import net.daum.android.cafe.widget.SquircleImageView;
import net.daum.android.cafe.widget.cafelayout.navigationbar.CafeSimpleTopNavigationBar;

public final class y0 implements a {
    public final ConstraintLayout b;
    public final ConstraintLayout ctlHeaderView;
    public final ConstraintLayout ctlProfileInfoText;
    public final FrameLayout flBtnEdit;
    public final FrameLayout flBtnMyCertifiedInfo;
    public final FrameLayout flBtnRealNameCheck;
    public final FrameLayout flProfileIcon;
    public final FrameLayout flWrapperBtnCertification;
    public final ImageView ivBadgeCertified;
    public final ImageView ivCertifyRealNameIcon;
    public final ImageView ivMyCertificationIcon;
    public final LinearLayout llContent;
    public final CafeMotionLayout mlRoot;
    public final CafeSimpleTopNavigationBar navigationBar;
    public final SquircleImageView sivProfileIcon;
    public final TabLayout tabLayout;
    public final TextView tvCertifyRealName;
    public final TextView tvEditProfile;
    public final TextView tvMyCertification;
    public final TextView tvProfileDescription;
    public final TextView tvProfileName;
    public final ViewPager2 vpProfileContent;

    public y0(ConstraintLayout constraintLayout0, ConstraintLayout constraintLayout1, ConstraintLayout constraintLayout2, FrameLayout frameLayout0, FrameLayout frameLayout1, FrameLayout frameLayout2, FrameLayout frameLayout3, FrameLayout frameLayout4, ImageView imageView0, ImageView imageView1, ImageView imageView2, LinearLayout linearLayout0, CafeMotionLayout cafeMotionLayout0, CafeSimpleTopNavigationBar cafeSimpleTopNavigationBar0, SquircleImageView squircleImageView0, TabLayout tabLayout0, TextView textView0, TextView textView1, TextView textView2, TextView textView3, TextView textView4, ViewPager2 viewPager20) {
        super();
        this.b = constraintLayout0;
        this.ctlHeaderView = constraintLayout1;
        this.ctlProfileInfoText = constraintLayout2;
        this.flBtnEdit = frameLayout0;
        this.flBtnMyCertifiedInfo = frameLayout1;
        this.flBtnRealNameCheck = frameLayout2;
        this.flProfileIcon = frameLayout3;
        this.flWrapperBtnCertification = frameLayout4;
        this.ivBadgeCertified = imageView0;
        this.ivCertifyRealNameIcon = imageView1;
        this.ivMyCertificationIcon = imageView2;
        this.llContent = linearLayout0;
        this.mlRoot = cafeMotionLayout0;
        this.navigationBar = cafeSimpleTopNavigationBar0;
        this.sivProfileIcon = squircleImageView0;
        this.tabLayout = tabLayout0;
        this.tvCertifyRealName = textView0;
        this.tvEditProfile = textView1;
        this.tvMyCertification = textView2;
        this.tvProfileDescription = textView3;
        this.tvProfileName = textView4;
        this.vpProfileContent = viewPager20;
    }

    public static y0 bind(View view0) {
        int v = T0.ctl_header_view;
        View view1 = b.findChildViewById(view0, v);
        if(((ConstraintLayout)view1) != null) {
            v = T0.ctl_profile_info_text;
            View view2 = b.findChildViewById(view0, v);
            if(((ConstraintLayout)view2) != null) {
                v = T0.fl_btn_edit;
                View view3 = b.findChildViewById(view0, v);
                if(((FrameLayout)view3) != null) {
                    v = T0.fl_btn_my_certified_info;
                    View view4 = b.findChildViewById(view0, v);
                    if(((FrameLayout)view4) != null) {
                        v = T0.fl_btn_real_name_check;
                        View view5 = b.findChildViewById(view0, v);
                        if(((FrameLayout)view5) != null) {
                            v = T0.fl_profile_icon;
                            View view6 = b.findChildViewById(view0, v);
                            if(((FrameLayout)view6) != null) {
                                v = T0.fl_wrapper_btn_certification;
                                View view7 = b.findChildViewById(view0, v);
                                if(((FrameLayout)view7) != null) {
                                    v = T0.iv_badge_certified;
                                    View view8 = b.findChildViewById(view0, v);
                                    if(((ImageView)view8) != null) {
                                        v = T0.iv_certify_real_name_icon;
                                        View view9 = b.findChildViewById(view0, v);
                                        if(((ImageView)view9) != null) {
                                            v = T0.iv_my_certification_icon;
                                            View view10 = b.findChildViewById(view0, v);
                                            if(((ImageView)view10) != null) {
                                                v = T0.ll_content;
                                                View view11 = b.findChildViewById(view0, v);
                                                if(((LinearLayout)view11) != null) {
                                                    v = T0.ml_root;
                                                    View view12 = b.findChildViewById(view0, v);
                                                    if(((CafeMotionLayout)view12) != null) {
                                                        v = T0.navigation_bar;
                                                        View view13 = b.findChildViewById(view0, v);
                                                        if(((CafeSimpleTopNavigationBar)view13) != null) {
                                                            v = T0.siv_profile_icon;
                                                            View view14 = b.findChildViewById(view0, v);
                                                            if(((SquircleImageView)view14) != null) {
                                                                v = T0.tab_layout;
                                                                View view15 = b.findChildViewById(view0, v);
                                                                if(((TabLayout)view15) != null) {
                                                                    v = T0.tv_certify_real_name;
                                                                    View view16 = b.findChildViewById(view0, v);
                                                                    if(((TextView)view16) != null) {
                                                                        v = T0.tv_edit_profile;
                                                                        View view17 = b.findChildViewById(view0, v);
                                                                        if(((TextView)view17) != null) {
                                                                            v = T0.tv_my_certification;
                                                                            View view18 = b.findChildViewById(view0, v);
                                                                            if(((TextView)view18) != null) {
                                                                                v = T0.tv_profile_description;
                                                                                View view19 = b.findChildViewById(view0, v);
                                                                                if(((TextView)view19) != null) {
                                                                                    v = T0.tv_profile_name;
                                                                                    View view20 = b.findChildViewById(view0, v);
                                                                                    if(((TextView)view20) != null) {
                                                                                        v = T0.vp_profile_content;
                                                                                        View view21 = b.findChildViewById(view0, v);
                                                                                        if(((ViewPager2)view21) != null) {
                                                                                            return new y0(((ConstraintLayout)view0), ((ConstraintLayout)view1), ((ConstraintLayout)view2), ((FrameLayout)view3), ((FrameLayout)view4), ((FrameLayout)view5), ((FrameLayout)view6), ((FrameLayout)view7), ((ImageView)view8), ((ImageView)view9), ((ImageView)view10), ((LinearLayout)view11), ((CafeMotionLayout)view12), ((CafeSimpleTopNavigationBar)view13), ((SquircleImageView)view14), ((TabLayout)view15), ((TextView)view16), ((TextView)view17), ((TextView)view18), ((TextView)view19), ((TextView)view20), ((ViewPager2)view21));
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

    public static y0 inflate(LayoutInflater layoutInflater0) {
        return y0.inflate(layoutInflater0, null, false);
    }

    public static y0 inflate(LayoutInflater layoutInflater0, ViewGroup viewGroup0, boolean z) {
        View view0 = layoutInflater0.inflate(V0.fragment_ocafe_profile_info, viewGroup0, false);
        if(z) {
            viewGroup0.addView(view0);
        }
        return y0.bind(view0);
    }
}

