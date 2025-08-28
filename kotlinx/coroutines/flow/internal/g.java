package kotlinx.coroutines.flow.internal;

import kotlin.L;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.m;
import kotlin.jvm.internal.s;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.flow.h;
import kotlinx.coroutines.flow.i;

public final class g extends f {
    public g(h h0, m m0, int v, BufferOverflow bufferOverflow0) {
        super(h0, m0, v, bufferOverflow0);
    }

    public g(h h0, m m0, int v, BufferOverflow bufferOverflow0, int v1, s s0) {
        if((v1 & 2) != 0) {
            m0 = EmptyCoroutineContext.INSTANCE;
        }
        if((v1 & 4) != 0) {
            v = -3;
        }
        if((v1 & 8) != 0) {
            bufferOverflow0 = BufferOverflow.SUSPEND;
        }
        this(h0, m0, v, bufferOverflow0);
    }

    @Override  // kotlinx.coroutines.flow.internal.ChannelFlow
    public final ChannelFlow c(m m0, int v, BufferOverflow bufferOverflow0) {
        return new g(this.b, m0, v, bufferOverflow0);
    }

    @Override  // kotlinx.coroutines.flow.internal.f
    public final Object d(i i0, d d0) {
        Object object0 = this.b.collect(i0, d0);
        return object0 == a.getCOROUTINE_SUSPENDED() ? object0 : L.INSTANCE;
    }

    @Override  // kotlinx.coroutines.flow.internal.ChannelFlow
    public h dropChannelOperators() {
        return this.b;
    }
}

