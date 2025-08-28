package kotlinx.coroutines.flow;

import U7.l;
import kotlin.coroutines.m;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.flow.internal.s;
import kotlinx.coroutines.internal.N;

public abstract class f0 {
    public static final N a;
    public static final N b;

    static {
        f0.a = new N("NONE");
        f0.b = new N("PENDING");
    }

    public static final P MutableStateFlow(Object object0) {
        if(object0 == null) {
            object0 = s.NULL;
        }
        return new StateFlowImpl(object0);
    }

    public static final h fuseStateFlow(e0 e00, m m0, int v, BufferOverflow bufferOverflow0) {
        return (v >= 0 && v < 2 || v == -2) && bufferOverflow0 == BufferOverflow.DROP_OLDEST ? e00 : Y.fuseSharedFlow(e00, m0, v, bufferOverflow0);
    }

    public static final Object getAndUpdate(P p0, l l0) {
        Object object0;
        do {
            object0 = ((StateFlowImpl)p0).getValue();
        }
        while(!((StateFlowImpl)p0).compareAndSet(object0, l0.invoke(object0)));
        return object0;
    }

    public static final void update(P p0, l l0) {
        do {
            Object object0 = ((StateFlowImpl)p0).getValue();
        }
        while(!((StateFlowImpl)p0).compareAndSet(object0, l0.invoke(object0)));
    }

    public static final Object updateAndGet(P p0, l l0) {
        Object object1;
        do {
            Object object0 = ((StateFlowImpl)p0).getValue();
            object1 = l0.invoke(object0);
        }
        while(!((StateFlowImpl)p0).compareAndSet(object0, object1));
        return object1;
    }
}

