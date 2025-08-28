package kotlin.reflect.jvm.internal.impl.types;

import java.util.List;
import kotlin.collections.f0;
import kotlin.jvm.internal.A;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.i;
import kotlin.reflect.jvm.internal.impl.descriptors.m;

public final class q implements k0 {
    public static final q INSTANCE;

    static {
        q.INSTANCE = new q();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    @Override  // kotlin.reflect.jvm.internal.impl.types.k0
    public m0 toAttributes(i i0, x0 x00, m m0) {
        A.checkNotNullParameter(i0, "annotations");
        if(i0.isEmpty()) {
            return m0.Companion.getEmpty();
        }
        List list0 = f0.listOf(new l(i0));
        return m0.Companion.create(list0);
    }
}

