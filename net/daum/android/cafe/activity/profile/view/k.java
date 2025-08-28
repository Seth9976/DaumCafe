package net.daum.android.cafe.activity.profile.view;

import net.daum.android.cafe.T0;
import net.daum.android.cafe.activity.profile.ProfileSettingActivity;
import net.daum.android.cafe.widget.cafelayout.CafeLayout;

public final class k {
    public final ProfileSettingActivity a;
    public final j b;

    public k(ProfileSettingActivity profileSettingActivity0) {
        super();
        this.b = new j(this);
        this.a = profileSettingActivity0;
    }

    public void afterSetContentView_() {
        ((CafeLayout)this.a.findViewById(T0.cafe_layout)).setOnClickNavigationBarMenuListener(this.b);
    }

    public static k getInstance(ProfileSettingActivity profileSettingActivity0) {
        return new k(profileSettingActivity0);
    }
}

