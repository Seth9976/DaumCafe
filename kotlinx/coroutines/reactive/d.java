package kotlinx.coroutines.reactive;

import kotlin.L;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.a;
import kotlinx.coroutines.Q0;
import kotlinx.coroutines.flow.i;
import kotlinx.coroutines.s;

public final class d implements i {
    public final f b;

    public d(f f0) {
        super();
        this.b = f0;
    }

    @Override  // kotlinx.coroutines.flow.i
    public final Object emit(Object object0, kotlin.coroutines.d d0) {
        f f0 = this.b;
        f0.subscriber.onNext(object0);
        if(f.access$getRequested$volatile$FU().decrementAndGet(f0) <= 0L) {
            s s0 = new s(IntrinsicsKt__IntrinsicsJvmKt.intercepted(d0), 1);
            s0.initCancellability();
            f.access$getProducer$volatile$FU().set(f0, s0);
            Object object1 = s0.getResult();
            if(object1 == a.getCOROUTINE_SUSPENDED()) {
                O7.f.probeCoroutineSuspended(d0);
            }
            return object1 == a.getCOROUTINE_SUSPENDED() ? object1 : L.INSTANCE;
        }
        Q0.ensureActive(f0.getCoroutineContext());
        return L.INSTANCE;
    }
}

