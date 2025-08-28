package yc;

import android.content.Context;
import net.daum.android.cafe.activity.cafe.CafeFragmentType;
import net.daum.android.cafe.activity.setting.SettingActivity;

public final class k extends f {
    public static final String KEYWORD = "keyword";

    @Override  // yc.f
    public void startActivityByScheme(Context context0) {
        SettingActivity.intent(context0).fragmentType(CafeFragmentType.KEYWORD_NOTI_SETTING).grpCode(this.a.getQueryParameter("grpcode")).fldId(this.a.getQueryParameter("fldid")).keyword(this.a.getQueryParameter("keyword")).start();
    }
}

