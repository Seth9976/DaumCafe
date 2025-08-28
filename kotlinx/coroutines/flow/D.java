package kotlinx.coroutines.flow;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import kotlin.L;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.m;
import kotlin.jvm.internal.s;
import kotlinx.coroutines.V;
import kotlinx.coroutines.channels.A;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.channels.y;
import kotlinx.coroutines.flow.internal.ChannelFlow;
import kotlinx.coroutines.flow.internal.u;

public final class d extends ChannelFlow {
    public final A b;
    public final boolean c;
    private volatile int consumed$volatile;
    public static final AtomicIntegerFieldUpdater d;

    static {
        d.d = AtomicIntegerFieldUpdater.newUpdater(d.class, "consumed$volatile");
    }

    public d(A a0, boolean z, m m0, int v, BufferOverflow bufferOverflow0) {
        super(m0, v, bufferOverflow0);
        this.b = a0;
        this.c = z;
        this.consumed$volatile = 0;
    }

    public d(A a0, boolean z, m m0, int v, BufferOverflow bufferOverflow0, int v1, s s0) {
        if((v1 & 4) != 0) {
            m0 = EmptyCoroutineContext.INSTANCE;
        }
        if((v1 & 8) != 0) {
            v = -3;
        }
        if((v1 & 16) != 0) {
            bufferOverflow0 = BufferOverflow.SUSPEND;
        }
        this(a0, z, m0, v, bufferOverflow0);
    }

    @Override  // kotlinx.coroutines.flow.internal.ChannelFlow
    public final String a() {
        return "channel=" + this.b;
    }

    @Override  // kotlinx.coroutines.flow.internal.ChannelFlow
    public final Object b(y y0, kotlin.coroutines.d d0) {
        Object object0 = o.access$emitAllImpl$FlowKt__ChannelsKt(new u(y0), this.b, this.c, d0);
        return object0 == a.getCOROUTINE_SUSPENDED() ? object0 : L.INSTANCE;
    }

    @Override  // kotlinx.coroutines.flow.internal.ChannelFlow
    public final ChannelFlow c(m m0, int v, BufferOverflow bufferOverflow0) {
        return new d(this.b, this.c, m0, v, bufferOverflow0);
    }

    @Override  // kotlinx.coroutines.flow.internal.ChannelFlow
    public Object collect(i i0, kotlin.coroutines.d d0) {
        if(this.capacity == -3) {
            boolean z = this.c;
            if(z && d.d.getAndSet(this, 1) != 0) {
                throw new IllegalStateException("ReceiveChannel.consumeAsFlow can be collected just once");
            }
            Object object0 = o.access$emitAllImpl$FlowKt__ChannelsKt(i0, this.b, z, d0);
            return object0 == a.getCOROUTINE_SUSPENDED() ? object0 : L.INSTANCE;
        }
        Object object1 = super.collect(i0, d0);
        return object1 == a.getCOROUTINE_SUSPENDED() ? object1 : L.INSTANCE;
    }

    @Override  // kotlinx.coroutines.flow.internal.ChannelFlow
    public h dropChannelOperators() {
        return new d(this.b, this.c, null, 0, null, 28, null);
    }

    @Override  // kotlinx.coroutines.flow.internal.ChannelFlow
    public A produceImpl(V v0) {
        if(this.c && d.d.getAndSet(this, 1) != 0) {
            throw new IllegalStateException("ReceiveChannel.consumeAsFlow can be collected just once");
        }
        return this.capacity == -3 ? this.b : super.produceImpl(v0);
    }
}

