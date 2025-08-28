package t4;

import android.annotation.TargetApi;
import android.app.Activity;
import android.app.ActivityManager.RunningAppProcessInfo;
import android.app.ActivityManager;
import android.app.Application.ActivityLifecycleCallbacks;
import android.app.Application;
import android.content.ComponentCallbacks2;
import android.content.res.Configuration;
import android.os.Bundle;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicBoolean;

public final class d implements Application.ActivityLifecycleCallbacks, ComponentCallbacks2 {
    public final AtomicBoolean b;
    public final AtomicBoolean c;
    public final ArrayList d;
    public boolean e;
    public static final d f;

    static {
        d.f = new d();
    }

    public d() {
        super();
        this.b = new AtomicBoolean();
        this.c = new AtomicBoolean();
        this.d = new ArrayList();
        this.e = false;
    }

    public final void a(boolean z) {
        d d0 = d.f;
        __monitor_enter(d0);
        try {
            for(Object object0: this.d) {
                ((c)object0).onBackgroundStateChanged(z);
            }
        }
        catch(Throwable throwable0) {
            __monitor_exit(d0);
            throw throwable0;
        }
        __monitor_exit(d0);
    }

    public void addListener(c c0) {
        d d0 = d.f;
        __monitor_enter(d0);
        try {
            this.d.add(c0);
        }
        catch(Throwable throwable0) {
            __monitor_exit(d0);
            throw throwable0;
        }
        __monitor_exit(d0);
    }

    public static d getInstance() {
        return d.f;
    }

    public static void initialize(Application application0) {
        d d0 = d.f;
        __monitor_enter(d0);
        try {
            if(!d0.e) {
                application0.registerActivityLifecycleCallbacks(d0);
                application0.registerComponentCallbacks(d0);
                d0.e = true;
            }
        }
        catch(Throwable throwable0) {
            __monitor_exit(d0);
            throw throwable0;
        }
        __monitor_exit(d0);
    }

    public boolean isInBackground() {
        return this.b.get();
    }

    @Override  // android.app.Application$ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity0, Bundle bundle0) {
        boolean z = this.b.compareAndSet(true, false);
        this.c.set(true);
        if(z) {
            this.a(false);
        }
    }

    @Override  // android.app.Application$ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity0) {
    }

    @Override  // android.app.Application$ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity0) {
    }

    @Override  // android.app.Application$ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity0) {
        boolean z = this.b.compareAndSet(true, false);
        this.c.set(true);
        if(z) {
            this.a(false);
        }
    }

    @Override  // android.app.Application$ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity0, Bundle bundle0) {
    }

    @Override  // android.app.Application$ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity0) {
    }

    @Override  // android.app.Application$ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity0) {
    }

    @Override  // android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration0) {
    }

    @Override  // android.content.ComponentCallbacks
    public final void onLowMemory() {
    }

    @Override  // android.content.ComponentCallbacks2
    public final void onTrimMemory(int v) {
        if(v == 20 && this.b.compareAndSet(false, true)) {
            this.c.set(true);
            this.a(true);
        }
    }

    @TargetApi(16)
    public boolean readCurrentStateIfPossible(boolean z) {
        AtomicBoolean atomicBoolean0 = this.c;
        if(!atomicBoolean0.get()) {
            ActivityManager.RunningAppProcessInfo activityManager$RunningAppProcessInfo0 = new ActivityManager.RunningAppProcessInfo();
            ActivityManager.getMyMemoryState(activityManager$RunningAppProcessInfo0);
            if(!atomicBoolean0.getAndSet(true) && activityManager$RunningAppProcessInfo0.importance > 100) {
                this.b.set(true);
            }
        }
        return this.isInBackground();
    }
}

