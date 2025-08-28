package net.daum.android.cafe.activity.setting;

import android.content.Context;
import androidx.activity.contextaware.d;
import net.daum.android.cafe.k;

public final class r implements d {
    public final SettingActivity a;

    public r(SettingActivity settingActivity0) {
        super();
        this.a = settingActivity0;
    }

    @Override  // androidx.activity.contextaware.d
    public void onContextAvailable(Context context0) {
        SettingActivity settingActivity0 = this.a;
        if(!settingActivity0.u) {
            settingActivity0.u = true;
            ((k)(((z0)settingActivity0.generatedComponent()))).injectSettingActivity(settingActivity0);
        }
    }
}

