package net.daum.android.cafe.activity.profile;

import Ja.a;
import net.daum.android.cafe.model.RequestResult;
import net.daum.android.cafe.model.profile.ProfileModel;

public final class e0 extends a {
    public final ProfileSettingResetActivity a;

    public e0(ProfileSettingResetActivity profileSettingResetActivity0) {
        this.a = profileSettingResetActivity0;
        super();
    }

    @Override  // Ja.a
    public void onGetProfile(ProfileModel profileModel0) {
        this.a.u.onUpdateData(profileModel0);
    }

    @Override  // Ja.a
    public void onResetProfile(RequestResult requestResult0) {
        this.a.finish();
    }
}

