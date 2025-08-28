package kotlinx.coroutines.flow;

import kotlin.L;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.f;
import kotlin.r;
import kotlinx.coroutines.V;
import kotlinx.coroutines.channels.A;
import kotlinx.coroutines.channels.c;
import kotlinx.coroutines.channels.g;
import kotlinx.coroutines.channels.m;
import kotlinx.coroutines.channels.t;

public abstract class o {
    public static final Object a(i i0, A a0, boolean z, d d0) {
        i i1;
        m m1;
        m m0;
        FlowKt__ChannelsKt.emitAllImpl.1 flowKt__ChannelsKt$emitAllImpl$10;
        if(d0 instanceof FlowKt__ChannelsKt.emitAllImpl.1) {
            flowKt__ChannelsKt$emitAllImpl$10 = (FlowKt__ChannelsKt.emitAllImpl.1)d0;
            int v = flowKt__ChannelsKt$emitAllImpl$10.label;
            if((v & 0x80000000) == 0) {
                flowKt__ChannelsKt$emitAllImpl$10 = new FlowKt__ChannelsKt.emitAllImpl.1(d0);
            }
            else {
                flowKt__ChannelsKt$emitAllImpl$10.label = v ^ 0x80000000;
            }
        }
        else {
            flowKt__ChannelsKt$emitAllImpl$10 = new FlowKt__ChannelsKt.emitAllImpl.1(d0);
        }
        Object object0 = flowKt__ChannelsKt$emitAllImpl$10.result;
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(flowKt__ChannelsKt$emitAllImpl$10.label) {
            case 0: {
                r.throwOnFailure(object0);
                j.ensureActive(i0);
                try {
                    m0 = a0.iterator();
                    goto label_30;
                }
                catch(Throwable throwable0) {
                    break;
                }
            }
            case 1: {
                z = flowKt__ChannelsKt$emitAllImpl$10.Z$0;
                m1 = (m)flowKt__ChannelsKt$emitAllImpl$10.L$2;
                a0 = (A)flowKt__ChannelsKt$emitAllImpl$10.L$1;
                i1 = (i)flowKt__ChannelsKt$emitAllImpl$10.L$0;
                try {
                    r.throwOnFailure(object0);
                    goto label_41;
                }
                catch(Throwable throwable0) {
                    break;
                }
            }
            case 2: {
                z = flowKt__ChannelsKt$emitAllImpl$10.Z$0;
                m m2 = (m)flowKt__ChannelsKt$emitAllImpl$10.L$2;
                a0 = (A)flowKt__ChannelsKt$emitAllImpl$10.L$1;
                i1 = (i)flowKt__ChannelsKt$emitAllImpl$10.L$0;
                try {
                    r.throwOnFailure(object0);
                    while(true) {
                        m0 = m2;
                        i0 = i1;
                    label_30:
                        flowKt__ChannelsKt$emitAllImpl$10.L$0 = i0;
                        flowKt__ChannelsKt$emitAllImpl$10.L$1 = a0;
                        flowKt__ChannelsKt$emitAllImpl$10.L$2 = m0;
                        flowKt__ChannelsKt$emitAllImpl$10.Z$0 = z;
                        flowKt__ChannelsKt$emitAllImpl$10.label = 1;
                        Object object2 = ((g)m0).hasNext(flowKt__ChannelsKt$emitAllImpl$10);
                        if(object2 == object1) {
                            return object1;
                        }
                        i1 = i0;
                        m1 = (g)m0;
                        object0 = object2;
                    label_41:
                        if(!((Boolean)object0).booleanValue()) {
                            goto label_56;
                        }
                        m2 = (g)m1;
                        Object object3 = ((g)m2).next();
                        flowKt__ChannelsKt$emitAllImpl$10.L$0 = i1;
                        flowKt__ChannelsKt$emitAllImpl$10.L$1 = a0;
                        flowKt__ChannelsKt$emitAllImpl$10.L$2 = m2;
                        flowKt__ChannelsKt$emitAllImpl$10.Z$0 = z;
                        flowKt__ChannelsKt$emitAllImpl$10.label = 2;
                        if(i1.emit(object3, flowKt__ChannelsKt$emitAllImpl$10) != object1) {
                            continue;
                        }
                        return object1;
                    }
                }
                catch(Throwable throwable0) {
                    break;
                }
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        if(z) {
            t.cancelConsumed(a0, throwable0);
        }
        throw throwable0;
    label_56:
        if(z) {
            t.cancelConsumed(a0, null);
        }
        return L.INSTANCE;
    }

    public static final Object access$emitAllImpl$FlowKt__ChannelsKt(i i0, A a0, boolean z, d d0) {
        return o.a(i0, a0, z, d0);
    }

    @f
    public static final h asFlow(c c0) {
        return new n(c0);
    }

    public static final h consumeAsFlow(A a0) {
        return new kotlinx.coroutines.flow.d(a0, true, null, 0, null, 28, null);
    }

    public static final Object emitAll(i i0, A a0, d d0) {
        Object object0 = o.a(i0, a0, true, d0);
        return object0 == a.getCOROUTINE_SUSPENDED() ? object0 : L.INSTANCE;
    }

    public static final A produceIn(h h0, V v0) {
        return kotlinx.coroutines.flow.internal.d.asChannelFlow(h0).produceImpl(v0);
    }

    public static final h receiveAsFlow(A a0) {
        return new kotlinx.coroutines.flow.d(a0, false, null, 0, null, 28, null);
    }
}

