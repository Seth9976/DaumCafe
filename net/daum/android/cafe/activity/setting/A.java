package net.daum.android.cafe.activity.setting;

import U7.l;
import kotlin.L;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.util.PushManager;
import net.daum.android.cafe.util.setting.SettingManager;

public final class a implements l {
    public final int b;

    public a(int v) {
        this.b = v;
        super();
    }

    @Override  // U7.l
    public final Object invoke(Object object0) {
        switch(this.b) {
            case 0: {
                SettingManager.setAllowPreviewSetting(((Boolean)object0).booleanValue());
                return L.INSTANCE;
            }
            case 1: {
                SettingManager.setHideNoticeSetting(!((Boolean)object0).booleanValue());
                return L.INSTANCE;
            }
            case 2: {
                SettingManager.setReadRolecodeSetting(((Boolean)object0).booleanValue());
                return L.INSTANCE;
            }
            case 3: {
                SettingManager.setHideRecentBoardSetting(((Boolean)object0).booleanValue());
                return L.INSTANCE;
            }
            case 4: {
                SettingManager.setUseMockServerDummyData(((Boolean)object0).booleanValue());
                return L.INSTANCE;
            }
            case 5: {
                SettingManager.setUseHistory(((Boolean)object0).booleanValue());
                return L.INSTANCE;
            }
            case 6: {
                ((Boolean)object0).booleanValue();
                return L.INSTANCE;
            }
            case 7: {
                A.checkNotNullParameter(((String)object0), "it");
                try {
                    PushManager.deleteFirebaseToken$default(PushManager.INSTANCE, null, null, 3, null);
                    Thread.sleep(2000L);
                }
                catch(InterruptedException unused_ex) {
                }
                return "";
            }
            case 8: {
                SettingManager.setOriginalImageSetting(((Boolean)object0).booleanValue());
                return L.INSTANCE;
            }
            case 9: {
                SettingManager.setWriteScrapSetting(((Boolean)object0).booleanValue());
                return L.INSTANCE;
            }
            default: {
                SettingManager.setWriteCopySetting(((Boolean)object0).booleanValue());
                return L.INSTANCE;
            }
        }
    }
}

