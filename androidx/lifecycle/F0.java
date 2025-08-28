package androidx.lifecycle;

import android.app.Activity;
import android.os.Build.VERSION;
import android.os.Bundle;
import kotlin.jvm.internal.A;

public final class f0 extends m {
    public f0(h0 h00) {
        h0.this = h00;
        super();
    }

    @Override  // androidx.lifecycle.m
    public void onActivityCreated(Activity activity0, Bundle bundle0) {
        A.checkNotNullParameter(activity0, "activity");
        if(Build.VERSION.SDK_INT < 29) {
            n0.Companion.get(activity0).setProcessListener(h0.access$getInitializationListener$p(h0.this));
        }
    }

    @Override  // androidx.lifecycle.m
    public void onActivityPaused(Activity activity0) {
        A.checkNotNullParameter(activity0, "activity");
        h0.this.activityPaused$lifecycle_process_release();
    }

    @Override  // android.app.Application$ActivityLifecycleCallbacks
    public void onActivityPreCreated(Activity activity0, Bundle bundle0) {
        A.checkNotNullParameter(activity0, "activity");
        c0.registerActivityLifecycleCallbacks(activity0, new e0(h0.this));
    }

    @Override  // androidx.lifecycle.m
    public void onActivityStopped(Activity activity0) {
        A.checkNotNullParameter(activity0, "activity");
        h0.this.activityStopped$lifecycle_process_release();
    }
}

