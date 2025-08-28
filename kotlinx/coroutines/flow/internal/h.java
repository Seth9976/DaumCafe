package kotlinx.coroutines.flow.internal;

import U7.q;
import kotlin.L;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.m;
import kotlin.jvm.internal.s;
import kotlinx.coroutines.W;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.flow.i;

public final class h extends f {
    public final q c;

    public h(q q0, kotlinx.coroutines.flow.h h0, m m0, int v, BufferOverflow bufferOverflow0) {
        super(h0, m0, v, bufferOverflow0);
        this.c = q0;
    }

    public h(q q0, kotlinx.coroutines.flow.h h0, m m0, int v, BufferOverflow bufferOverflow0, int v1, s s0) {
        if((v1 & 4) != 0) {
            m0 = EmptyCoroutineContext.INSTANCE;
        }
        if((v1 & 8) != 0) {
            v = -2;
        }
        if((v1 & 16) != 0) {
            bufferOverflow0 = BufferOverflow.SUSPEND;
        }
        this(q0, h0, m0, v, bufferOverflow0);
    }

    public static final q access$getTransform$p(h h0) {
        return h0.c;
    }

    @Override  // kotlinx.coroutines.flow.internal.ChannelFlow
    public final ChannelFlow c(m m0, int v, BufferOverflow bufferOverflow0) {
        return new h(this.c, this.b, m0, v, bufferOverflow0);
    }

    @Override  // kotlinx.coroutines.flow.internal.f
    public final Object d(i i0, d d0) {
        Object object0 = W.coroutineScope(new ChannelFlowTransformLatest.flowCollect.3(this, i0, null), d0);
        return object0 == a.getCOROUTINE_SUSPENDED() ? object0 : L.INSTANCE;
    }
}

