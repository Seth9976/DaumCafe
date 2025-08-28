package Ib;

import K1.a;
import K1.b;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.Barrier;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewpager2.widget.ViewPager2;
import com.google.android.material.tabs.TabLayout;
import net.daum.android.cafe.T0;
import net.daum.android.cafe.V0;
import net.daum.android.cafe.activity.profile.view.ProfileViewDetailUserInfo;
import net.daum.android.cafe.widget.FavoriteButton;
import net.daum.android.cafe.widget.cafelayout.CafeLayout;
import net.daum.android.cafe.widget.errorlayout.ErrorLayout;
import net.daum.android.cafe.widget.progressdialog.ProgressLayout;

public final class u implements a {
    public final CafeLayout b;
    public final Barrier buttonBarrier;
    public final CafeLayout cafeLayout;
    public final ImageView chatButton;
    public final View divider;
    public final ErrorLayout errorLayout;
    public final FavoriteButton favoriteButton;
    public final Button guideCloseButton;
    public final LinearLayout guideLayout;
    public final TextView guideText;
    public final ImageView infoButton;
    public final Barrier layoutBarrier;
    public final TextView nickNameText;
    public final ImageView profileImage;
    public final ConstraintLayout profileLayout;
    public final ProfileViewDetailUserInfo profileViewDetailUserInfo;
    public final ProgressLayout progressLayout;
    public final TextView roleNameText;
    public final ImageView settingButton;
    public final TabLayout tabLayout;
    public final ImageView talkButton;
    public final ViewPager2 viewPager;

    public u(CafeLayout cafeLayout0, Barrier barrier0, CafeLayout cafeLayout1, ImageView imageView0, View view0, ErrorLayout errorLayout0, FavoriteButton favoriteButton0, Button button0, LinearLayout linearLayout0, TextView textView0, ImageView imageView1, Barrier barrier1, TextView textView1, ImageView imageView2, ConstraintLayout constraintLayout0, ProfileViewDetailUserInfo profileViewDetailUserInfo0, ProgressLayout progressLayout0, TextView textView2, ImageView imageView3, TabLayout tabLayout0, ImageView imageView4, ViewPager2 viewPager20) {
        super();
        this.b = cafeLayout0;
        this.buttonBarrier = barrier0;
        this.cafeLayout = cafeLayout1;
        this.chatButton = imageView0;
        this.divider = view0;
        this.errorLayout = errorLayout0;
        this.favoriteButton = favoriteButton0;
        this.guideCloseButton = button0;
        this.guideLayout = linearLayout0;
        this.guideText = textView0;
        this.infoButton = imageView1;
        this.layoutBarrier = barrier1;
        this.nickNameText = textView1;
        this.profileImage = imageView2;
        this.profileLayout = constraintLayout0;
        this.profileViewDetailUserInfo = profileViewDetailUserInfo0;
        this.progressLayout = progressLayout0;
        this.roleNameText = textView2;
        this.settingButton = imageView3;
        this.tabLayout = tabLayout0;
        this.talkButton = imageView4;
        this.viewPager = viewPager20;
    }

    public static u bind(View view0) {
        int v = T0.button_barrier;
        View view1 = b.findChildViewById(view0, v);
        if(((Barrier)view1) != null) {
            v = T0.chat_button;
            View view2 = b.findChildViewById(view0, v);
            if(((ImageView)view2) != null) {
                v = T0.divider;
                View view3 = b.findChildViewById(view0, v);
                if(view3 != null) {
                    v = T0.error_layout;
                    View view4 = b.findChildViewById(view0, v);
                    if(((ErrorLayout)view4) != null) {
                        v = T0.favorite_button;
                        View view5 = b.findChildViewById(view0, v);
                        if(((FavoriteButton)view5) != null) {
                            v = T0.guide_close_button;
                            View view6 = b.findChildViewById(view0, v);
                            if(((Button)view6) != null) {
                                v = T0.guide_layout;
                                View view7 = b.findChildViewById(view0, v);
                                if(((LinearLayout)view7) != null) {
                                    v = T0.guide_text;
                                    View view8 = b.findChildViewById(view0, v);
                                    if(((TextView)view8) != null) {
                                        v = T0.info_button;
                                        View view9 = b.findChildViewById(view0, v);
                                        if(((ImageView)view9) != null) {
                                            v = T0.layout_barrier;
                                            View view10 = b.findChildViewById(view0, v);
                                            if(((Barrier)view10) != null) {
                                                v = T0.nick_name_text;
                                                View view11 = b.findChildViewById(view0, v);
                                                if(((TextView)view11) != null) {
                                                    v = T0.profile_image;
                                                    View view12 = b.findChildViewById(view0, v);
                                                    if(((ImageView)view12) != null) {
                                                        v = T0.profile_layout;
                                                        View view13 = b.findChildViewById(view0, v);
                                                        if(((ConstraintLayout)view13) != null) {
                                                            v = T0.profile_view_detail_user_info;
                                                            View view14 = b.findChildViewById(view0, v);
                                                            if(((ProfileViewDetailUserInfo)view14) != null) {
                                                                v = T0.progress_layout;
                                                                View view15 = b.findChildViewById(view0, v);
                                                                if(((ProgressLayout)view15) != null) {
                                                                    v = T0.role_name_text;
                                                                    View view16 = b.findChildViewById(view0, v);
                                                                    if(((TextView)view16) != null) {
                                                                        v = T0.setting_button;
                                                                        View view17 = b.findChildViewById(view0, v);
                                                                        if(((ImageView)view17) != null) {
                                                                            v = T0.tab_layout;
                                                                            View view18 = b.findChildViewById(view0, v);
                                                                            if(((TabLayout)view18) != null) {
                                                                                v = T0.talk_button;
                                                                                View view19 = b.findChildViewById(view0, v);
                                                                                if(((ImageView)view19) != null) {
                                                                                    v = T0.view_pager;
                                                                                    View view20 = b.findChildViewById(view0, v);
                                                                                    if(((ViewPager2)view20) != null) {
                                                                                        return new u(((CafeLayout)view0), ((Barrier)view1), ((CafeLayout)view0), ((ImageView)view2), view3, ((ErrorLayout)view4), ((FavoriteButton)view5), ((Button)view6), ((LinearLayout)view7), ((TextView)view8), ((ImageView)view9), ((Barrier)view10), ((TextView)view11), ((ImageView)view12), ((ConstraintLayout)view13), ((ProfileViewDetailUserInfo)view14), ((ProgressLayout)view15), ((TextView)view16), ((ImageView)view17), ((TabLayout)view18), ((ImageView)view19), ((ViewPager2)view20));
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

    public static u inflate(LayoutInflater layoutInflater0) {
        return u.inflate(layoutInflater0, null, false);
    }

    public static u inflate(LayoutInflater layoutInflater0, ViewGroup viewGroup0, boolean z) {
        View view0 = layoutInflater0.inflate(V0.activity_profile, viewGroup0, false);
        if(z) {
            viewGroup0.addView(view0);
        }
        return u.bind(view0);
    }
}

