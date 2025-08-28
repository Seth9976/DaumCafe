package androidx.glance.appwidget;

import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.Z0;

public abstract class v {
    public static final Z0 a;

    static {
        v.a = CompositionLocalKt.compositionLocalOf$default(null, CompositionLocalsKt.LocalAppWidgetOptions.1.INSTANCE, 1, null);
    }

    public static final Z0 getLocalAppWidgetOptions() {
        return v.a;
    }
}

