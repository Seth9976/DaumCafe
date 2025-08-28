package kotlinx.coroutines.flow.internal;

import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.d;
import kotlin.coroutines.m;

public final class q implements d {
    public static final q INSTANCE;
    public static final EmptyCoroutineContext b;

    static {
        q.INSTANCE = new q();  // 初始化器: Ljava/lang/Object;-><init>()V
        q.b = EmptyCoroutineContext.INSTANCE;
    }

    @Override  // kotlin.coroutines.d
    public m getContext() {
        return q.b;
    }

    @Override  // kotlin.coroutines.d
    public void resumeWith(Object object0) {
    }
}

