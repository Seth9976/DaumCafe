package Ib;

import K1.a;
import K1.b;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import net.daum.android.cafe.T0;
import net.daum.android.cafe.V0;
import net.daum.android.cafe.v5.presentation.screen.view.CafeSwitchComposeView;
import net.daum.android.cafe.v5.presentation.screen.view.OcafeInputTextLayout;
import net.daum.android.cafe.widget.SquircleImageView;
import net.daum.android.cafe.widget.cafelayout.navigationbar.CafeSimpleTopNavigationBar;

public final class x0 implements a {
    public final ConstraintLayout b;
    public final CafeSwitchComposeView cbCafeTermsAgree;
    public final ConstraintLayout clOcafeProfileCreate;
    public final ConstraintLayout clRoot;
    public final ConstraintLayout ctlCafeTerms;
    public final FrameLayout flChangeProfile;
    public final OcafeInputTextLayout inputDescription;
    public final OcafeInputTextLayout inputNickName;
    public final CafeSimpleTopNavigationBar navigationBar;
    public final SquircleImageView sivImage;
    public final ScrollView svOcafeProfileCreate;
    public final TextView tvBtnSeeCafeTerms;
    public final TextView tvInfoCafeTerms;
    public final TextView tvTitleCafeTerms;

    public x0(ConstraintLayout constraintLayout0, CafeSwitchComposeView cafeSwitchComposeView0, ConstraintLayout constraintLayout1, ConstraintLayout constraintLayout2, ConstraintLayout constraintLayout3, FrameLayout frameLayout0, OcafeInputTextLayout ocafeInputTextLayout0, OcafeInputTextLayout ocafeInputTextLayout1, CafeSimpleTopNavigationBar cafeSimpleTopNavigationBar0, SquircleImageView squircleImageView0, ScrollView scrollView0, TextView textView0, TextView textView1, TextView textView2) {
        super();
        this.b = constraintLayout0;
        this.cbCafeTermsAgree = cafeSwitchComposeView0;
        this.clOcafeProfileCreate = constraintLayout1;
        this.clRoot = constraintLayout2;
        this.ctlCafeTerms = constraintLayout3;
        this.flChangeProfile = frameLayout0;
        this.inputDescription = ocafeInputTextLayout0;
        this.inputNickName = ocafeInputTextLayout1;
        this.navigationBar = cafeSimpleTopNavigationBar0;
        this.sivImage = squircleImageView0;
        this.svOcafeProfileCreate = scrollView0;
        this.tvBtnSeeCafeTerms = textView0;
        this.tvInfoCafeTerms = textView1;
        this.tvTitleCafeTerms = textView2;
    }

    public static x0 bind(View view0) {
        int v = T0.cb_cafe_terms_agree;
        View view1 = b.findChildViewById(view0, v);
        if(((CafeSwitchComposeView)view1) != null) {
            v = T0.cl_ocafe_profile_create;
            View view2 = b.findChildViewById(view0, v);
            if(((ConstraintLayout)view2) != null) {
                v = T0.ctl_cafe_terms;
                View view3 = b.findChildViewById(view0, v);
                if(((ConstraintLayout)view3) != null) {
                    v = T0.fl_change_profile;
                    View view4 = b.findChildViewById(view0, v);
                    if(((FrameLayout)view4) != null) {
                        v = T0.input_description;
                        View view5 = b.findChildViewById(view0, v);
                        if(((OcafeInputTextLayout)view5) != null) {
                            v = T0.input_nick_name;
                            View view6 = b.findChildViewById(view0, v);
                            if(((OcafeInputTextLayout)view6) != null) {
                                v = T0.navigation_bar;
                                View view7 = b.findChildViewById(view0, v);
                                if(((CafeSimpleTopNavigationBar)view7) != null) {
                                    v = T0.siv_image;
                                    View view8 = b.findChildViewById(view0, v);
                                    if(((SquircleImageView)view8) != null) {
                                        v = T0.sv_ocafe_profile_create;
                                        View view9 = b.findChildViewById(view0, v);
                                        if(((ScrollView)view9) != null) {
                                            v = T0.tv_btn_see_cafe_terms;
                                            View view10 = b.findChildViewById(view0, v);
                                            if(((TextView)view10) != null) {
                                                v = T0.tv_info_cafe_terms;
                                                View view11 = b.findChildViewById(view0, v);
                                                if(((TextView)view11) != null) {
                                                    v = T0.tv_title_cafe_terms;
                                                    View view12 = b.findChildViewById(view0, v);
                                                    if(((TextView)view12) != null) {
                                                        return new x0(((ConstraintLayout)view0), ((CafeSwitchComposeView)view1), ((ConstraintLayout)view2), ((ConstraintLayout)view0), ((ConstraintLayout)view3), ((FrameLayout)view4), ((OcafeInputTextLayout)view5), ((OcafeInputTextLayout)view6), ((CafeSimpleTopNavigationBar)view7), ((SquircleImageView)view8), ((ScrollView)view9), ((TextView)view10), ((TextView)view11), ((TextView)view12));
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

    public static x0 inflate(LayoutInflater layoutInflater0) {
        return x0.inflate(layoutInflater0, null, false);
    }

    public static x0 inflate(LayoutInflater layoutInflater0, ViewGroup viewGroup0, boolean z) {
        View view0 = layoutInflater0.inflate(V0.fragment_ocafe_profile_create, viewGroup0, false);
        if(z) {
            viewGroup0.addView(view0);
        }
        return x0.bind(view0);
    }
}

