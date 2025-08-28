package Tc;

import java.util.List;
import kotlin.jvm.internal.A;

public final class p {
    public static final p a;

    static {
        p.a = new p();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public final q from(List list0, boolean z) {
        A.checkNotNullParameter(list0, "items");
        return new o(z, list0);
    }
}

