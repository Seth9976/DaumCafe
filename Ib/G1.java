package Ib;

import K1.a;
import K1.b;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import net.daum.android.cafe.T0;
import net.daum.android.cafe.V0;
import net.daum.android.cafe.widget.cafelayout.CafeLayout;
import net.daum.android.cafe.widget.setting.general.GeneralSettingValueItemView;

public final class g1 implements a {
    public final CafeLayout b;
    public final CafeLayout cafeLayout;
    public final LinearLayout fragmentSettingLayoutHomeSetting;
    public final LinearLayout llSettingItems;
    public final ScrollView scrollView;
    public final GeneralSettingValueItemView viewSettingAppDetail;
    public final GeneralSettingValueItemView viewSettingAppInfo;
    public final GeneralSettingValueItemView viewSettingBoard;
    public final GeneralSettingValueItemView viewSettingChatBlock;
    public final GeneralSettingValueItemView viewSettingDeleteCache;
    public final GeneralSettingValueItemView viewSettingDisplayLanguage;
    public final GeneralSettingValueItemView viewSettingLab;
    public final GeneralSettingValueItemView viewSettingLoginInfo;
    public final TextView viewSettingLogout;
    public final GeneralSettingValueItemView viewSettingMyCafeDefaultTab;
    public final GeneralSettingValueItemView viewSettingMyFeedDefaultTab;
    public final GeneralSettingValueItemView viewSettingNightMode;
    public final GeneralSettingValueItemView viewSettingNoti;
    public final GeneralSettingValueItemView viewSettingNotiSelfTest;
    public final GeneralSettingValueItemView viewSettingPrivate;
    public final GeneralSettingValueItemView viewSettingRead;
    public final GeneralSettingValueItemView viewSettingStartPage;
    public final GeneralSettingValueItemView viewSettingWrite;

    public g1(CafeLayout cafeLayout0, CafeLayout cafeLayout1, LinearLayout linearLayout0, LinearLayout linearLayout1, ScrollView scrollView0, GeneralSettingValueItemView generalSettingValueItemView0, GeneralSettingValueItemView generalSettingValueItemView1, GeneralSettingValueItemView generalSettingValueItemView2, GeneralSettingValueItemView generalSettingValueItemView3, GeneralSettingValueItemView generalSettingValueItemView4, GeneralSettingValueItemView generalSettingValueItemView5, GeneralSettingValueItemView generalSettingValueItemView6, GeneralSettingValueItemView generalSettingValueItemView7, TextView textView0, GeneralSettingValueItemView generalSettingValueItemView8, GeneralSettingValueItemView generalSettingValueItemView9, GeneralSettingValueItemView generalSettingValueItemView10, GeneralSettingValueItemView generalSettingValueItemView11, GeneralSettingValueItemView generalSettingValueItemView12, GeneralSettingValueItemView generalSettingValueItemView13, GeneralSettingValueItemView generalSettingValueItemView14, GeneralSettingValueItemView generalSettingValueItemView15, GeneralSettingValueItemView generalSettingValueItemView16) {
        super();
        this.b = cafeLayout0;
        this.cafeLayout = cafeLayout1;
        this.fragmentSettingLayoutHomeSetting = linearLayout0;
        this.llSettingItems = linearLayout1;
        this.scrollView = scrollView0;
        this.viewSettingAppDetail = generalSettingValueItemView0;
        this.viewSettingAppInfo = generalSettingValueItemView1;
        this.viewSettingBoard = generalSettingValueItemView2;
        this.viewSettingChatBlock = generalSettingValueItemView3;
        this.viewSettingDeleteCache = generalSettingValueItemView4;
        this.viewSettingDisplayLanguage = generalSettingValueItemView5;
        this.viewSettingLab = generalSettingValueItemView6;
        this.viewSettingLoginInfo = generalSettingValueItemView7;
        this.viewSettingLogout = textView0;
        this.viewSettingMyCafeDefaultTab = generalSettingValueItemView8;
        this.viewSettingMyFeedDefaultTab = generalSettingValueItemView9;
        this.viewSettingNightMode = generalSettingValueItemView10;
        this.viewSettingNoti = generalSettingValueItemView11;
        this.viewSettingNotiSelfTest = generalSettingValueItemView12;
        this.viewSettingPrivate = generalSettingValueItemView13;
        this.viewSettingRead = generalSettingValueItemView14;
        this.viewSettingStartPage = generalSettingValueItemView15;
        this.viewSettingWrite = generalSettingValueItemView16;
    }

    public static g1 bind(View view0) {
        int v = T0.fragment_setting_layout_home_setting;
        LinearLayout linearLayout0 = (LinearLayout)b.findChildViewById(view0, v);
        if(linearLayout0 != null) {
            v = T0.ll_setting_items;
            LinearLayout linearLayout1 = (LinearLayout)b.findChildViewById(view0, v);
            if(linearLayout1 != null) {
                v = T0.scroll_view;
                ScrollView scrollView0 = (ScrollView)b.findChildViewById(view0, v);
                if(scrollView0 != null) {
                    v = T0.view_setting_app_detail;
                    GeneralSettingValueItemView generalSettingValueItemView0 = (GeneralSettingValueItemView)b.findChildViewById(view0, v);
                    if(generalSettingValueItemView0 != null) {
                        v = T0.view_setting_app_info;
                        GeneralSettingValueItemView generalSettingValueItemView1 = (GeneralSettingValueItemView)b.findChildViewById(view0, v);
                        if(generalSettingValueItemView1 != null) {
                            v = T0.view_setting_board;
                            GeneralSettingValueItemView generalSettingValueItemView2 = (GeneralSettingValueItemView)b.findChildViewById(view0, v);
                            if(generalSettingValueItemView2 != null) {
                                v = T0.view_setting_chat_block;
                                GeneralSettingValueItemView generalSettingValueItemView3 = (GeneralSettingValueItemView)b.findChildViewById(view0, v);
                                if(generalSettingValueItemView3 != null) {
                                    v = T0.view_setting_delete_cache;
                                    GeneralSettingValueItemView generalSettingValueItemView4 = (GeneralSettingValueItemView)b.findChildViewById(view0, v);
                                    if(generalSettingValueItemView4 != null) {
                                        v = T0.view_setting_display_language;
                                        GeneralSettingValueItemView generalSettingValueItemView5 = (GeneralSettingValueItemView)b.findChildViewById(view0, v);
                                        if(generalSettingValueItemView5 != null) {
                                            v = T0.view_setting_lab;
                                            GeneralSettingValueItemView generalSettingValueItemView6 = (GeneralSettingValueItemView)b.findChildViewById(view0, v);
                                            if(generalSettingValueItemView6 != null) {
                                                v = T0.view_setting_login_info;
                                                GeneralSettingValueItemView generalSettingValueItemView7 = (GeneralSettingValueItemView)b.findChildViewById(view0, v);
                                                if(generalSettingValueItemView7 != null) {
                                                    v = T0.view_setting_logout;
                                                    TextView textView0 = (TextView)b.findChildViewById(view0, v);
                                                    if(textView0 != null) {
                                                        v = T0.view_setting_my_cafe_default_tab;
                                                        GeneralSettingValueItemView generalSettingValueItemView8 = (GeneralSettingValueItemView)b.findChildViewById(view0, v);
                                                        if(generalSettingValueItemView8 != null) {
                                                            v = T0.view_setting_my_feed_default_tab;
                                                            GeneralSettingValueItemView generalSettingValueItemView9 = (GeneralSettingValueItemView)b.findChildViewById(view0, v);
                                                            if(generalSettingValueItemView9 != null) {
                                                                v = T0.view_setting_night_mode;
                                                                GeneralSettingValueItemView generalSettingValueItemView10 = (GeneralSettingValueItemView)b.findChildViewById(view0, v);
                                                                if(generalSettingValueItemView10 != null) {
                                                                    v = T0.view_setting_noti;
                                                                    GeneralSettingValueItemView generalSettingValueItemView11 = (GeneralSettingValueItemView)b.findChildViewById(view0, v);
                                                                    if(generalSettingValueItemView11 != null) {
                                                                        v = T0.view_setting_noti_self_test;
                                                                        GeneralSettingValueItemView generalSettingValueItemView12 = (GeneralSettingValueItemView)b.findChildViewById(view0, v);
                                                                        if(generalSettingValueItemView12 != null) {
                                                                            v = T0.view_setting_private;
                                                                            GeneralSettingValueItemView generalSettingValueItemView13 = (GeneralSettingValueItemView)b.findChildViewById(view0, v);
                                                                            if(generalSettingValueItemView13 != null) {
                                                                                v = T0.view_setting_read;
                                                                                GeneralSettingValueItemView generalSettingValueItemView14 = (GeneralSettingValueItemView)b.findChildViewById(view0, v);
                                                                                if(generalSettingValueItemView14 != null) {
                                                                                    v = T0.view_setting_start_page;
                                                                                    GeneralSettingValueItemView generalSettingValueItemView15 = (GeneralSettingValueItemView)b.findChildViewById(view0, v);
                                                                                    if(generalSettingValueItemView15 != null) {
                                                                                        v = T0.view_setting_write;
                                                                                        GeneralSettingValueItemView generalSettingValueItemView16 = (GeneralSettingValueItemView)b.findChildViewById(view0, v);
                                                                                        if(generalSettingValueItemView16 != null) {
                                                                                            return new g1(((CafeLayout)view0), ((CafeLayout)view0), linearLayout0, linearLayout1, scrollView0, generalSettingValueItemView0, generalSettingValueItemView1, generalSettingValueItemView2, generalSettingValueItemView3, generalSettingValueItemView4, generalSettingValueItemView5, generalSettingValueItemView6, generalSettingValueItemView7, textView0, generalSettingValueItemView8, generalSettingValueItemView9, generalSettingValueItemView10, generalSettingValueItemView11, generalSettingValueItemView12, generalSettingValueItemView13, generalSettingValueItemView14, generalSettingValueItemView15, generalSettingValueItemView16);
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

    public CafeLayout getRoot() {
        return this.b;
    }

    public static g1 inflate(LayoutInflater layoutInflater0) {
        return g1.inflate(layoutInflater0, null, false);
    }

    public static g1 inflate(LayoutInflater layoutInflater0, ViewGroup viewGroup0, boolean z) {
        View view0 = layoutInflater0.inflate(V0.fragment_setting, viewGroup0, false);
        if(z) {
            viewGroup0.addView(view0);
        }
        return g1.bind(view0);
    }
}

