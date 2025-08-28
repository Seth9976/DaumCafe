package net.daum.android.cafe.activity.chat.controller;

import Bb.c;
import Qb.m;
import android.content.Intent;
import android.text.Html;
import android.text.Spanned;
import android.view.View.OnClickListener;
import android.view.View;
import android.view.ViewStub;
import android.widget.ImageView;
import android.widget.TextView;
import net.daum.android.cafe.S0;
import net.daum.android.cafe.T0;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.activity.chat.ChatProfileActivity;
import net.daum.android.cafe.image.ProfileImageType;
import net.daum.android.cafe.login.LoginFacade;
import net.daum.android.cafe.model.CafeInfo;
import net.daum.android.cafe.model.chat.SendMsgUnavailableReason;
import net.daum.android.cafe.model.profile.Member;
import net.daum.android.cafe.model.profile.Profile;
import net.daum.android.cafe.model.profile.ProfileModel;
import net.daum.android.cafe.util.p0;
import net.daum.android.cafe.util.z;
import net.daum.android.cafe.widget.cafelayout.CafeLayout;

public final class a implements View.OnClickListener {
    public final ChatProfileActivity b;
    public final View c;
    public final String d;
    public final boolean e;
    public View f;
    public final ImageView g;
    public final TextView h;
    public final TextView i;
    public final TextView j;
    public final View k;
    public final TextView l;
    public final View m;
    public final TextView n;
    public final View o;
    public final TextView p;
    public final View q;
    public final TextView r;
    public final View s;
    public final TextView t;
    public final View u;
    public final TextView v;
    public final View w;
    public final TextView x;
    public final View y;

    public a(ChatProfileActivity chatProfileActivity0, View view0, Intent intent0) {
        super();
        this.b = chatProfileActivity0;
        this.c = view0;
        String s = intent0.getStringExtra("UNAVAILABLE_REASON");
        this.d = s;
        this.e = intent0.getBooleanExtra("IS_CAFE_CHAT", false);
        ((CafeLayout)chatProfileActivity0.findViewById(T0.cafe_layout)).setOnClickNavigationBarMenuListener(new c(this, 16));
        if(SendMsgUnavailableReason.showableProfile(s)) {
            this.g = (ImageView)view0.findViewById(T0.activity_chat_profile_image);
            this.h = (TextView)view0.findViewById(T0.activity_chat_profile_nick);
            this.i = (TextView)view0.findViewById(T0.activity_chat_profile_cafe);
            this.j = (TextView)view0.findViewById(T0.activity_chat_profile_role);
            this.k = view0.findViewById(T0.activity_chat_profile_info_detail_userid_layout);
            this.l = (TextView)view0.findViewById(T0.activity_chat_profile_info_detail_userid);
            this.m = view0.findViewById(T0.activity_chat_profile_info_detail_sa_layout);
            this.n = (TextView)view0.findViewById(T0.activity_chat_profile_info_detail_sa);
            this.o = view0.findViewById(T0.activity_chat_profile_info_detail_home_visit_cnt_layout);
            this.p = (TextView)view0.findViewById(T0.activity_chat_profile_info_detail_home_visit_cnt);
            this.q = view0.findViewById(T0.activity_chat_profile_info_detail_tot_article_cnt_layout);
            this.r = (TextView)view0.findViewById(T0.activity_chat_profile_info_detail_tot_article_cnt);
            this.s = view0.findViewById(T0.activity_chat_profile_info_detail_tot_comment_cnt_layout);
            this.t = (TextView)view0.findViewById(T0.activity_chat_profile_info_detail_tot_comment_cnt);
            this.u = view0.findViewById(T0.activity_chat_profile_info_detail_regdt_layout);
            this.v = (TextView)view0.findViewById(T0.activity_chat_profile_info_detail_regdt);
            this.w = view0.findViewById(T0.activity_chat_profile_info_detail_last_cnt_dt_layout);
            this.x = (TextView)view0.findViewById(T0.activity_chat_profile_info_detail_last_cnt_dt);
            this.y = view0.findViewById(T0.activity_chat_profile_info_send_message);
            return;
        }
        this.showNoPermView();
    }

    @Override  // android.view.View$OnClickListener
    public void onClick(View view0) {
        if(view0.getId() == T0.activity_chat_profile_info_send_message) {
            Object object0 = view0.getTag();
            O9.a.goToChatRoom(this.b, (object0 instanceof Member ? ((Member)object0) : null), false);
        }
    }

    public void renderProfileInfo(ProfileModel profileModel0) {
        Profile profile0 = profileModel0.getProfile();
        CafeInfo cafeInfo0 = profileModel0.getCafeInfo();
        Member member0 = profile0 == null ? null : profile0.getMember();
        ChatProfileActivity chatProfileActivity0 = this.b;
        if(profile0 != null && cafeInfo0 != null && member0 != null) {
            this.c.setVisibility(0);
            String s = member0.getProfileimage();
            if(z.isEmpty(s)) {
                this.g.setImageResource(S0.profile_108x108);
            }
            else {
                Qb.z z0 = new Qb.z().placeholder(ProfileImageType.XLARGE_STILL.getDefaultProfileResId()).border().rounded(2.0f);
                String s1 = ProfileImageType.XLARGE_STILL.getProfileImageUrl(s);
                m.loadBitmap(this.g, s1, z0);
            }
            Spanned spanned0 = Html.fromHtml(member0.getName());
            this.h.setText(spanned0);
            Spanned spanned1 = Html.fromHtml(cafeInfo0.getName());
            this.i.setText(spanned1);
            Spanned spanned2 = Html.fromHtml(member0.getRoleName());
            this.j.setText(spanned2);
            if(member0.isNoReadPermMemeberInfo()) {
                this.showNoPermView();
            }
            else {
                this.k.setVisibility(0);
                this.l.setText(member0.getEmail());
                String s2 = member0.getSexNage();
                if(z.isEmpty(s2)) {
                    this.m.setVisibility(8);
                }
                else {
                    this.m.setVisibility(0);
                    this.n.setText(s2);
                }
                this.o.setVisibility(0);
                this.p.setText(member0.getHomeVisitCnt());
                this.q.setVisibility(0);
                String s3 = chatProfileActivity0.getString(Z0.chat_profile_write_count, new Object[]{String.valueOf(profile0.getTotalArticleCnt())});
                this.r.setText(s3);
                this.s.setVisibility(0);
                String s4 = chatProfileActivity0.getString(Z0.chat_profile_write_count, new Object[]{String.valueOf(profile0.getTotalCommentCnt())});
                this.t.setText(s4);
                this.u.setVisibility(0);
                this.v.setText(member0.getRegdt());
                this.w.setVisibility(0);
                this.x.setText(member0.getLastcntdt());
            }
            if(this.e && M9.a.isNotMyId(LoginFacade.INSTANCE.getUserId(), member0.getUserid()) && p0.hasNormalMemberRole(profileModel0.getMember().getRolecode())) {
                this.y.setVisibility(0);
                this.y.setOnClickListener(this);
                this.y.setTag(member0);
                return;
            }
            this.y.setVisibility(8);
            this.y.setOnClickListener(null);
            return;
        }
        chatProfileActivity0.onFailed(false);
    }

    public void showNoPermView() {
        if(this.f == null) {
            this.f = ((ViewStub)this.b.findViewById(T0.activity_chat_profile_no_perm)).inflate();
        }
        this.c.setVisibility(8);
        this.f.setVisibility(0);
    }

    public void showProfileInfo(String s, String s1) {
        if(SendMsgUnavailableReason.showableProfile(this.d)) {
            this.b.getChatProfileManager().loadProfileInfo(s, s1);
        }
    }
}

