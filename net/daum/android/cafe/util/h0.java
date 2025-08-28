package net.daum.android.cafe.util;

import android.content.Context;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.A;
import l.C;
import net.daum.android.cafe.MainApplication;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.model.NightMode;
import net.daum.android.cafe.util.setting.SettingManager;

public final class h0 {
    public static final int $stable;
    public static final h0 INSTANCE;

    static {
        h0.INSTANCE = new h0();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public static boolean a() {
        int v = MainApplication.Companion.getInstance().getResources().getConfiguration().uiMode & 0x30;
        return v != 16 && v == 0x20;
    }

    public final String getDisplayMode() {
        switch(SettingManager.getNightMode()) {
            case 1: {
                break;
            }
            case 2: {
                return "dark";
            label_3:
                if(this.isSupportSystemNightMode()) {
                    return h0.a() ? "default_dark" : "default_light";
                }
                break;
            }
            default: {
                goto label_3;
            }
        }
        return "light";
    }

    public final String getDisplayNightMode() {
        switch(SettingManager.getNightMode()) {
            case 0: 
            case 1: {
                return "default";
            }
            default: {
                return "NA";
            }
        }
    }

    public static final List getNightModeList(Context context0) {
        if(context0 == null) {
            return kotlin.collections.h0.emptyList();
        }
        List list0 = new ArrayList();
        if(h0.INSTANCE.isSupportSystemNightMode()) {
            String s = context0.getString(Z0.system_display_mode);
            A.checkNotNullExpressionValue(s, "getString(...)");
            String s1 = context0.getString(Z0.night_mode_default_description);
            A.checkNotNullExpressionValue(s1, "getString(...)");
            list0.add(new NightMode(0, s, s1));
        }
        String s2 = context0.getString(Z0.light_mode);
        A.checkNotNullExpressionValue(s2, "getString(...)");
        list0.add(new NightMode(1, s2, ""));
        String s3 = context0.getString(Z0.dark_mode);
        A.checkNotNullExpressionValue(s3, "getString(...)");
        list0.add(new NightMode(2, s3, ""));
        return list0;
    }

    public final String getSystemMode() {
        if(this.isSupportSystemNightMode()) {
            return h0.a() ? "dark" : "light";
        }
        return "NA";
    }

    public final boolean isNightMode() {
        switch(SettingManager.getNightMode()) {
            case 1: {
                return false;
            }
            case 2: {
                return true;
            }
            default: {
                return this.isSupportSystemNightMode() && h0.a();
            }
        }
    }

    public final boolean isSupportSystemNightMode() {
        return q0.isQOrAbove();
    }

    public final void setDefaultNightMode() {
        int v = SettingManager.getNightMode();
        int v1 = 1;
        if(v != 1) {
            if(v == 2) {
                v1 = 2;
            }
            else if(this.isSupportSystemNightMode()) {
                v1 = -1;
            }
        }
        C.setDefaultNightMode(v1);
    }
}

