package f1;

import android.content.Context;

public final class b {
    public static final b INSTANCE;

    static {
        b.INSTANCE = new b();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public final int getColor(Context context0, int v) {
        return context0.getColor(v);
    }
}

