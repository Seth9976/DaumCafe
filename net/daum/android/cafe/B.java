package net.daum.android.cafe;

import android.app.Activity;
import android.app.Application.ActivityLifecycleCallbacks;
import android.os.Bundle;
import kotlin.jvm.internal.A;

public final class b implements Application.ActivityLifecycleCallbacks {
    @Override  // android.app.Application$ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity0, Bundle bundle0) {
        A.checkNotNullParameter(activity0, "activity");
        if(activity0 instanceof a) {
            c.access$setCurrentActivityCallback$p(((a)activity0));
        }
    }

    @Override  // android.app.Application$ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity activity0) {
        A.checkNotNullParameter(activity0, "activity");
        if(activity0 instanceof a) {
            c.access$setCurrentActivityCallback$p(null);
        }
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
    }

    @Override  // android.app.Application$ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity0) {
        A.checkNotNullParameter(activity0, "activity");
    }
}

