package kotlinx.coroutines.flow;

import U7.a;
import U7.l;
import U7.p;
import Z7.q;
import Z7.v;
import java.util.Iterator;
import kotlin.sequences.t;

public abstract class m {
    public static final h asFlow(a a0) {
        return new k(a0);
    }

    public static final h asFlow(l l0) {
        return new FlowKt__BuildersKt.asFlow..inlined.unsafeFlow.2(l0);
    }

    public static final h asFlow(q q0) {
        return new FlowKt__BuildersKt.asFlow..inlined.unsafeFlow.9(q0);
    }

    public static final h asFlow(v v0) {
        return new FlowKt__BuildersKt.asFlow..inlined.unsafeFlow.10(v0);
    }

    public static final h asFlow(Iterable iterable0) {
        return new FlowKt__BuildersKt.asFlow..inlined.unsafeFlow.3(iterable0);
    }

    public static final h asFlow(Iterator iterator0) {
        return new FlowKt__BuildersKt.asFlow..inlined.unsafeFlow.4(iterator0);
    }

    public static final h asFlow(t t0) {
        return new FlowKt__BuildersKt.asFlow..inlined.unsafeFlow.5(t0);
    }

    public static final h asFlow(int[] arr_v) {
        return new FlowKt__BuildersKt.asFlow..inlined.unsafeFlow.7(arr_v);
    }

    public static final h asFlow(long[] arr_v) {
        return new FlowKt__BuildersKt.asFlow..inlined.unsafeFlow.8(arr_v);
    }

    public static final h asFlow(Object[] arr_object) {
        return new FlowKt__BuildersKt.asFlow..inlined.unsafeFlow.6(arr_object);
    }

    public static final h callbackFlow(p p0) {
        return new kotlinx.coroutines.flow.a(p0, null, 0, null, 14, null);
    }

    public static final h channelFlow(p p0) {
        return new e(p0, null, 0, null, 14, null);
    }

    public static final h emptyFlow() {
        return g.INSTANCE;
    }

    public static final h flow(p p0) {
        return new T(p0);
    }

    public static final h flowOf(Object object0) {
        return new kotlinx.coroutines.flow.l(object0);
    }

    public static final h flowOf(Object[] arr_object) {
        return new FlowKt__BuildersKt.flowOf..inlined.unsafeFlow.1(arr_object);
    }
}

