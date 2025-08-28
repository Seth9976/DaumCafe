package androidx.glance.appwidget.action;

import android.content.ComponentName;

public final class u implements s {
    public static final int $stable = 8;
    public final ComponentName a;
    public final boolean b;

    public u(ComponentName componentName0, boolean z) {
        super();
        this.a = componentName0;
        this.b = z;
    }

    public final ComponentName getComponentName() {
        return this.a;
    }

    @Override  // androidx.glance.appwidget.action.s
    public boolean isForegroundService() {
        return this.b;
    }
}

