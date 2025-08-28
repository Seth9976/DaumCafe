package ja;

import android.content.Context;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.util.setting.SettingManager;
import v.E;

public abstract class c {
    public static final boolean isAvailableFingerPrint(Context context0) {
        A.checkNotNullParameter(context0, "context");
        return SettingManager.isLockScreenUseFingerPrint() && E.from(context0).canAuthenticate(15) == 0;
    }

    public static final boolean isFirstFingerprintAuth(Context context0) {
        A.checkNotNullParameter(context0, "context");
        return !SettingManager.isLockScreenUseFingerPrint() && SettingManager.isFirstFingerprintAuth() && E.from(context0).canAuthenticate(15) == 0;
    }
}

