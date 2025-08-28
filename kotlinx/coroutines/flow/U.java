package kotlinx.coroutines.flow;

import U7.p;
import kotlin.L;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.jvm.internal.Ref.BooleanRef;

public final class u implements h {
    public final h b;
    public final p c;

    public u(h h0, p p0) {
        this.b = h0;
        this.c = p0;
        super();
    }

    @Override  // kotlinx.coroutines.flow.h
    public Object collect(i i0, d d0) {
        FlowKt__LimitKt.dropWhile.1.1 flowKt__LimitKt$dropWhile$1$10 = new FlowKt__LimitKt.dropWhile.1.1(new Ref.BooleanRef(), i0, this.c);
        Object object0 = this.b.collect(flowKt__LimitKt$dropWhile$1$10, d0);
        return object0 == a.getCOROUTINE_SUSPENDED() ? object0 : L.INSTANCE;
    }
}

