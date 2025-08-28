package kotlinx.coroutines.debug.internal;

import U7.l;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\u000E\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000B\n\u0002\b\u0003\u0010\u0005\u001A\u00020\u00022\n\u0010\u0001\u001A\u0006\u0012\u0002\b\u00030\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlinx/coroutines/debug/internal/i;", "it", "", "invoke", "(Lkotlinx/coroutines/debug/internal/i;)Ljava/lang/Boolean;", "<anonymous>"}, k = 3, mv = {1, 9, 0})
final class DebugProbesImpl.dumpCoroutinesSynchronized.2 extends Lambda implements l {
    public static final DebugProbesImpl.dumpCoroutinesSynchronized.2 INSTANCE;

    static {
        DebugProbesImpl.dumpCoroutinesSynchronized.2.INSTANCE = new DebugProbesImpl.dumpCoroutinesSynchronized.2();
    }

    public DebugProbesImpl.dumpCoroutinesSynchronized.2() {
        super(1);
    }

    public final Boolean invoke(i i0) {
        return Boolean.valueOf(!DebugProbesImpl.access$isFinished(DebugProbesImpl.INSTANCE, i0));
    }

    @Override  // U7.l
    public Object invoke(Object object0) {
        return this.invoke(((i)object0));
    }
}

