package kotlinx.coroutines;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.m;
import kotlinx.coroutines.internal.J;
import kotlinx.coroutines.internal.n;

public final class f0 extends J {
    private volatile int _decision$volatile;
    public static final AtomicIntegerFieldUpdater e;

    static {
        f0.e = AtomicIntegerFieldUpdater.newUpdater(f0.class, "_decision$volatile");
    }

    public f0(m m0, d d0) {
        super(m0, d0);
    }

    @Override  // kotlinx.coroutines.internal.J
    public final void a(Object object0) {
        this.b(object0);
    }

    @Override  // kotlinx.coroutines.internal.J
    public final void b(Object object0) {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater0 = f0.e;
    alab1:
        while(true) {
            switch(atomicIntegerFieldUpdater0.get(this)) {
                case 0: {
                    if(!f0.e.compareAndSet(this, 0, 2)) {
                        break;
                    }
                    break alab1;
                }
                case 1: {
                    n.resumeCancellableWith$default(IntrinsicsKt__IntrinsicsJvmKt.intercepted(this.uCont), H.recoverResult(object0, this.uCont), null, 2, null);
                    return;
                }
                default: {
                    throw new IllegalStateException("Already resumed");
                }
            }
        }
    }

    public final Object getResult$kotlinx_coroutines_core() {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater0 = f0.e;
    alab1:
        while(true) {
            switch(atomicIntegerFieldUpdater0.get(this)) {
                case 0: {
                    if(!f0.e.compareAndSet(this, 0, 1)) {
                        break;
                    }
                    break alab1;
                }
                case 2: {
                    Object object0 = Z0.unboxState(this.getState$kotlinx_coroutines_core());
                    if(object0 instanceof F) {
                        throw ((F)object0).cause;
                    }
                    return object0;
                }
                default: {
                    throw new IllegalStateException("Already suspended");
                }
            }
        }
        return a.getCOROUTINE_SUSPENDED();
    }
}

