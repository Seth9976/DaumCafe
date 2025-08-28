package k6;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.Application.ActivityLifecycleCallbacks;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import java.util.Collections;
import java.util.Set;
import java.util.WeakHashMap;

public final class p implements Application.ActivityLifecycleCallbacks {
    public final Set b;

    public p() {
        super();
        this.b = Collections.newSetFromMap(new WeakHashMap());
    }

    @Override  // android.app.Application$ActivityLifecycleCallbacks
    @SuppressLint({"ThreadPoolCreation"})
    public void onActivityCreated(Activity activity0, Bundle bundle0) {
        Bundle bundle1;
        Intent intent0 = activity0.getIntent();
        if(intent0 != null && this.b.add(intent0)) {
            try {
                bundle1 = null;
                Bundle bundle2 = intent0.getExtras();
                if(bundle2 != null) {
                    bundle1 = bundle2.getBundle("gcm.n.analytics_data");
                }
            }
            catch(RuntimeException runtimeException0) {
                Log.w("FirebaseMessaging", "Failed trying to get analytics data from Intent extras.", runtimeException0);
            }
            if(w.shouldUploadScionMetrics(bundle1)) {
                w.logNotificationOpen(bundle1);
            }
        }
    }

    @Override  // android.app.Application$ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity activity0) {
    }

    @Override  // android.app.Application$ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity0) {
        if(activity0.isFinishing()) {
            Intent intent0 = activity0.getIntent();
            this.b.remove(intent0);
        }
    }

    @Override  // android.app.Application$ActivityLifecycleCallbacks
    public void onActivityResumed(Activity activity0) {
    }

    @Override  // android.app.Application$ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(Activity activity0, Bundle bundle0) {
    }

    @Override  // android.app.Application$ActivityLifecycleCallbacks
    public void onActivityStarted(Activity activity0) {
    }

    @Override  // android.app.Application$ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity0) {
    }
}

