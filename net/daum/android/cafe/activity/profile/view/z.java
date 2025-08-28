package net.daum.android.cafe.activity.profile.view;

import net.daum.android.cafe.T0;
import net.daum.android.cafe.activity.profile.ProfileSettingActivity;
import net.daum.android.cafe.model.profile.Member;
import net.daum.android.cafe.v5.presentation.screen.view.CafeSwitchComposeView;

public final class z {
    public final ProfileSettingActivity a;
    public CafeSwitchComposeView b;
    public CafeSwitchComposeView c;
    public CafeSwitchComposeView d;
    public Member e;

    public z(ProfileSettingActivity profileSettingActivity0) {
        super();
        this.a = profileSettingActivity0;
    }

    public void afterSetContentView() {
        this.b = (CafeSwitchComposeView)this.a.findViewById(T0.activity_profile_setting_checkbox_mailrcv);
        this.c = (CafeSwitchComposeView)this.a.findViewById(T0.activity_profile_setting_checkbox_msgrcv);
        this.d = (CafeSwitchComposeView)this.a.findViewById(T0.activity_profile_setting_checkbox_giftrcv);
        this.a.findViewById(T0.activity_profile_setting_layout_msgrcv).setOnClickListener(new y(this, 0));
        this.a.findViewById(T0.activity_profile_setting_layout_mailrcv).setOnClickListener(new y(this, 1));
        this.a.findViewById(T0.activity_profile_setting_layout_giftrcv).setOnClickListener(new y(this, 2));
    }

    public static z getInstance(ProfileSettingActivity profileSettingActivity0) {
        return new z(profileSettingActivity0);
    }

    public void onUpdateData(Member member0) {
        this.e = member0;
        this.b.setChecked(member0.getMailrcvynToBoolean());
        this.c.setChecked(member0.getMsgrcvynToBoolean());
        this.d.setChecked(member0.getGiftreceivedToBoolean());
        this.b.setListener(new w(this, 0));
        this.c.setListener(new w(this, 1));
        this.d.setListener(new w(this, 2));
    }
}

