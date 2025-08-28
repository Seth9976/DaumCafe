package net.daum.android.cafe.activity.profile.view;

import android.widget.LinearLayout;
import android.widget.TextView;
import l9.f;
import net.daum.android.cafe.T0;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.activity.profile.ProfileSettingActivity;
import net.daum.android.cafe.util.z;

public final class v {
    public final ProfileSettingActivity a;
    public LinearLayout b;
    public TextView c;
    public TextView d;

    public v(ProfileSettingActivity profileSettingActivity0) {
        super();
        this.a = profileSettingActivity0;
    }

    public void afterSetContentView() {
        TextView textView0 = (TextView)this.a.findViewById(T0.activity_profile_setting_button_reset_info);
        this.b = (LinearLayout)this.a.findViewById(T0.activity_profile_setting_layout_reset_info);
        this.c = (TextView)this.a.findViewById(T0.activity_profile_setting_text_reset_date);
        this.d = (TextView)this.a.findViewById(T0.activity_profile_setting_text_reset_time);
        this.a.findViewById(T0.activity_profile_setting_button_reset).setOnClickListener(new f(this, 18));
        textView0.setText(Z0.ProfileSettingProfileResetView_profile_reset_info);
    }

    public static v getInstance(ProfileSettingActivity profileSettingActivity0) {
        return new v(profileSettingActivity0);
    }

    public void onUpdateData(String s) {
        if(z.isEmpty(s)) {
            this.b.setVisibility(8);
            return;
        }
        this.b.setVisibility(0);
        this.c.setText(s.substring(0, 4) + "." + s.substring(4, 6) + "." + s.substring(6, 8));
        this.d.setText(s.substring(8, 10) + ":" + s.substring(10, 12));
    }
}

