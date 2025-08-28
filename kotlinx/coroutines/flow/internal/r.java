package kotlinx.coroutines.flow.internal;

import kotlin.L;
import kotlin.coroutines.d;
import kotlinx.coroutines.flow.i;

public final class r implements i {
    public static final r INSTANCE;

    static {
        r.INSTANCE = new r();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    @Override  // kotlinx.coroutines.flow.i
    public Object emit(Object object0, d d0) {
        return L.INSTANCE;
    }
}

