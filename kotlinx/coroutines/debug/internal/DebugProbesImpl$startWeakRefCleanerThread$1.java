package kotlinx.coroutines.debug.internal;

import U7.a;
import kotlin.L;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001A\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lkotlin/L;", "invoke", "()V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
final class DebugProbesImpl.startWeakRefCleanerThread.1 extends Lambda implements a {
    public static final DebugProbesImpl.startWeakRefCleanerThread.1 INSTANCE;

    static {
        DebugProbesImpl.startWeakRefCleanerThread.1.INSTANCE = new DebugProbesImpl.startWeakRefCleanerThread.1();
    }

    public DebugProbesImpl.startWeakRefCleanerThread.1() {
        super(0);
    }

    @Override  // U7.a
    public Object invoke() {
        this.invoke();
        return L.INSTANCE;
    }

    public final void invoke() {
        DebugProbesImpl.access$getCallerInfoCache$p().runWeakRefQueueCleaningLoopUntilInterrupted();
    }
}

