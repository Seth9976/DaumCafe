package kotlinx.coroutines.sync;

import U7.p;
import kotlin.Metadata;
import kotlin.jvm.internal.FunctionReferenceImpl;

@Metadata(k = 3, mv = {1, 9, 0}, xi = 0x30)
final class SemaphoreImpl.tryResumeNextFromQueue.createNewSegment.1 extends FunctionReferenceImpl implements p {
    public static final SemaphoreImpl.tryResumeNextFromQueue.createNewSegment.1 INSTANCE;

    static {
        SemaphoreImpl.tryResumeNextFromQueue.createNewSegment.1.INSTANCE = new SemaphoreImpl.tryResumeNextFromQueue.createNewSegment.1();
    }

    public SemaphoreImpl.tryResumeNextFromQueue.createNewSegment.1() {
        super(2, SemaphoreKt.class, "createSegment", "createSegment(JLkotlinx/coroutines/sync/SemaphoreSegment;)Lkotlinx/coroutines/sync/SemaphoreSegment;", 1);
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        return this.invoke(((Number)object0).longValue(), ((e)object1));
    }

    public final e invoke(long v, e e0) {
        return SemaphoreKt.access$createSegment(v, e0);
    }
}

