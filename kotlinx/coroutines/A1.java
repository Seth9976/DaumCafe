package kotlinx.coroutines;

import G8.a;
import U7.p;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.m;

public final class a1 extends c0 {
    public final d e;

    public a1(m m0, p p0) {
        super(m0, false);
        this.e = IntrinsicsKt__IntrinsicsJvmKt.createCoroutineUnintercepted(p0, this, this);
    }

    @Override  // kotlinx.coroutines.JobSupport
    public final void w() {
        a.startCoroutineCancellable(this.e, this);
    }
}

