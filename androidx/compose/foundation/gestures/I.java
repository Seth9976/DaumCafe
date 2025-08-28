package androidx.compose.foundation.gestures;

import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.Z0;

public abstract class i {
    public static final Z0 a;
    public static final h b;

    static {
        i.a = CompositionLocalKt.compositionLocalWithComputedDefaultOf(BringIntoViewSpec_androidKt.LocalBringIntoViewSpec.1.INSTANCE);
        i.b = new h();
    }

    public static final Z0 getLocalBringIntoViewSpec() {
        return i.a;
    }

    public static void getLocalBringIntoViewSpec$annotations() {
    }

    public static final g getPivotBringIntoViewSpec() {
        return i.b;
    }

    public static void getPivotBringIntoViewSpec$annotations() {
    }
}

