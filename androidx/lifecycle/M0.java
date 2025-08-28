package androidx.lifecycle;

import android.app.Activity;
import android.app.Application.ActivityLifecycleCallbacks;
import android.os.Bundle;
import kotlin.jvm.internal.A;

public final class m0 implements Application.ActivityLifecycleCallbacks {
    public static final l0 Companion;

    static {
        m0.Companion = new l0(null);
    }

    public m0() {
        super();
    }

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
    public void onActivityPostCreated(Activity activity0, Bundle bundle0) {
        A.checkNotNullParameter(activity0, "activity");
        n0.Companion.dispatch$lifecycle_runtime_release(activity0, Lifecycle.Event.ON_CREATE);
    }

    @Override  // android.app.Application$ActivityLifecycleCallbacks
    public void onActivityPostResumed(Activity activity0) {
        A.checkNotNullParameter(activity0, "activity");
        n0.Companion.dispatch$lifecycle_runtime_release(activity0, Lifecycle.Event.ON_RESUME);
    }

    @Override  // android.app.Application$ActivityLifecycleCallbacks
    public void onActivityPostStarted(Activity activity0) {
        A.checkNotNullParameter(activity0, "activity");
        n0.Companion.dispatch$lifecycle_runtime_release(activity0, Lifecycle.Event.ON_START);
    }

    @Override  // android.app.Application$ActivityLifecycleCallbacks
    public void onActivityPreDestroyed(Activity activity0) {
        A.checkNotNullParameter(activity0, "activity");
        n0.Companion.dispatch$lifecycle_runtime_release(activity0, Lifecycle.Event.ON_DESTROY);
    }

    @Override  // android.app.Application$ActivityLifecycleCallbacks
    public void onActivityPrePaused(Activity activity0) {
        A.checkNotNullParameter(activity0, "activity");
        n0.Companion.dispatch$lifecycle_runtime_release(activity0, Lifecycle.Event.ON_PAUSE);
    }

    @Override  // android.app.Application$ActivityLifecycleCallbacks
    public void onActivityPreStopped(Activity activity0) {
        A.checkNotNullParameter(activity0, "activity");
        n0.Companion.dispatch$lifecycle_runtime_release(activity0, Lifecycle.Event.ON_STOP);
    }

    @Override  // android.app.Application$ActivityLifecycleCallbacks
    public void onActivityResumed(Activity activity0) {
        A.checkNotNullParameter(activity0, "activity");
    }

    @Override  // android.app.Application$ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(Activity activity0, Bundle bundle0) {
        A.checkNotNullParameter(activity0, "activity");
        A.checkNotNullParameter(bundle0, "bundle");
    }

    @Override  // android.app.Application$ActivityLifecycleCallbacks
    public void onActivityStarted(Activity activity0) {
        A.checkNotNullParameter(activity0, "activity");
    }

    @Override  // android.app.Application$ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity0) {
        A.checkNotNullParameter(activity0, "activity");
    }

    public static final void registerIn(Activity activity0) {
        m0.Companion.registerIn(activity0);
    }
}

