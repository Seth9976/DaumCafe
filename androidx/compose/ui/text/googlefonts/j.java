package androidx.compose.ui.text.googlefonts;

import android.os.Handler;
import android.os.Looper;

public final class j {
    public static final int $stable;
    public static final j INSTANCE;

    static {
        j.INSTANCE = new j();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public final Handler createAsync(Looper looper0) {
        return Handler.createAsync(looper0);
    }
}

