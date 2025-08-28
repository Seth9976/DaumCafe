package kotlinx.coroutines.flow.internal;

import U7.p;
import kotlin.L;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.d;
import kotlin.coroutines.m;
import kotlin.jvm.internal.s;
import kotlinx.coroutines.V;
import kotlinx.coroutines.channels.A;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.channels.ProduceKt;
import kotlinx.coroutines.channels.y;
import kotlinx.coroutines.flow.h;
import kotlinx.coroutines.l;

public final class i extends ChannelFlow {
    public final Iterable b;

    public i(Iterable iterable0, m m0, int v, BufferOverflow bufferOverflow0) {
        super(m0, v, bufferOverflow0);
        this.b = iterable0;
    }

    public i(Iterable iterable0, m m0, int v, BufferOverflow bufferOverflow0, int v1, s s0) {
        if((v1 & 2) != 0) {
            m0 = EmptyCoroutineContext.INSTANCE;
        }
        if((v1 & 4) != 0) {
            v = -2;
        }
        if((v1 & 8) != 0) {
            bufferOverflow0 = BufferOverflow.SUSPEND;
        }
        this(iterable0, m0, v, bufferOverflow0);
    }

    @Override  // kotlinx.coroutines.flow.internal.ChannelFlow
    public final Object b(y y0, d d0) {
        u u0 = new u(y0);
        for(Object object0: this.b) {
            l.launch$default(y0, null, null, new ChannelLimitedFlowMerge.collectTo.2.1(((h)object0), u0, null), 3, null);
        }
        return L.INSTANCE;
    }

    @Override  // kotlinx.coroutines.flow.internal.ChannelFlow
    public final ChannelFlow c(m m0, int v, BufferOverflow bufferOverflow0) {
        return new i(this.b, m0, v, bufferOverflow0);
    }

    @Override  // kotlinx.coroutines.flow.internal.ChannelFlow
    public A produceImpl(V v0) {
        p p0 = this.getCollectToFun$kotlinx_coroutines_core();
        return ProduceKt.produce(v0, this.context, this.capacity, p0);
    }
}

