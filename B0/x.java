package b0;

import android.text.StaticLayout.Builder;

public final class x {
    public static final x INSTANCE;

    static {
        x.INSTANCE = new x();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public static final void setUseLineSpacingFromFallbacks(StaticLayout.Builder staticLayout$Builder0, boolean z) {
        staticLayout$Builder0.setUseLineSpacingFromFallbacks(z);
    }
}

