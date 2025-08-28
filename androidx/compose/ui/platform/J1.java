package androidx.compose.ui.platform;

import android.view.View;

public final class j1 {
    public static final j1 INSTANCE;

    static {
        j1.INSTANCE = new j1();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public static final long getUniqueDrawingId(View view0) {
        return view0.getUniqueDrawingId();
    }
}

