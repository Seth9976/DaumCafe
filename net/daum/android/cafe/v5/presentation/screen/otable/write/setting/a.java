package net.daum.android.cafe.v5.presentation.screen.otable.write.setting;

import android.content.Context;
import androidx.activity.contextaware.d;
import net.daum.android.cafe.k;

public final class a implements d {
    public final OtableWriteSettingActivity a;

    public a(OtableWriteSettingActivity otableWriteSettingActivity0) {
        super();
        this.a = otableWriteSettingActivity0;
    }

    @Override  // androidx.activity.contextaware.d
    public void onContextAvailable(Context context0) {
        OtableWriteSettingActivity otableWriteSettingActivity0 = this.a;
        if(!otableWriteSettingActivity0.w) {
            otableWriteSettingActivity0.w = true;
            ((k)(((g)otableWriteSettingActivity0.generatedComponent()))).injectOtableWriteSettingActivity(otableWriteSettingActivity0);
        }
    }
}

