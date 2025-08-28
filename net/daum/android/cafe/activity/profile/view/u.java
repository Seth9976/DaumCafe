package net.daum.android.cafe.activity.profile.view;

import android.text.Html;
import android.widget.TextView;
import l9.f;
import net.daum.android.cafe.T0;
import net.daum.android.cafe.activity.profile.ProfileSettingActivity;

public final class u {
    public final ProfileSettingActivity a;
    public TextView b;

    public u(ProfileSettingActivity profileSettingActivity0) {
        super();
        this.a = profileSettingActivity0;
    }

    public void afterSetContentView() {
        this.b = (TextView)this.a.findViewById(T0.activity_profile_setting_text_name);
        this.a.findViewById(T0.activity_profile_setting_layout_name).setOnClickListener(new f(this, 17));
    }

    public static u getInstance_(ProfileSettingActivity profileSettingActivity0) {
        return new u(profileSettingActivity0);
    }

    public void onUpdateData(String s) {
        this.b.setText(Html.fromHtml(s));
    }
}

