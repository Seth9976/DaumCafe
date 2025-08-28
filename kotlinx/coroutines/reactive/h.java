package kotlinx.coroutines.reactive;

import java.util.ServiceLoader;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.m;
import kotlin.sequences.SequencesKt__SequencesKt;
import kotlin.sequences.SequencesKt___SequencesKt;
import kotlinx.coroutines.j0;

public abstract class h {
    public static final b[] a;

    static {
        h.a = (b[])SequencesKt___SequencesKt.toList(SequencesKt__SequencesKt.asSequence(ServiceLoader.load(b.class, b.class.getClassLoader()).iterator())).toArray(new b[0]);
    }

    public static final kotlinx.coroutines.flow.h asFlow(oe.b b0) {
        return new g(b0, null, 0, null, 14, null);
    }

    public static final oe.b asPublisher(kotlinx.coroutines.flow.h h0) {
        return h.asPublisher$default(h0, null, 1, null);
    }

    public static final oe.b asPublisher(kotlinx.coroutines.flow.h h0, m m0) {
        return new c(h0, j0.getUnconfined().plus(m0));
    }

    public static oe.b asPublisher$default(kotlinx.coroutines.flow.h h0, m m0, int v, Object object0) {
        if((v & 1) != 0) {
            m0 = EmptyCoroutineContext.INSTANCE;
        }
        return h.asPublisher(h0, m0);
    }

    public static final oe.b injectCoroutineContext(oe.b b0, m m0) {
        b[] arr_b = h.a;
        if(arr_b.length <= 0) {
            return b0;
        }
        b b1 = arr_b[0];
        throw null;
    }
}

