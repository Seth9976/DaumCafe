package kotlinx.coroutines.flow;

import U7.p;
import kotlin.L;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.m;
import kotlin.jvm.internal.s;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.channels.y;
import kotlinx.coroutines.flow.internal.ChannelFlow;

public class e extends ChannelFlow {
    public final p b;

    public e(p p0, m m0, int v, BufferOverflow bufferOverflow0) {
        super(m0, v, bufferOverflow0);
        this.b = p0;
    }

    public e(p p0, m m0, int v, BufferOverflow bufferOverflow0, int v1, s s0) {
        if((v1 & 2) != 0) {
            m0 = EmptyCoroutineContext.INSTANCE;
        }
        if((v1 & 4) != 0) {
            v = -2;
        }
        if((v1 & 8) != 0) {
            bufferOverflow0 = BufferOverflow.SUSPEND;
        }
        this(p0, m0, v, bufferOverflow0);
    }

    @Override  // kotlinx.coroutines.flow.internal.ChannelFlow
    public Object b(y y0, d d0) {
        Object object0 = this.b.invoke(y0, d0);
        return object0 != a.getCOROUTINE_SUSPENDED() ? L.INSTANCE : object0;
    }

    @Override  // kotlinx.coroutines.flow.internal.ChannelFlow
    public ChannelFlow c(m m0, int v, BufferOverflow bufferOverflow0) {
        return new e(this.b, m0, v, bufferOverflow0);
    }

    @Override  // kotlinx.coroutines.flow.internal.ChannelFlow
    public String toString() {
        return "block[" + this.b + "] -> " + super.toString();
    }
}

