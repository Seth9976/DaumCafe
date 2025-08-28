package Ib;

import K1.a;
import K1.b;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import net.daum.android.cafe.T0;
import net.daum.android.cafe.V0;
import net.daum.android.cafe.widget.cafelayout.CafeLayout;
import net.daum.android.cafe.widget.setting.general.GeneralSettingValueItemView;

public final class f1 implements a {
    public final CafeLayout b;
    public final CafeLayout cafeLayout;
    public final GeneralSettingValueItemView fragmentServiceInfoAd;
    public final GeneralSettingValueItemView fragmentServiceInfoAgreement;
    public final GeneralSettingValueItemView fragmentServiceInfoCafeAgreement;
    public final GeneralSettingValueItemView fragmentServiceInfoClaimCommerce;
    public final GeneralSettingValueItemView fragmentServiceInfoCustomerCenter;
    public final GeneralSettingValueItemView fragmentServiceInfoOpensource;
    public final GeneralSettingValueItemView fragmentServiceInfoPrivarcyAgreement;
    public final GeneralSettingValueItemView fragmentServiceInfoWithdraw;
    public final GeneralSettingValueItemView fragmentServiceInfoYouthPolicy;
    public final ScrollView fragmentSettingScrollView;
    public final LinearLayout llSettingItems;

    public f1(CafeLayout cafeLayout0, CafeLayout cafeLayout1, GeneralSettingValueItemView generalSettingValueItemView0, GeneralSettingValueItemView generalSettingValueItemView1, GeneralSettingValueItemView generalSettingValueItemView2, GeneralSettingValueItemView generalSettingValueItemView3, GeneralSettingValueItemView generalSettingValueItemView4, GeneralSettingValueItemView generalSettingValueItemView5, GeneralSettingValueItemView generalSettingValueItemView6, GeneralSettingValueItemView generalSettingValueItemView7, GeneralSettingValueItemView generalSettingValueItemView8, ScrollView scrollView0, LinearLayout linearLayout0) {
        super();
        this.b = cafeLayout0;
        this.cafeLayout = cafeLayout1;
        this.fragmentServiceInfoAd = generalSettingValueItemView0;
        this.fragmentServiceInfoAgreement = generalSettingValueItemView1;
        this.fragmentServiceInfoCafeAgreement = generalSettingValueItemView2;
        this.fragmentServiceInfoClaimCommerce = generalSettingValueItemView3;
        this.fragmentServiceInfoCustomerCenter = generalSettingValueItemView4;
        this.fragmentServiceInfoOpensource = generalSettingValueItemView5;
        this.fragmentServiceInfoPrivarcyAgreement = generalSettingValueItemView6;
        this.fragmentServiceInfoWithdraw = generalSettingValueItemView7;
        this.fragmentServiceInfoYouthPolicy = generalSettingValueItemView8;
        this.fragmentSettingScrollView = scrollView0;
        this.llSettingItems = linearLayout0;
    }

    public static f1 bind(View view0) {
        int v = T0.fragment_service_info_ad;
        View view1 = b.findChildViewById(view0, v);
        if(((GeneralSettingValueItemView)view1) != null) {
            v = T0.fragment_service_info_agreement;
            View view2 = b.findChildViewById(view0, v);
            if(((GeneralSettingValueItemView)view2) != null) {
                v = T0.fragment_service_info_cafe_agreement;
                View view3 = b.findChildViewById(view0, v);
                if(((GeneralSettingValueItemView)view3) != null) {
                    v = T0.fragment_service_info_claim_commerce;
                    View view4 = b.findChildViewById(view0, v);
                    if(((GeneralSettingValueItemView)view4) != null) {
                        v = T0.fragment_service_info_customer_center;
                        View view5 = b.findChildViewById(view0, v);
                        if(((GeneralSettingValueItemView)view5) != null) {
                            v = T0.fragment_service_info_opensource;
                            View view6 = b.findChildViewById(view0, v);
                            if(((GeneralSettingValueItemView)view6) != null) {
                                v = T0.fragment_service_info_privarcy_agreement;
                                View view7 = b.findChildViewById(view0, v);
                                if(((GeneralSettingValueItemView)view7) != null) {
                                    v = T0.fragment_service_info_withdraw;
                                    View view8 = b.findChildViewById(view0, v);
                                    if(((GeneralSettingValueItemView)view8) != null) {
                                        v = T0.fragment_service_info_youth_policy;
                                        View view9 = b.findChildViewById(view0, v);
                                        if(((GeneralSettingValueItemView)view9) != null) {
                                            v = T0.fragment_setting_scroll_view;
                                            View view10 = b.findChildViewById(view0, v);
                                            if(((ScrollView)view10) != null) {
                                                v = T0.ll_setting_items;
                                                View view11 = b.findChildViewById(view0, v);
                                                if(((LinearLayout)view11) != null) {
                                                    return new f1(((CafeLayout)view0), ((CafeLayout)view0), ((GeneralSettingValueItemView)view1), ((GeneralSettingValueItemView)view2), ((GeneralSettingValueItemView)view3), ((GeneralSettingValueItemView)view4), ((GeneralSettingValueItemView)view5), ((GeneralSettingValueItemView)view6), ((GeneralSettingValueItemView)view7), ((GeneralSettingValueItemView)view8), ((GeneralSettingValueItemView)view9), ((ScrollView)view10), ((LinearLayout)view11));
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

    public CafeLayout getRoot() {
        return this.b;
    }

    public static f1 inflate(LayoutInflater layoutInflater0) {
        return f1.inflate(layoutInflater0, null, false);
    }

    public static f1 inflate(LayoutInflater layoutInflater0, ViewGroup viewGroup0, boolean z) {
        View view0 = layoutInflater0.inflate(V0.fragment_service_info, viewGroup0, false);
        if(z) {
            viewGroup0.addView(view0);
        }
        return f1.bind(view0);
    }
}

