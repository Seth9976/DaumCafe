package androidx.compose.ui.graphics;

import android.view.View;

public final class i {
    public static final i INSTANCE;

    static {
        i.INSTANCE = new i();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public static final long getUniqueDrawingId(View view0) {
        return view0.getUniqueDrawingId();
    }
}

