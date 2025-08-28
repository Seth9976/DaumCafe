package net.daum.android.cafe.activity.profile;

import Ja.a;
import net.daum.android.cafe.model.RequestResult;
import net.daum.android.cafe.model.profile.ProfileModel;

public final class c0 extends a {
    public final ProfileSettingRenameActivity a;

    public c0(ProfileSettingRenameActivity profileSettingRenameActivity0) {
        this.a = profileSettingRenameActivity0;
        super();
    }

    @Override  // Ja.a
    public void onGetProfile(ProfileModel profileModel0) {
        this.a.t.onUpdateData(profileModel0);
    }

    @Override  // Ja.a
    public void onUpdateNickName(RequestResult requestResult0) {
        this.a.finish();
    }
}

