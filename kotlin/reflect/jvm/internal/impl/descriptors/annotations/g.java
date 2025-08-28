package kotlin.reflect.jvm.internal.impl.descriptors.annotations;

import java.util.List;
import kotlin.jvm.internal.A;

public final class g {
    public static final g a;
    public static final f b;

    static {
        g.a = new g();  // 初始化器: Ljava/lang/Object;-><init>()V
        g.b = new f();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public final i create(List list0) {
        A.checkNotNullParameter(list0, "annotations");
        return list0.isEmpty() ? g.b : new j(list0);
    }

    public final i getEMPTY() {
        return g.b;
    }
}

