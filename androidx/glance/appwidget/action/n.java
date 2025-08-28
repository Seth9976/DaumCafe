package androidx.glance.appwidget.action;

import android.content.ComponentName;
import kotlin.jvm.internal.s;

public final class n implements m {
    public static final int $stable = 8;
    public final String a;
    public final ComponentName b;

    public n(String s, ComponentName componentName0) {
        super();
        this.a = s;
        this.b = componentName0;
    }

    public n(String s, ComponentName componentName0, int v, s s1) {
        if((v & 2) != 0) {
            componentName0 = null;
        }
        this(s, componentName0);
    }

    public final String getAction() {
        return this.a;
    }

    public final ComponentName getComponentName() {
        return this.b;
    }
}

