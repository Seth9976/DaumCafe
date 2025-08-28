package androidx.work.impl;

import android.os.Handler;
import android.os.Looper;
import androidx.core.os.m;
import androidx.work.O;

public final class e implements O {
    public final Handler a;

    public e() {
        super();
        this.a = m.createAsync(Looper.getMainLooper());
    }

    @Override  // androidx.work.O
    public void cancel(Runnable runnable0) {
        this.a.removeCallbacks(runnable0);
    }

    public Handler getHandler() {
        return this.a;
    }

    @Override  // androidx.work.O
    public void scheduleWithDelay(long v, Runnable runnable0) {
        this.a.postDelayed(runnable0, v);
    }
}

