package androidx.compose.ui.platform;

import android.view.ViewParent;

public final class e2 {
    public static final int $stable;
    public static final e2 INSTANCE;

    static {
        e2.INSTANCE = new e2();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public final void onDescendantInvalidated(AndroidComposeView androidComposeView0) {
        ViewParent viewParent0 = androidComposeView0.getParent();
        if(viewParent0 != null) {
            viewParent0.onDescendantInvalidated(androidComposeView0, androidComposeView0);
        }
    }
}

