package kotlinx.coroutines.flow;

import U7.l;
import U7.p;
import kotlin.L;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.jvm.internal.Ref.ObjectRef;
import kotlinx.coroutines.flow.internal.s;

public final class f implements h {
    public final p areEquivalent;
    public final h b;
    public final l keySelector;

    public f(h h0, l l0, p p0) {
        super();
        this.b = h0;
        this.keySelector = l0;
        this.areEquivalent = p0;
    }

    @Override  // kotlinx.coroutines.flow.h
    public Object collect(i i0, d d0) {
        Ref.ObjectRef ref$ObjectRef0 = new Ref.ObjectRef();
        ref$ObjectRef0.element = s.NULL;
        DistinctFlowImpl.collect.2 distinctFlowImpl$collect$20 = new DistinctFlowImpl.collect.2(this, ref$ObjectRef0, i0);
        Object object0 = this.b.collect(distinctFlowImpl$collect$20, d0);
        return object0 == a.getCOROUTINE_SUSPENDED() ? object0 : L.INSTANCE;
    }
}

