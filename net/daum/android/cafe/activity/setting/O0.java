package net.daum.android.cafe.activity.setting;

import U7.l;
import kotlin.L;
import net.daum.android.cafe.util.AppStateSender;
import net.daum.android.cafe.util.setting.SettingManager;

public final class o0 implements l {
    public final int b;
    public final t0 c;

    public o0(t0 t00, int v) {
        this.b = v;
        this.c = t00;
        super();
    }

    @Override  // U7.l
    public final Object invoke(Object object0) {
        t0 t00 = this.c;
        boolean z = ((Boolean)object0).booleanValue();
        switch(this.b) {
            case 0: {
                SettingManager.setSlideArticleSetting(z);
                t00.getClass();
                AppStateSender.INSTANCE.sendSettingChangeLog("pager", z);
                return L.INSTANCE;
            }
            case 1: {
                SettingManager.setReduceTitleSizeSetting(z);
                t00.getClass();
                AppStateSender.INSTANCE.sendSettingChangeLog("reduceTitle", z);
                return L.INSTANCE;
            }
            case 2: {
                SettingManager.setBoldFontSetting(z);
                t00.getClass();
                AppStateSender.INSTANCE.sendSettingChangeLog("bold", z);
                return L.INSTANCE;
            }
            default: {
                SettingManager.setContentOnlySetting(z);
                t00.getClass();
                AppStateSender.INSTANCE.sendSettingChangeLog("contentOnly", z);
                return L.INSTANCE;
            }
        }
    }
}

