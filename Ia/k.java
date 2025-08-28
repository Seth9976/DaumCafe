package ia;

import android.app.Application;
import android.content.Context;
import android.content.Intent;
import androidx.lifecycle.h0;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.activity.lock.LockScreenActivity;
import net.daum.android.cafe.activity.lock.LockScreenManager.LockScreenShowFlag;
import net.daum.android.cafe.util.setting.SettingManager;

public final class k {
    public static final int $stable;
    public static final k INSTANCE;
    public static LockScreenManager.LockScreenShowFlag a;
    public static final j b;

    static {
        k.INSTANCE = new k();  // 初始化器: Ljava/lang/Object;-><init>()V
        k.a = LockScreenManager.LockScreenShowFlag.DEFAULT;
        k.b = new j();  // 初始化器: Ljava/lang/Object;-><init>()V
        k.$stable = 8;
    }

    public static final void access$clearShowLockScreenFlag(k k0) {
        k0.getClass();
        k.a = LockScreenManager.LockScreenShowFlag.DEFAULT;
    }

    public static final LockScreenManager.LockScreenShowFlag access$getLockScreenShowFlag$p() {
        return k.a;
    }

    public final void checkAndShowLockScreen(Context context0) {
        A.checkNotNullParameter(context0, "context");
        if(!SettingManager.isLockScreenSetting()) {
            return;
        }
        if(k.a == LockScreenManager.LockScreenShowFlag.SKIP_ONCE) {
            k.a = LockScreenManager.LockScreenShowFlag.DEFAULT;
            return;
        }
        Intent intent0 = LockScreenActivity.Companion.getLockScreenIntent(context0);
        intent0.setFlags(0x10000000);
        context0.startActivity(intent0);
    }

    public final void init(Application application0) {
        A.checkNotNullParameter(application0, "application");
        h0.Companion.get().getLifecycle().addObserver(new i(application0));
        application0.registerActivityLifecycleCallbacks(k.b);
    }

    public final void setShowLockScreenOnStartActivity() {
        k.a = LockScreenManager.LockScreenShowFlag.SHOW_ON_START_ACTIVITY;
    }

    public final void skipLockScreenOnce() {
        k.a = LockScreenManager.LockScreenShowFlag.SKIP_ONCE;
    }
}

