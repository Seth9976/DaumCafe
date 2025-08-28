package androidx.lifecycle;

import android.app.Activity;
import kotlin.jvm.internal.A;

public final class e0 extends m {
    public e0(h0 h00) {
        h0.this = h00;
        super();
    }

    @Override  // android.app.Application$ActivityLifecycleCallbacks
    public void onActivityPostResumed(Activity activity0) {
        A.checkNotNullParameter(activity0, "activity");
        h0.this.activityResumed$lifecycle_process_release();
    }

    @Override  // android.app.Application$ActivityLifecycleCallbacks
    public void onActivityPostStarted(Activity activity0) {
        A.checkNotNullParameter(activity0, "activity");
        h0.this.activityStarted$lifecycle_process_release();
    }
}

