package androidx.compose.ui.graphics.layer;

import android.graphics.Canvas;
import android.view.Surface;

public final class x {
    public static final x INSTANCE;

    static {
        x.INSTANCE = new x();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public final Canvas lockHardwareCanvas(Surface surface0) {
        return surface0.lockHardwareCanvas();
    }
}

