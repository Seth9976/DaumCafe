package androidx.compose.ui.text.googlefonts;

import android.os.Handler;
import android.os.Looper;

public final class k {
    public static final int $stable;
    public static final k INSTANCE;

    static {
        k.INSTANCE = new k();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public final Handler createAsync(Looper looper0) {
        return j.INSTANCE.createAsync(looper0);
    }
}

