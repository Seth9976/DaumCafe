package kotlinx.coroutines.flow;

import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.m;
import kotlin.f;
import kotlin.jvm.internal.A;
import kotlinx.coroutines.N0;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.flow.internal.g;
import kotlinx.coroutines.flow.internal.o;
import kotlinx.coroutines.flow.internal.p;

public abstract class q {
    @f
    public static final h buffer(h h0, int v) {
        return q.buffer$default(h0, v, null, 2, null);
    }

    public static final h buffer(h h0, int v, BufferOverflow bufferOverflow0) {
        if(v < 0 && (v != -2 && v != -1)) {
            throw new IllegalArgumentException(("Buffer size should be non-negative, BUFFERED, or CONFLATED, but was " + v).toString());
        }
        if(v == -1 && bufferOverflow0 != BufferOverflow.SUSPEND) {
            throw new IllegalArgumentException("CONFLATED capacity cannot be used with non-default onBufferOverflow");
        }
        if(v == -1) {
            bufferOverflow0 = BufferOverflow.DROP_OLDEST;
            v = 0;
        }
        return h0 instanceof p ? o.fuse$default(((p)h0), null, v, bufferOverflow0, 1, null) : new g(h0, null, v, bufferOverflow0, 2, null);
    }

    public static h buffer$default(h h0, int v, int v1, Object object0) {
        if((v1 & 1) != 0) {
            v = -2;
        }
        return q.buffer(h0, v);
    }

    public static h buffer$default(h h0, int v, BufferOverflow bufferOverflow0, int v1, Object object0) {
        if((v1 & 1) != 0) {
            v = -2;
        }
        if((v1 & 2) != 0) {
            bufferOverflow0 = BufferOverflow.SUSPEND;
        }
        return j.buffer(h0, v, bufferOverflow0);
    }

    public static final h cancellable(h h0) {
        return !(h0 instanceof b) ? new c(h0) : h0;
    }

    public static final h conflate(h h0) {
        return q.buffer$default(h0, -1, null, 2, null);
    }

    public static final h flowOn(h h0, m m0) {
        if(m0.get(N0.Key) != null) {
            throw new IllegalArgumentException(("Flow context cannot contain job in it. Had " + m0).toString());
        }
        if(!A.areEqual(m0, EmptyCoroutineContext.INSTANCE)) {
            return h0 instanceof p ? o.fuse$default(((p)h0), m0, 0, null, 6, null) : new g(h0, m0, 0, null, 12, null);
        }
        return h0;
    }
}

