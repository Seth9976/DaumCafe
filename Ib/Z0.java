package Ib;

import K1.a;
import K1.b;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import androidx.core.widget.NestedScrollView;
import androidx.recyclerview.widget.RecyclerView;
import net.daum.android.cafe.T0;
import net.daum.android.cafe.V0;
import net.daum.android.cafe.v5.presentation.screen.ocafe.profile.list.view.OcafeProfileListLayout;
import net.daum.android.cafe.widget.cafelayout.navigationbar.CafeSimpleTopNavigationBar;

public final class z0 implements a {
    public final ConstraintLayout b;
    public final ConstraintLayout clProfileList;
    public final ConstraintLayout clRoot;
    public final Group groupCertifiedProfile;
    public final CafeSimpleTopNavigationBar navigationBar;
    public final NestedScrollView nsvProfileList;
    public final OcafeProfileListLayout pllPublicProfile;
    public final RecyclerView rcvCertifiedProfile;
    public final TextView tvCertifiedProfileSubtitle;
    public final TextView tvCertifiedProfileTitle;
    public final TextView tvProfileCount;
    public final TextView tvPublicProfileSubtitle;
    public final TextView tvPublicProfileTitle;

    public z0(ConstraintLayout constraintLayout0, ConstraintLayout constraintLayout1, ConstraintLayout constraintLayout2, Group group0, CafeSimpleTopNavigationBar cafeSimpleTopNavigationBar0, NestedScrollView nestedScrollView0, OcafeProfileListLayout ocafeProfileListLayout0, RecyclerView recyclerView0, TextView textView0, TextView textView1, TextView textView2, TextView textView3, TextView textView4) {
        super();
        this.b = constraintLayout0;
        this.clProfileList = constraintLayout1;
        this.clRoot = constraintLayout2;
        this.groupCertifiedProfile = group0;
        this.navigationBar = cafeSimpleTopNavigationBar0;
        this.nsvProfileList = nestedScrollView0;
        this.pllPublicProfile = ocafeProfileListLayout0;
        this.rcvCertifiedProfile = recyclerView0;
        this.tvCertifiedProfileSubtitle = textView0;
        this.tvCertifiedProfileTitle = textView1;
        this.tvProfileCount = textView2;
        this.tvPublicProfileSubtitle = textView3;
        this.tvPublicProfileTitle = textView4;
    }

    public static z0 bind(View view0) {
        int v = T0.cl_profile_list;
        View view1 = b.findChildViewById(view0, v);
        if(((ConstraintLayout)view1) != null) {
            v = T0.group_certified_profile;
            View view2 = b.findChildViewById(view0, v);
            if(((Group)view2) != null) {
                v = T0.navigation_bar;
                View view3 = b.findChildViewById(view0, v);
                if(((CafeSimpleTopNavigationBar)view3) != null) {
                    v = T0.nsv_profile_list;
                    View view4 = b.findChildViewById(view0, v);
                    if(((NestedScrollView)view4) != null) {
                        v = T0.pll_public_profile;
                        View view5 = b.findChildViewById(view0, v);
                        if(((OcafeProfileListLayout)view5) != null) {
                            v = T0.rcv_certified_profile;
                            View view6 = b.findChildViewById(view0, v);
                            if(((RecyclerView)view6) != null) {
                                v = T0.tv_certified_profile_subtitle;
                                View view7 = b.findChildViewById(view0, v);
                                if(((TextView)view7) != null) {
                                    v = T0.tv_certified_profile_title;
                                    View view8 = b.findChildViewById(view0, v);
                                    if(((TextView)view8) != null) {
                                        v = T0.tv_profile_count;
                                        View view9 = b.findChildViewById(view0, v);
                                        if(((TextView)view9) != null) {
                                            v = T0.tv_public_profile_subtitle;
                                            View view10 = b.findChildViewById(view0, v);
                                            if(((TextView)view10) != null) {
                                                v = T0.tv_public_profile_title;
                                                View view11 = b.findChildViewById(view0, v);
                                                if(((TextView)view11) != null) {
                                                    return new z0(((ConstraintLayout)view0), ((ConstraintLayout)view1), ((ConstraintLayout)view0), ((Group)view2), ((CafeSimpleTopNavigationBar)view3), ((NestedScrollView)view4), ((OcafeProfileListLayout)view5), ((RecyclerView)view6), ((TextView)view7), ((TextView)view8), ((TextView)view9), ((TextView)view10), ((TextView)view11));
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

    public static z0 inflate(LayoutInflater layoutInflater0) {
        return z0.inflate(layoutInflater0, null, false);
    }

    public static z0 inflate(LayoutInflater layoutInflater0, ViewGroup viewGroup0, boolean z) {
        View view0 = layoutInflater0.inflate(V0.fragment_ocafe_profile_list, viewGroup0, false);
        if(z) {
            viewGroup0.addView(view0);
        }
        return z0.bind(view0);
    }
}

