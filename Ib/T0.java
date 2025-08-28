package Ib;

import K1.a;
import K1.b;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.widget.NestedScrollView;
import androidx.recyclerview.widget.RecyclerView;
import net.daum.android.cafe.T0;
import net.daum.android.cafe.V0;
import net.daum.android.cafe.v5.presentation.screen.ocafe.profile.select.view.OcafeProfileSelectDisabledLayout;
import net.daum.android.cafe.widget.cafelayout.navigationbar.CafeSimpleTopNavigationBar;

public final class t0 implements a {
    public final ConstraintLayout b;
    public final ConstraintLayout clProfileSelect;
    public final ConstraintLayout clRoot;
    public final CafeSimpleTopNavigationBar navigationBar;
    public final NestedScrollView nsvProfileSelect;
    public final RecyclerView rvCertifiedProfile;
    public final TextView tvCertifiedProfileCount;
    public final TextView tvCertifiedProfileDescription;
    public final TextView tvCertifiedProfileSubtitle;
    public final TextView tvCertifiedProfileTitle;
    public final TextView tvDescription;
    public final TextView tvPublicProfileSubtitle;
    public final TextView tvPublicProfileTitle;
    public final OcafeProfileSelectDisabledLayout vPublicProfile;

    public t0(ConstraintLayout constraintLayout0, ConstraintLayout constraintLayout1, ConstraintLayout constraintLayout2, CafeSimpleTopNavigationBar cafeSimpleTopNavigationBar0, NestedScrollView nestedScrollView0, RecyclerView recyclerView0, TextView textView0, TextView textView1, TextView textView2, TextView textView3, TextView textView4, TextView textView5, TextView textView6, OcafeProfileSelectDisabledLayout ocafeProfileSelectDisabledLayout0) {
        super();
        this.b = constraintLayout0;
        this.clProfileSelect = constraintLayout1;
        this.clRoot = constraintLayout2;
        this.navigationBar = cafeSimpleTopNavigationBar0;
        this.nsvProfileSelect = nestedScrollView0;
        this.rvCertifiedProfile = recyclerView0;
        this.tvCertifiedProfileCount = textView0;
        this.tvCertifiedProfileDescription = textView1;
        this.tvCertifiedProfileSubtitle = textView2;
        this.tvCertifiedProfileTitle = textView3;
        this.tvDescription = textView4;
        this.tvPublicProfileSubtitle = textView5;
        this.tvPublicProfileTitle = textView6;
        this.vPublicProfile = ocafeProfileSelectDisabledLayout0;
    }

    public static t0 bind(View view0) {
        int v = T0.cl_profile_select;
        View view1 = b.findChildViewById(view0, v);
        if(((ConstraintLayout)view1) != null) {
            v = T0.navigation_bar;
            View view2 = b.findChildViewById(view0, v);
            if(((CafeSimpleTopNavigationBar)view2) != null) {
                v = T0.nsv_profile_select;
                View view3 = b.findChildViewById(view0, v);
                if(((NestedScrollView)view3) != null) {
                    v = T0.rv_certified_profile;
                    View view4 = b.findChildViewById(view0, v);
                    if(((RecyclerView)view4) != null) {
                        v = T0.tv_certified_profile_count;
                        View view5 = b.findChildViewById(view0, v);
                        if(((TextView)view5) != null) {
                            v = T0.tv_certified_profile_description;
                            View view6 = b.findChildViewById(view0, v);
                            if(((TextView)view6) != null) {
                                v = T0.tv_certified_profile_subtitle;
                                View view7 = b.findChildViewById(view0, v);
                                if(((TextView)view7) != null) {
                                    v = T0.tv_certified_profile_title;
                                    View view8 = b.findChildViewById(view0, v);
                                    if(((TextView)view8) != null) {
                                        v = T0.tv_description;
                                        View view9 = b.findChildViewById(view0, v);
                                        if(((TextView)view9) != null) {
                                            v = T0.tv_public_profile_subtitle;
                                            View view10 = b.findChildViewById(view0, v);
                                            if(((TextView)view10) != null) {
                                                v = T0.tv_public_profile_title;
                                                View view11 = b.findChildViewById(view0, v);
                                                if(((TextView)view11) != null) {
                                                    v = T0.v_public_profile;
                                                    View view12 = b.findChildViewById(view0, v);
                                                    if(((OcafeProfileSelectDisabledLayout)view12) != null) {
                                                        return new t0(((ConstraintLayout)view0), ((ConstraintLayout)view1), ((ConstraintLayout)view0), ((CafeSimpleTopNavigationBar)view2), ((NestedScrollView)view3), ((RecyclerView)view4), ((TextView)view5), ((TextView)view6), ((TextView)view7), ((TextView)view8), ((TextView)view9), ((TextView)view10), ((TextView)view11), ((OcafeProfileSelectDisabledLayout)view12));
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

    public static t0 inflate(LayoutInflater layoutInflater0) {
        return t0.inflate(layoutInflater0, null, false);
    }

    public static t0 inflate(LayoutInflater layoutInflater0, ViewGroup viewGroup0, boolean z) {
        View view0 = layoutInflater0.inflate(V0.fragment_ocafe_certified_profile_select, viewGroup0, false);
        if(z) {
            viewGroup0.addView(view0);
        }
        return t0.bind(view0);
    }
}

