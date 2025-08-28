package androidx.glance;

import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import e1.a;

public final class z {
    public static final int $stable;
    public static final z INSTANCE;

    static {
        z.INSTANCE = new z();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public final a getColors(o o0, int v) {
        return (a)((s)o0).consume(m.getLocalColors());
    }
}

