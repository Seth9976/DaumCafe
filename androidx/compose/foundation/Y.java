package androidx.compose.foundation;

import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.ui.draw.f;
import androidx.compose.ui.w;

public abstract class y {
    public static final float a;
    public static final w b;
    public static final w c;

    static {
        y.a = 30.0f;
        androidx.compose.foundation.w w0 = new androidx.compose.foundation.w();  // 初始化器: Ljava/lang/Object;-><init>()V
        y.b = f.clip(w.Companion, w0);
        x x0 = new x();  // 初始化器: Ljava/lang/Object;-><init>()V
        y.c = f.clip(w.Companion, x0);
    }

    public static final w clipScrollableContainer(w w0, Orientation orientation0) {
        return orientation0 == Orientation.Vertical ? w0.then(y.c) : w0.then(y.b);
    }

    public static final float getMaxSupportedElevation() {
        return y.a;
    }
}

