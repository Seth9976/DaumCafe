package androidx.glance.appwidget.action;

import android.content.Intent;

public final class v implements s {
    public static final int $stable = 8;
    public final Intent a;
    public final boolean b;

    public v(Intent intent0, boolean z) {
        super();
        this.a = intent0;
        this.b = z;
    }

    public final Intent getIntent() {
        return this.a;
    }

    @Override  // androidx.glance.appwidget.action.s
    public boolean isForegroundService() {
        return this.b;
    }
}

