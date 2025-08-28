package ia;

import android.app.Activity;
import android.app.Application.ActivityLifecycleCallbacks;
import android.os.Bundle;
import com.kakao.kphotopicker.PhotoPickerActivity;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.activity.lock.LockScreenActivity;
import net.daum.android.cafe.activity.lock.LockScreenManager.LockScreenShowFlag;

public final class j implements Application.ActivityLifecycleCallbacks {
    @Override  // android.app.Application$ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity0, Bundle bundle0) {
        A.checkNotNullParameter(activity0, "activity");
    }

    @Override  // android.app.Application$ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity activity0) {
        A.checkNotNullParameter(activity0, "activity");
    }

    @Override  // android.app.Application$ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity0) {
        A.checkNotNullParameter(activity0, "activity");
    }

    @Override  // android.app.Application$ActivityLifecycleCallbacks
    public void onActivityResumed(Activity activity0) {
        A.checkNotNullParameter(activity0, "activity");
    }

    @Override  // android.app.Application$ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(Activity activity0, Bundle bundle0) {
        A.checkNotNullParameter(activity0, "activity");
        A.checkNotNullParameter(bundle0, "outState");
    }

    @Override  // android.app.Application$ActivityLifecycleCallbacks
    public void onActivityStarted(Activity activity0) {
        A.checkNotNullParameter(activity0, "activity");
        if(k.access$getLockScreenShowFlag$p() == LockScreenManager.LockScreenShowFlag.SHOW_ON_START_ACTIVITY && !(activity0 instanceof LockScreenActivity)) {
            k.INSTANCE.checkAndShowLockScreen(activity0);
            k.access$clearShowLockScreenFlag(k.INSTANCE);
        }
    }

    @Override  // android.app.Application$ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity0) {
        A.checkNotNullParameter(activity0, "activity");
        if(activity0 instanceof PhotoPickerActivity) {
            k.INSTANCE.skipLockScreenOnce();
        }
    }
}

