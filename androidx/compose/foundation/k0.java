package androidx.compose.foundation;

import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.Z0;

public abstract class k0 {
    public static final Z0 a;

    static {
        k0.a = CompositionLocalKt.compositionLocalOf$default(null, OverscrollConfiguration_androidKt.LocalOverscrollConfiguration.1.INSTANCE, 1, null);
    }

    public static final Z0 getLocalOverscrollConfiguration() {
        return k0.a;
    }

    public static void getLocalOverscrollConfiguration$annotations() {
    }
}

