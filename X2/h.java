package X2;

import androidx.core.util.i;
import androidx.core.util.j;
import androidx.core.util.k;

public abstract class h {
    public static final a a;

    static {
        h.a = new a();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public static i simple(int v, d d0) {
        return new e(new j(v), d0, h.a);
    }

    public static i threadSafe(int v, d d0) {
        return new e(new k(v), d0, h.a);
    }

    public static i threadSafeList() {
        return h.threadSafeList(20);
    }

    public static i threadSafeList(int v) {
        return new e(new k(v), new b(), new c());  // 初始化器: Ljava/lang/Object;-><init>()V / 初始化器: Ljava/lang/Object;-><init>()V
    }
}

