package net.daum.android.cafe.activity.profile.view;

import Ea.d;
import Qb.m;
import net.daum.android.cafe.S0;
import net.daum.android.cafe.activity.profile.ProfileSettingActivity;
import net.daum.android.cafe.image.ProfileImageType;
import net.daum.android.cafe.model.profile.Member;
import net.daum.android.cafe.model.profile.ProfileModel;

public final class i {
    public final k a;
    public final p b;
    public final u c;
    public final l d;
    public final v e;
    public final ProfileSettingViewInfoOpen f;
    public final z g;

    public i(ProfileSettingActivity profileSettingActivity0) {
        super();
        this.d = l.getInstance(profileSettingActivity0);
        this.e = v.getInstance(profileSettingActivity0);
        this.f = ProfileSettingViewInfoOpen.getInstance(profileSettingActivity0);
        this.b = p.getInstance(profileSettingActivity0);
        this.g = z.getInstance(profileSettingActivity0);
        this.a = k.getInstance(profileSettingActivity0);
        this.c = u.getInstance_(profileSettingActivity0);
    }

    public void afterSetContentView() {
        this.d.afterSetContentView();
        this.e.afterSetContentView();
        this.f.afterSetContentView();
        this.b.afterSetContentView();
        this.g.afterSetContentView();
        this.a.afterSetContentView_();
        this.c.afterSetContentView();
    }

    public static i getInstance(ProfileSettingActivity profileSettingActivity0) {
        return new i(profileSettingActivity0);
    }

    public void onUpdateData(ProfileModel profileModel0) {
        if(profileModel0 != null && profileModel0.getProfile() != null) {
            Member member0 = profileModel0.getProfile().getMember();
            if(member0 != null) {
                this.setProfileImage(member0.getProfileimage());
                this.setProfileName(member0.getName());
                this.setProfileFavFriend(Boolean.valueOf(member0.isFollowable()));
                this.setProfileReset(member0.getProfileResetDttm());
                this.onUpdateOpenlvl(member0);
            }
        }
    }

    public void onUpdateOpenlvl(Member member0) {
        this.f.onUpdateData(member0);
        this.g.onUpdateData(member0);
    }

    public void setProfileFavFriend(Boolean boolean0) {
        this.d.onUpdateData(boolean0);
    }

    public void setProfileImage(String s) {
        p p0 = this.b;
        p0.getClass();
        if(net.daum.android.cafe.util.z.isEmpty(s)) {
            p0.b.setImageResource(S0.profile_81x81);
            p0.c = false;
            return;
        }
        m.loadImage(p0.b, ProfileImageType.LARGE.getProfileImageUrl(s), Qb.z.Companion.getProfileRoundedIcon(), new d(p0, 9));
        p0.c = true;
    }

    public void setProfileName(String s) {
        this.c.onUpdateData(s);
    }

    public void setProfileReset(String s) {
        this.e.onUpdateData(s);
    }
}

