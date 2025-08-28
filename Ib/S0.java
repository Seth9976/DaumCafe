package Ib;

import K1.a;
import K1.b;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import net.daum.android.cafe.T0;
import net.daum.android.cafe.V0;
import net.daum.android.cafe.widget.cafelayout.CafeLayout;
import net.daum.android.cafe.widget.setting.general.GeneralSettingCheckBoxItemView;
import net.daum.android.cafe.widget.setting.general.GeneralSettingValueItemView;

public final class s0 implements a {
    public final CafeLayout b;
    public final CafeLayout cafeLayout;
    public final LinearLayout cafeLayoutContent;
    public final ImageView fragmentNotiSettingIcoAlarmHelp;
    public final TextView fragmentNotiSettingTextNotiMyFeedTitle;
    public final TextView fragmentNotiSettingTextNotiTableTitle;
    public final LinearLayout llMyNoticeTitle;
    public final ConstraintLayout rlAlarmHelp;
    public final ScrollView scrollView;
    public final TextView tvNotiPreviewTitle;
    public final GeneralSettingCheckBoxItemView viewSettingBbsFeed;
    public final GeneralSettingValueItemView viewSettingBbsFeedMore;
    public final GeneralSettingCheckBoxItemView viewSettingBbsNoti;
    public final GeneralSettingValueItemView viewSettingCustomNoti;
    public final GeneralSettingCheckBoxItemView viewSettingHotply;
    public final GeneralSettingValueItemView viewSettingHotplyMore;
    public final GeneralSettingCheckBoxItemView viewSettingInterestFeed;
    public final GeneralSettingValueItemView viewSettingInterestFeedMore;
    public final GeneralSettingCheckBoxItemView viewSettingKeywordFeed;
    public final GeneralSettingValueItemView viewSettingKeywordFeedMore;
    public final GeneralSettingCheckBoxItemView viewSettingNotiChat;
    public final GeneralSettingCheckBoxItemView viewSettingNotiPreview;
    public final GeneralSettingCheckBoxItemView viewSettingNotiWakeLock;
    public final GeneralSettingCheckBoxItemView viewSettingPushNoti;
    public final GeneralSettingCheckBoxItemView viewSettingTableNewPost;
    public final GeneralSettingCheckBoxItemView viewSettingUserFeed;
    public final GeneralSettingValueItemView viewSettingUserFeedMore;
    public final GeneralSettingCheckBoxItemView viewSettingUserNoti;

    public s0(CafeLayout cafeLayout0, CafeLayout cafeLayout1, LinearLayout linearLayout0, ImageView imageView0, TextView textView0, TextView textView1, LinearLayout linearLayout1, ConstraintLayout constraintLayout0, ScrollView scrollView0, TextView textView2, GeneralSettingCheckBoxItemView generalSettingCheckBoxItemView0, GeneralSettingValueItemView generalSettingValueItemView0, GeneralSettingCheckBoxItemView generalSettingCheckBoxItemView1, GeneralSettingValueItemView generalSettingValueItemView1, GeneralSettingCheckBoxItemView generalSettingCheckBoxItemView2, GeneralSettingValueItemView generalSettingValueItemView2, GeneralSettingCheckBoxItemView generalSettingCheckBoxItemView3, GeneralSettingValueItemView generalSettingValueItemView3, GeneralSettingCheckBoxItemView generalSettingCheckBoxItemView4, GeneralSettingValueItemView generalSettingValueItemView4, GeneralSettingCheckBoxItemView generalSettingCheckBoxItemView5, GeneralSettingCheckBoxItemView generalSettingCheckBoxItemView6, GeneralSettingCheckBoxItemView generalSettingCheckBoxItemView7, GeneralSettingCheckBoxItemView generalSettingCheckBoxItemView8, GeneralSettingCheckBoxItemView generalSettingCheckBoxItemView9, GeneralSettingCheckBoxItemView generalSettingCheckBoxItemView10, GeneralSettingValueItemView generalSettingValueItemView5, GeneralSettingCheckBoxItemView generalSettingCheckBoxItemView11) {
        super();
        this.b = cafeLayout0;
        this.cafeLayout = cafeLayout1;
        this.cafeLayoutContent = linearLayout0;
        this.fragmentNotiSettingIcoAlarmHelp = imageView0;
        this.fragmentNotiSettingTextNotiMyFeedTitle = textView0;
        this.fragmentNotiSettingTextNotiTableTitle = textView1;
        this.llMyNoticeTitle = linearLayout1;
        this.rlAlarmHelp = constraintLayout0;
        this.scrollView = scrollView0;
        this.tvNotiPreviewTitle = textView2;
        this.viewSettingBbsFeed = generalSettingCheckBoxItemView0;
        this.viewSettingBbsFeedMore = generalSettingValueItemView0;
        this.viewSettingBbsNoti = generalSettingCheckBoxItemView1;
        this.viewSettingCustomNoti = generalSettingValueItemView1;
        this.viewSettingHotply = generalSettingCheckBoxItemView2;
        this.viewSettingHotplyMore = generalSettingValueItemView2;
        this.viewSettingInterestFeed = generalSettingCheckBoxItemView3;
        this.viewSettingInterestFeedMore = generalSettingValueItemView3;
        this.viewSettingKeywordFeed = generalSettingCheckBoxItemView4;
        this.viewSettingKeywordFeedMore = generalSettingValueItemView4;
        this.viewSettingNotiChat = generalSettingCheckBoxItemView5;
        this.viewSettingNotiPreview = generalSettingCheckBoxItemView6;
        this.viewSettingNotiWakeLock = generalSettingCheckBoxItemView7;
        this.viewSettingPushNoti = generalSettingCheckBoxItemView8;
        this.viewSettingTableNewPost = generalSettingCheckBoxItemView9;
        this.viewSettingUserFeed = generalSettingCheckBoxItemView10;
        this.viewSettingUserFeedMore = generalSettingValueItemView5;
        this.viewSettingUserNoti = generalSettingCheckBoxItemView11;
    }

    public static s0 bind(View view0) {
        int v = T0.cafe_layout_content;
        LinearLayout linearLayout0 = (LinearLayout)b.findChildViewById(view0, v);
        if(linearLayout0 != null) {
            v = T0.fragment_noti_setting_ico_alarm_help;
            ImageView imageView0 = (ImageView)b.findChildViewById(view0, v);
            if(imageView0 != null) {
                v = T0.fragment_noti_setting_text_noti_my_feed_title;
                TextView textView0 = (TextView)b.findChildViewById(view0, v);
                if(textView0 != null) {
                    v = T0.fragment_noti_setting_text_noti_table_title;
                    TextView textView1 = (TextView)b.findChildViewById(view0, v);
                    if(textView1 != null) {
                        v = T0.ll_my_notice_title;
                        LinearLayout linearLayout1 = (LinearLayout)b.findChildViewById(view0, v);
                        if(linearLayout1 != null) {
                            v = T0.rl_alarm_help;
                            ConstraintLayout constraintLayout0 = (ConstraintLayout)b.findChildViewById(view0, v);
                            if(constraintLayout0 != null) {
                                v = T0.scroll_view;
                                ScrollView scrollView0 = (ScrollView)b.findChildViewById(view0, v);
                                if(scrollView0 != null) {
                                    v = T0.tv_noti_preview_title;
                                    TextView textView2 = (TextView)b.findChildViewById(view0, v);
                                    if(textView2 != null) {
                                        v = T0.view_setting_bbs_feed;
                                        GeneralSettingCheckBoxItemView generalSettingCheckBoxItemView0 = (GeneralSettingCheckBoxItemView)b.findChildViewById(view0, v);
                                        if(generalSettingCheckBoxItemView0 != null) {
                                            v = T0.view_setting_bbs_feed_more;
                                            GeneralSettingValueItemView generalSettingValueItemView0 = (GeneralSettingValueItemView)b.findChildViewById(view0, v);
                                            if(generalSettingValueItemView0 != null) {
                                                v = T0.view_setting_bbs_noti;
                                                GeneralSettingCheckBoxItemView generalSettingCheckBoxItemView1 = (GeneralSettingCheckBoxItemView)b.findChildViewById(view0, v);
                                                if(generalSettingCheckBoxItemView1 != null) {
                                                    v = T0.view_setting_custom_noti;
                                                    GeneralSettingValueItemView generalSettingValueItemView1 = (GeneralSettingValueItemView)b.findChildViewById(view0, v);
                                                    if(generalSettingValueItemView1 != null) {
                                                        v = T0.view_setting_hotply;
                                                        GeneralSettingCheckBoxItemView generalSettingCheckBoxItemView2 = (GeneralSettingCheckBoxItemView)b.findChildViewById(view0, v);
                                                        if(generalSettingCheckBoxItemView2 != null) {
                                                            v = T0.view_setting_hotply_more;
                                                            GeneralSettingValueItemView generalSettingValueItemView2 = (GeneralSettingValueItemView)b.findChildViewById(view0, v);
                                                            if(generalSettingValueItemView2 != null) {
                                                                v = T0.view_setting_interest_feed;
                                                                GeneralSettingCheckBoxItemView generalSettingCheckBoxItemView3 = (GeneralSettingCheckBoxItemView)b.findChildViewById(view0, v);
                                                                if(generalSettingCheckBoxItemView3 != null) {
                                                                    v = T0.view_setting_interest_feed_more;
                                                                    GeneralSettingValueItemView generalSettingValueItemView3 = (GeneralSettingValueItemView)b.findChildViewById(view0, v);
                                                                    if(generalSettingValueItemView3 != null) {
                                                                        v = T0.view_setting_keyword_feed;
                                                                        GeneralSettingCheckBoxItemView generalSettingCheckBoxItemView4 = (GeneralSettingCheckBoxItemView)b.findChildViewById(view0, v);
                                                                        if(generalSettingCheckBoxItemView4 != null) {
                                                                            v = T0.view_setting_keyword_feed_more;
                                                                            GeneralSettingValueItemView generalSettingValueItemView4 = (GeneralSettingValueItemView)b.findChildViewById(view0, v);
                                                                            if(generalSettingValueItemView4 != null) {
                                                                                v = T0.view_setting_noti_chat;
                                                                                GeneralSettingCheckBoxItemView generalSettingCheckBoxItemView5 = (GeneralSettingCheckBoxItemView)b.findChildViewById(view0, v);
                                                                                if(generalSettingCheckBoxItemView5 != null) {
                                                                                    v = T0.view_setting_noti_preview;
                                                                                    GeneralSettingCheckBoxItemView generalSettingCheckBoxItemView6 = (GeneralSettingCheckBoxItemView)b.findChildViewById(view0, v);
                                                                                    if(generalSettingCheckBoxItemView6 != null) {
                                                                                        v = T0.view_setting_noti_wake_lock;
                                                                                        GeneralSettingCheckBoxItemView generalSettingCheckBoxItemView7 = (GeneralSettingCheckBoxItemView)b.findChildViewById(view0, v);
                                                                                        if(generalSettingCheckBoxItemView7 != null) {
                                                                                            v = T0.view_setting_push_noti;
                                                                                            GeneralSettingCheckBoxItemView generalSettingCheckBoxItemView8 = (GeneralSettingCheckBoxItemView)b.findChildViewById(view0, v);
                                                                                            if(generalSettingCheckBoxItemView8 != null) {
                                                                                                v = T0.view_setting_table_new_post;
                                                                                                GeneralSettingCheckBoxItemView generalSettingCheckBoxItemView9 = (GeneralSettingCheckBoxItemView)b.findChildViewById(view0, v);
                                                                                                if(generalSettingCheckBoxItemView9 != null) {
                                                                                                    v = T0.view_setting_user_feed;
                                                                                                    GeneralSettingCheckBoxItemView generalSettingCheckBoxItemView10 = (GeneralSettingCheckBoxItemView)b.findChildViewById(view0, v);
                                                                                                    if(generalSettingCheckBoxItemView10 != null) {
                                                                                                        v = T0.view_setting_user_feed_more;
                                                                                                        GeneralSettingValueItemView generalSettingValueItemView5 = (GeneralSettingValueItemView)b.findChildViewById(view0, v);
                                                                                                        if(generalSettingValueItemView5 != null) {
                                                                                                            v = T0.view_setting_user_noti;
                                                                                                            GeneralSettingCheckBoxItemView generalSettingCheckBoxItemView11 = (GeneralSettingCheckBoxItemView)b.findChildViewById(view0, v);
                                                                                                            if(generalSettingCheckBoxItemView11 != null) {
                                                                                                                return new s0(((CafeLayout)view0), ((CafeLayout)view0), linearLayout0, imageView0, textView0, textView1, linearLayout1, constraintLayout0, scrollView0, textView2, generalSettingCheckBoxItemView0, generalSettingValueItemView0, generalSettingCheckBoxItemView1, generalSettingValueItemView1, generalSettingCheckBoxItemView2, generalSettingValueItemView2, generalSettingCheckBoxItemView3, generalSettingValueItemView3, generalSettingCheckBoxItemView4, generalSettingValueItemView4, generalSettingCheckBoxItemView5, generalSettingCheckBoxItemView6, generalSettingCheckBoxItemView7, generalSettingCheckBoxItemView8, generalSettingCheckBoxItemView9, generalSettingCheckBoxItemView10, generalSettingValueItemView5, generalSettingCheckBoxItemView11);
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

    public CafeLayout getRoot() {
        return this.b;
    }

    public static s0 inflate(LayoutInflater layoutInflater0) {
        return s0.inflate(layoutInflater0, null, false);
    }

    public static s0 inflate(LayoutInflater layoutInflater0, ViewGroup viewGroup0, boolean z) {
        View view0 = layoutInflater0.inflate(V0.fragment_notification_setting, viewGroup0, false);
        if(z) {
            viewGroup0.addView(view0);
        }
        return s0.bind(view0);
    }
}

