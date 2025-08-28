package kotlinx.coroutines.flow.internal;

import kotlin.L;
import kotlin.coroutines.d;
import kotlin.coroutines.g;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.m;
import kotlin.jvm.internal.A;
import kotlinx.coroutines.J;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.channels.y;
import kotlinx.coroutines.flow.h;
import kotlinx.coroutines.flow.i;

public abstract class f extends ChannelFlow {
    public final h b;

    public f(h h0, m m0, int v, BufferOverflow bufferOverflow0) {
        super(m0, v, bufferOverflow0);
        this.b = h0;
    }

    public static final Object access$collectWithContextUndispatched(f f0, i i0, m m0, d d0) {
        f0.getClass();
        return kotlinx.coroutines.flow.internal.d.withContextUndispatched$default(m0, kotlinx.coroutines.flow.internal.d.access$withUndispatchedContextCollector(i0, d0.getContext()), null, new ChannelFlowOperator.collectWithContextUndispatched.2(f0, null), d0, 4, null);
    }

    @Override  // kotlinx.coroutines.flow.internal.ChannelFlow
    public final Object b(y y0, d d0) {
        Object object0 = this.d(new u(y0), d0);
        return object0 != a.getCOROUTINE_SUSPENDED() ? L.INSTANCE : object0;
    }

    @Override  // kotlinx.coroutines.flow.internal.ChannelFlow
    public Object collect(i i0, d d0) {
        Object object0;
        if(this.capacity == -3) {
            m m0 = d0.getContext();
            m m1 = J.newCoroutineContext(m0, this.context);
            if(A.areEqual(m1, m0)) {
                object0 = this.d(i0, d0);
                if(object0 != a.getCOROUTINE_SUSPENDED()) {
                    return L.INSTANCE;
                }
            }
            else if(A.areEqual(m1.get(g.Key), m0.get(g.Key))) {
                object0 = kotlinx.coroutines.flow.internal.d.withContextUndispatched$default(m1, kotlinx.coroutines.flow.internal.d.access$withUndispatchedContextCollector(i0, d0.getContext()), null, new ChannelFlowOperator.collectWithContextUndispatched.2(this, null), d0, 4, null);
                if(object0 != a.getCOROUTINE_SUSPENDED()) {
                    return L.INSTANCE;
                }
            }
            else {
                goto label_11;
            }
        }
        else {
        label_11:
            object0 = super.collect(i0, d0);
            if(object0 != a.getCOROUTINE_SUSPENDED()) {
                return L.INSTANCE;
            }
        }
        return object0;
    }

    public abstract Object d(i arg1, d arg2);

    @Override  // kotlinx.coroutines.flow.internal.ChannelFlow
    public String toString() {
        return this.b + " -> " + super.toString();
    }
}

