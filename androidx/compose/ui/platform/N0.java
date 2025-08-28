package androidx.compose.ui.platform;

import android.view.ViewConfiguration;

public final class n0 {
    public static final n0 INSTANCE;

    static {
        n0.INSTANCE = new n0();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public final float getScaledHandwritingGestureLineMargin(ViewConfiguration viewConfiguration0) {
        return (float)viewConfiguration0.getScaledHandwritingGestureLineMargin();
    }

    public final float getScaledHandwritingSlop(ViewConfiguration viewConfiguration0) {
        return (float)viewConfiguration0.getScaledHandwritingSlop();
    }
}

