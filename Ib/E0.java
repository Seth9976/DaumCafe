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
import net.daum.android.cafe.widget.setting.general.GeneralSettingCheckBoxItemView;
import net.daum.android.cafe.widget.setting.general.GeneralSettingValueItemView;

public final class e0 implements a {
    public final CafeLayout b;
    public final CafeLayout cafeLayout;
    public final LinearLayout cafeLayoutContent;
    public final GeneralSettingCheckBoxItemView cbDummyData;
    public final GeneralSettingCheckBoxItemView cbUseHistory;
    public final LinearLayout llDebugOnlyOptions;
    public final ScrollView scrollView;
    public final GeneralSettingValueItemView viewSettingCafeApiUrl;
    public final GeneralSettingValueItemView viewSettingCustomFont;
    public final GeneralSettingValueItemView viewSettingDevMode;
    public final GeneralSettingCheckBoxItemView viewSettingLayoutUseHomeAnimation;
    public final GeneralSettingValueItemView viewSettingManageUserData;
    public final GeneralSettingValueItemView viewSettingTableApiUrl;
    public final GeneralSettingValueItemView viewUseHistoryMore;

    public e0(CafeLayout cafeLayout0, CafeLayout cafeLayout1, LinearLayout linearLayout0, GeneralSettingCheckBoxItemView generalSettingCheckBoxItemView0, GeneralSettingCheckBoxItemView generalSettingCheckBoxItemView1, LinearLayout linearLayout1, ScrollView scrollView0, GeneralSettingValueItemView generalSettingValueItemView0, GeneralSettingValueItemView generalSettingValueItemView1, GeneralSettingValueItemView generalSettingValueItemView2, GeneralSettingCheckBoxItemView generalSettingCheckBoxItemView2, GeneralSettingValueItemView generalSettingValueItemView3, GeneralSettingValueItemView generalSettingValueItemView4, GeneralSettingValueItemView generalSettingValueItemView5) {
        super();
        this.b = cafeLayout0;
        this.cafeLayout = cafeLayout1;
        this.cafeLayoutContent = linearLayout0;
        this.cbDummyData = generalSettingCheckBoxItemView0;
        this.cbUseHistory = generalSettingCheckBoxItemView1;
        this.llDebugOnlyOptions = linearLayout1;
        this.scrollView = scrollView0;
        this.viewSettingCafeApiUrl = generalSettingValueItemView0;
        this.viewSettingCustomFont = generalSettingValueItemView1;
        this.viewSettingDevMode = generalSettingValueItemView2;
        this.viewSettingLayoutUseHomeAnimation = generalSettingCheckBoxItemView2;
        this.viewSettingManageUserData = generalSettingValueItemView3;
        this.viewSettingTableApiUrl = generalSettingValueItemView4;
        this.viewUseHistoryMore = generalSettingValueItemView5;
    }

    public static e0 bind(View view0) {
        int v = T0.cafe_layout_content;
        View view1 = b.findChildViewById(view0, v);
        if(((LinearLayout)view1) != null) {
            v = T0.cb_dummy_data;
            View view2 = b.findChildViewById(view0, v);
            if(((GeneralSettingCheckBoxItemView)view2) != null) {
                v = T0.cb_use_history;
                View view3 = b.findChildViewById(view0, v);
                if(((GeneralSettingCheckBoxItemView)view3) != null) {
                    v = T0.ll_debug_only_options;
                    View view4 = b.findChildViewById(view0, v);
                    if(((LinearLayout)view4) != null) {
                        v = T0.scroll_view;
                        View view5 = b.findChildViewById(view0, v);
                        if(((ScrollView)view5) != null) {
                            v = T0.view_setting_cafe_api_url;
                            View view6 = b.findChildViewById(view0, v);
                            if(((GeneralSettingValueItemView)view6) != null) {
                                v = T0.view_setting_custom_font;
                                View view7 = b.findChildViewById(view0, v);
                                if(((GeneralSettingValueItemView)view7) != null) {
                                    v = T0.view_setting_dev_mode;
                                    View view8 = b.findChildViewById(view0, v);
                                    if(((GeneralSettingValueItemView)view8) != null) {
                                        v = T0.view_setting_layout_use_home_animation;
                                        View view9 = b.findChildViewById(view0, v);
                                        if(((GeneralSettingCheckBoxItemView)view9) != null) {
                                            v = T0.view_setting_manage_user_data;
                                            View view10 = b.findChildViewById(view0, v);
                                            if(((GeneralSettingValueItemView)view10) != null) {
                                                v = T0.view_setting_table_api_url;
                                                View view11 = b.findChildViewById(view0, v);
                                                if(((GeneralSettingValueItemView)view11) != null) {
                                                    v = T0.view_use_history_more;
                                                    View view12 = b.findChildViewById(view0, v);
                                                    if(((GeneralSettingValueItemView)view12) != null) {
                                                        return new e0(((CafeLayout)view0), ((CafeLayout)view0), ((LinearLayout)view1), ((GeneralSettingCheckBoxItemView)view2), ((GeneralSettingCheckBoxItemView)view3), ((LinearLayout)view4), ((ScrollView)view5), ((GeneralSettingValueItemView)view6), ((GeneralSettingValueItemView)view7), ((GeneralSettingValueItemView)view8), ((GeneralSettingCheckBoxItemView)view9), ((GeneralSettingValueItemView)view10), ((GeneralSettingValueItemView)view11), ((GeneralSettingValueItemView)view12));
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

    public CafeLayout getRoot() {
        return this.b;
    }

    public static e0 inflate(LayoutInflater layoutInflater0) {
        return e0.inflate(layoutInflater0, null, false);
    }

    public static e0 inflate(LayoutInflater layoutInflater0, ViewGroup viewGroup0, boolean z) {
        View view0 = layoutInflater0.inflate(V0.fragment_lab_setting, viewGroup0, false);
        if(z) {
            viewGroup0.addView(view0);
        }
        return e0.bind(view0);
    }
}

