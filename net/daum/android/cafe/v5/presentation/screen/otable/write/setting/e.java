package net.daum.android.cafe.v5.presentation.screen.otable.write.setting;

import android.content.Intent;
import androidx.activity.G;

public final class e extends G {
    public final OtableWriteSettingActivity a;

    public e(OtableWriteSettingActivity otableWriteSettingActivity0) {
        this.a = otableWriteSettingActivity0;
        super(true);
    }

    @Override  // androidx.activity.G
    public void handleOnBackPressed() {
        Intent intent0 = new Intent();
        intent0.putExtra("POST_SETTING", this.a.h().getPostSetting());
        this.a.setResult(-1, intent0);
        this.a.finish();
    }
}

