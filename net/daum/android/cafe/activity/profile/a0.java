package net.daum.android.cafe.activity.profile;

import Ma.c;
import net.daum.android.cafe.model.profile.Member;

public final class a0 implements c {
    public final ProfileSettingActivity a;

    public a0(ProfileSettingActivity profileSettingActivity0) {
        super();
        this.a = profileSettingActivity0;
    }

    @Override  // Ma.c
    public void onRequestChangeUserInfoOpen(Member member0) {
        this.a.v.changeUserInfoOpenLevel(member0);
    }
}

