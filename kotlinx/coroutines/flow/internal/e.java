package kotlinx.coroutines.flow.internal;

import U7.p;
import kotlin.L;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.m;
import kotlin.jvm.internal.s;
import kotlinx.coroutines.N0;
import kotlinx.coroutines.V;
import kotlinx.coroutines.channels.A;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.channels.ProduceKt;
import kotlinx.coroutines.channels.y;
import kotlinx.coroutines.flow.h;
import kotlinx.coroutines.sync.SemaphoreKt;

public final class e extends ChannelFlow {
    public final h b;
    public final int c;

    public e(h h0, int v, m m0, int v1, BufferOverflow bufferOverflow0) {
        super(m0, v1, bufferOverflow0);
        this.b = h0;
        this.c = v;
    }

    public e(h h0, int v, m m0, int v1, BufferOverflow bufferOverflow0, int v2, s s0) {
        if((v2 & 4) != 0) {
            m0 = EmptyCoroutineContext.INSTANCE;
        }
        if((v2 & 8) != 0) {
            v1 = -2;
        }
        if((v2 & 16) != 0) {
            bufferOverflow0 = BufferOverflow.SUSPEND;
        }
        this(h0, v, m0, v1, bufferOverflow0);
    }

    @Override  // kotlinx.coroutines.flow.internal.ChannelFlow
    public final String a() {
        return "concurrency=" + this.c;
    }

    @Override  // kotlinx.coroutines.flow.internal.ChannelFlow
    public final Object b(y y0, d d0) {
        kotlinx.coroutines.sync.d d1 = SemaphoreKt.Semaphore$default(this.c, 0, 2, null);
        u u0 = new u(y0);
        ChannelFlowMerge.collectTo.2 channelFlowMerge$collectTo$20 = new ChannelFlowMerge.collectTo.2(((N0)d0.getContext().get(N0.Key)), d1, y0, u0);
        Object object0 = this.b.collect(channelFlowMerge$collectTo$20, d0);
        return object0 == a.getCOROUTINE_SUSPENDED() ? object0 : L.INSTANCE;
    }

    @Override  // kotlinx.coroutines.flow.internal.ChannelFlow
    public final ChannelFlow c(m m0, int v, BufferOverflow bufferOverflow0) {
        return new e(this.b, this.c, m0, v, bufferOverflow0);
    }

    @Override  // kotlinx.coroutines.flow.internal.ChannelFlow
    public A produceImpl(V v0) {
        p p0 = this.getCollectToFun$kotlinx_coroutines_core();
        return ProduceKt.produce(v0, this.context, this.capacity, p0);
    }
}

