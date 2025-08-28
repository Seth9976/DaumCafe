package kotlinx.coroutines.flow.internal;

import U7.q;
import kotlin.L;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlinx.coroutines.flow.h;
import kotlinx.coroutines.flow.i;

public final class m implements h {
    public final q b;

    public m(q q0) {
        this.b = q0;
        super();
    }

    @Override  // kotlinx.coroutines.flow.h
    public Object collect(i i0, d d0) {
        Object object0 = FlowCoroutineKt.flowScope(new kotlinx.coroutines.flow.internal.FlowCoroutineKt.scopedFlow.1.1(this.b, i0, null), d0);
        return object0 == a.getCOROUTINE_SUSPENDED() ? object0 : L.INSTANCE;
    }
}

