package net.daum.android.cafe.activity.profile.view;

import android.widget.TextView;
import net.daum.android.cafe.T0;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.activity.cafe.home.tabs.recent.o;
import net.daum.android.cafe.activity.profile.ProfileSettingActivity;
import net.daum.android.cafe.v5.presentation.screen.view.CafeSwitchComposeView;

public final class l {
    public final ProfileSettingActivity a;
    public CafeSwitchComposeView b;
    public TextView c;

    public l(ProfileSettingActivity profileSettingActivity0) {
        super();
        this.a = profileSettingActivity0;
    }

    public void afterSetContentView() {
        this.b = (CafeSwitchComposeView)this.a.findViewById(T0.activity_profile_setting_check_followyn);
        this.c = (TextView)this.a.findViewById(T0.activity_profile_setting_text_friend_info);
    }

    public static l getInstance(ProfileSettingActivity profileSettingActivity0) {
        return new l(profileSettingActivity0);
    }

    public void onUpdateData(Boolean boolean0) {
        this.b.setChecked(boolean0.booleanValue());
        this.b.setListener(new o(this, 17));
        this.c.setText(Z0.ProfileSettingFavoriteFriendView_favorite_friend_info);
    }
}

