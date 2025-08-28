package net.daum.android.cafe.activity.profile.view;

import android.widget.ImageView;
import net.daum.android.cafe.T0;
import net.daum.android.cafe.activity.profile.ProfileSettingActivity;

public final class p {
    public final ProfileSettingActivity a;
    public ImageView b;
    public boolean c;
    public boolean d;

    public p(ProfileSettingActivity profileSettingActivity0) {
        super();
        this.a = profileSettingActivity0;
    }

    public void afterSetContentView() {
        this.b = (ImageView)this.a.findViewById(T0.activity_profile_setting_image);
        this.a.findViewById(T0.activity_profile_setting_layout_image).setOnClickListener(new m(this, 0));
        this.d = false;
    }

    public static p getInstance(ProfileSettingActivity profileSettingActivity0) {
        return new p(profileSettingActivity0);
    }
}

