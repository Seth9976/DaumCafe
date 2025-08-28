package net.daum.android.cafe;

import android.app.Activity;
import android.app.Application.ActivityLifecycleCallbacks;
import android.os.Bundle;

public class d implements Application.ActivityLifecycleCallbacks {
    public int b;
    public AppStatus c;
    public int d;

    public d() {
        super();
        this.b = 0;
        this.c = AppStatus.BACKGROUND;
        this.d = 0;
    }

    public boolean isFirstActivityCreated() {
        return this.d == 1;
    }

    public boolean isFirstActivityStarted() {
        return this.b == 1;
    }

    public boolean isReturnedToForeground() {
        return this.c == AppStatus.RETURNED_TO_FOREGROUND;
    }

    @Override  // android.app.Application$ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity0, Bundle bundle0) {
        ++this.d;
    }

    @Override  // android.app.Application$ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity activity0) {
        --this.d;
    }

    @Override  // android.app.Application$ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity0) {
    }

    @Override  // android.app.Application$ActivityLifecycleCallbacks
    public void onActivityResumed(Activity activity0) {
    }

    @Override  // android.app.Application$ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(Activity activity0, Bundle bundle0) {
    }

    @Override  // android.app.Application$ActivityLifecycleCallbacks
    public void onActivityStarted(Activity activity0) {
        int v = this.b + 1;
        this.b = v;
        if(v == 1) {
            this.c = AppStatus.RETURNED_TO_FOREGROUND;
            return;
        }
        if(v > 1) {
            this.c = AppStatus.FOREGROUND;
        }
    }

    @Override  // android.app.Application$ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity0) {
        int v = this.b - 1;
        this.b = v;
        if(v == 0) {
            this.c = AppStatus.BACKGROUND;
        }
    }
}

