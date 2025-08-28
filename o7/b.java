package O7;

import kotlin.coroutines.d;
import kotlin.coroutines.m;

public final class b implements d {
    public static final b INSTANCE;

    static {
        b.INSTANCE = new b();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    @Override  // kotlin.coroutines.d
    public m getContext() {
        throw new IllegalStateException("This continuation is already complete");
    }

    @Override  // kotlin.coroutines.d
    public void resumeWith(Object object0) {
        throw new IllegalStateException("This continuation is already complete");
    }

    @Override
    public String toString() {
        return "This continuation is already complete";
    }
}

