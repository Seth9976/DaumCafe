package Tc;

import java.util.List;
import kotlin.jvm.internal.A;

public final class b {
    public static final b a;

    static {
        b.a = new b();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public final c from(List list0) {
        A.checkNotNullParameter(list0, "items");
        return new a(list0);
    }
}

