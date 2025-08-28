package androidx.compose.ui.platform;

import android.content.Context;
import android.graphics.Typeface;

public final class e0 {
    public static final e0 INSTANCE;

    static {
        e0.INSTANCE = new e0();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public final Typeface create(Context context0, int v) {
        return context0.getResources().getFont(v);
    }
}

