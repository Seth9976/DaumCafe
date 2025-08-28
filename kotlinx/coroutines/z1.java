package kotlinx.coroutines;

import kotlin.coroutines.m;

public final class z1 extends L {
    public static final z1 INSTANCE;

    static {
        z1.INSTANCE = new z1();  // 初始化器: Lkotlinx/coroutines/L;-><init>()V
    }

    @Override  // kotlinx.coroutines.L
    public void dispatch(m m0, Runnable runnable0) {
        E1 e10 = (E1)m0.get(E1.Key);
        if(e10 == null) {
            throw new UnsupportedOperationException("Dispatchers.Unconfined.dispatch function can only be used by the yield function. If you wrap Unconfined dispatcher in your code, make sure you properly delegate isDispatchNeeded and dispatch calls.");
        }
        e10.dispatcherWasUnconfined = true;
    }

    @Override  // kotlinx.coroutines.L
    public boolean isDispatchNeeded(m m0) {
        return false;
    }

    @Override  // kotlinx.coroutines.L
    public L limitedParallelism(int v) {
        throw new UnsupportedOperationException("limitedParallelism is not supported for Dispatchers.Unconfined");
    }

    @Override  // kotlinx.coroutines.L
    public String toString() {
        return "Dispatchers.Unconfined";
    }
}

