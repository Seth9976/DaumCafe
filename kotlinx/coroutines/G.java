package kotlinx.coroutines;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.a;

public final class g {
    public final b0[] a;
    public static final AtomicIntegerFieldUpdater b;
    private volatile int notCompletedCount$volatile;

    static {
        g.b = AtomicIntegerFieldUpdater.newUpdater(g.class, "notCompletedCount$volatile");
    }

    public g(b0[] arr_b0) {
        super();
        this.a = arr_b0;
        this.notCompletedCount$volatile = arr_b0.length;
    }

    public static final AtomicIntegerFieldUpdater access$getNotCompletedCount$volatile$FU() {
        return g.b;
    }

    public final Object await(d d0) {
        s s0 = new s(IntrinsicsKt__IntrinsicsJvmKt.intercepted(d0), 1);
        s0.initCancellability();
        b0[] arr_b0 = this.a;
        e[] arr_e = new e[arr_b0.length];
        for(int v1 = 0; v1 < arr_b0.length; ++v1) {
            b0 b00 = this.a[v1];
            b00.start();
            e e0 = new e(this, s0);
            e0.setHandle(JobKt__JobKt.invokeOnCompletion$default(b00, false, false, e0, 3, null));
            arr_e[v1] = e0;
        }
        f f0 = new f(this, arr_e);
        for(int v = 0; v < arr_b0.length; ++v) {
            arr_e[v].setDisposer(f0);
        }
        if(s0.isCompleted()) {
            f0.disposeAll();
        }
        else {
            u.invokeOnCancellation(s0, f0);
        }
        Object object0 = s0.getResult();
        if(object0 == a.getCOROUTINE_SUSPENDED()) {
            O7.f.probeCoroutineSuspended(d0);
        }
        return object0;
    }
}

