package kotlinx.coroutines.flow;

import kotlin.L;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.jvm.internal.Ref.IntRef;

public final class t implements h {
    public final h b;
    public final int c;

    public t(h h0, int v) {
        this.b = h0;
        this.c = v;
        super();
    }

    @Override  // kotlinx.coroutines.flow.h
    public Object collect(i i0, d d0) {
        FlowKt__LimitKt.drop.2.1 flowKt__LimitKt$drop$2$10 = new FlowKt__LimitKt.drop.2.1(new Ref.IntRef(), this.c, i0);
        Object object0 = this.b.collect(flowKt__LimitKt$drop$2$10, d0);
        return object0 == a.getCOROUTINE_SUSPENDED() ? object0 : L.INSTANCE;
    }
}

