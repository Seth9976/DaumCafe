package androidx.compose.ui.platform;

import android.content.ClipboardManager;

public final class p0 {
    public static final p0 INSTANCE;

    static {
        p0.INSTANCE = new p0();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public static final void clearPrimaryClip(ClipboardManager clipboardManager0) {
        clipboardManager0.clearPrimaryClip();
    }
}

