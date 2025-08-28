package kotlinx.coroutines.reactive;

import U7.l;
import kotlin.L;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.f;
import kotlin.r;
import kotlinx.coroutines.channels.A;
import kotlinx.coroutines.channels.g;
import kotlinx.coroutines.channels.m;
import kotlinx.coroutines.channels.t;
import oe.b;
import oe.c;

public abstract class ChannelKt {
    public static final Object collect(b b0, l l0, d d0) {
        Object object2;
        g g0;
        l l1;
        A a1;
        m m1;
        m m0;
        A a0;
        kotlinx.coroutines.reactive.ChannelKt.collect.1 channelKt$collect$10;
        if(d0 instanceof kotlinx.coroutines.reactive.ChannelKt.collect.1) {
            channelKt$collect$10 = (kotlinx.coroutines.reactive.ChannelKt.collect.1)d0;
            int v = channelKt$collect$10.label;
            if((v & 0x80000000) == 0) {
                channelKt$collect$10 = new ContinuationImpl(d0) {
                    Object L$0;
                    Object L$1;
                    Object L$2;
                    int label;
                    Object result;

                    {
                        super(d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        this.result = object0;
                        this.label |= 0x80000000;
                        return ChannelKt.collect(null, null, this);
                    }
                };
            }
            else {
                channelKt$collect$10.label = v ^ 0x80000000;
            }
        }
        else {
            channelKt$collect$10 = new ContinuationImpl(d0) {
                Object L$0;
                Object L$1;
                Object L$2;
                int label;
                Object result;

                {
                    super(d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    this.result = object0;
                    this.label |= 0x80000000;
                    return ChannelKt.collect(null, null, this);
                }
            };
        }
        Object object0 = channelKt$collect$10.result;
        Object object1 = a.getCOROUTINE_SUSPENDED();
    alab1:
        switch(channelKt$collect$10.label) {
            case 0: {
                r.throwOnFailure(object0);
                a0 = ChannelKt.toChannel$default(b0, 0, 1, null);
                try {
                    m0 = a0.iterator();
                    break;
                }
                catch(Throwable throwable0) {
                    a1 = a0;
                    throwable1 = throwable0;
                    throw throwable1;
                }
            }
            case 1: {
                m1 = (m)channelKt$collect$10.L$2;
                a1 = (A)channelKt$collect$10.L$1;
                l1 = (l)channelKt$collect$10.L$0;
                r.throwOnFailure(object0);
                while(true) {
                label_21:
                    if(!((Boolean)object0).booleanValue()) {
                        t.cancelConsumed(a1, null);
                        return L.INSTANCE;
                    }
                    m0 = (g)m1;
                    l1.invoke(((g)m0).next());
                    a0 = a1;
                    l0 = l1;
                    break alab1;
                }
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        try {
            channelKt$collect$10.L$0 = l0;
            channelKt$collect$10.L$1 = a0;
            channelKt$collect$10.L$2 = m0;
            channelKt$collect$10.label = 1;
            g0 = (g)m0;
            object2 = g0.hasNext(channelKt$collect$10);
        }
        catch(Throwable throwable0) {
            a1 = a0;
            throwable1 = throwable0;
            throw throwable1;
        }
        if(object2 == object1) {
            return object1;
        }
        try {
            a1 = a0;
            m1 = g0;
            object0 = object2;
            l1 = l0;
            goto label_21;
        }
        catch(Throwable throwable1) {
        }
        try {
            throw throwable1;
        }
        catch(Throwable throwable2) {
            t.cancelConsumed(a1, throwable1);
            throw throwable2;
        }
        t.cancelConsumed(a1, null);
        return L.INSTANCE;
    }

    @f
    public static final A openSubscription(b b0, int v) {
        A a0 = new i(v);
        b0.subscribe(((c)a0));
        return a0;
    }

    public static A openSubscription$default(b b0, int v, int v1, Object object0) {
        if((v1 & 1) != 0) {
            v = 1;
        }
        return ChannelKt.openSubscription(b0, v);
    }

    public static final A toChannel(b b0, int v) {
        A a0 = new i(v);
        b0.subscribe(((c)a0));
        return a0;
    }

    public static A toChannel$default(b b0, int v, int v1, Object object0) {
        if((v1 & 1) != 0) {
            v = 1;
        }
        return ChannelKt.toChannel(b0, v);
    }
}

